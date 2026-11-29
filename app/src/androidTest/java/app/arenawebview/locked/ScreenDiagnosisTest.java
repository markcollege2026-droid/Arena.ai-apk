package app.arenawebview.locked;

import android.app.UiAutomation;
import android.content.res.Resources;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import android.webkit.WebView;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Reproduces a user-reported layout problem: on a small screen (480x640), the top edge of a dialog
 * card is visible at the very bottom of the main page and nothing the user does brings the rest of
 * it into view.
 *
 * <p>This test is a diagnosis harness, not an assertion suite: it drives the real app on the real
 * site with <em>real</em> touch events injected through the shell (the same input pipeline a finger
 * uses), screenshots every phase into /data/local/tmp, and logs the geometry of everything below
 * the fold, every positioned/dialog-ish element and every scroll container. The workflow that runs
 * it pulls the screenshots and logcat out as evidence, so the failure mode can be identified from
 * CI without a physical device.</p>
 *
 * <p>Phases: initial state - real touch swipe (does the page scroll at all?) - tap "Connect more
 * apps" (the row right above the cut-off card on the reported screen) - swipe again inside whatever
 * opened.</p>
 */
@RunWith(AndroidJUnit4.class)
public class ScreenDiagnosisTest {

    private static final String TAG = "ArenaWebViewLocked";
    private static final long LOAD_TIMEOUT_MS = 75_000L;
    private static final long SETTLE_MS = 9_000L;

    @Test
    public void reproduceBottomDialogOnSmallScreen() throws Exception {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            Resources res =
                    InstrumentationRegistry.getInstrumentation().getTargetContext().getResources();
            DisplayMetrics dm = res.getDisplayMetrics();
            log("device px=" + dm.widthPixels + "x" + dm.heightPixels
                    + " density=" + dm.densityDpi + " densityF=" + dm.density);
            try {
                log("webview package: " + WebView.getCurrentWebViewPackage());
            } catch (Throwable t) {
                log("webview package unavailable: " + t);
            }

            if (!waitForSite(scenario)) {
                log("page never loaded; nothing to diagnose (offline emulator?)");
                return;
            }
            Thread.sleep(SETTLE_MS); // let the site's JavaScript finish hydrating

            eval(scenario, DUMP_ALL, "state-1 initial");
            shell("screencap -p /data/local/tmp/ui-01-initial.png");

            // Real touch scroll attempt, exactly like a finger swipe up.
            int w = dm.widthPixels;
            int h = dm.heightPixels;
            swipeUp(w, h, 0.80f, 0.20f);
            Thread.sleep(1500);
            eval(scenario, DUMP_SCROLL, "state-2 after first swipe");
            shell("screencap -p /data/local/tmp/ui-02-after-swipe1.png");

            swipeUp(w, h, 0.85f, 0.10f);
            Thread.sleep(1500);
            eval(scenario, DUMP_SCROLL, "state-3 after second swipe");
            shell("screencap -p /data/local/tmp/ui-03-after-swipe2.png");

            // Back to the top, then tap the "Connect more apps" row the reported screen shows
            // immediately above the cut-off card.
            eval(scenario, "window.scrollTo(0, 0); 'ok'", null);
            Thread.sleep(900);
            String found = eval(scenario, FINDER, null);
            log("connect-row: " + found);
            if (found != null && found.matches("-?\\d+(,-?\\d+){7,}.*")) {
                String[] parts = found.split(",");
                final float cssX = Float.parseFloat(parts[0]);
                final float cssY = Float.parseFloat(parts[1]);
                final float innerW = Float.parseFloat(parts[6]);
                final AtomicReference<float[]> tap = new AtomicReference<>();
                scenario.onActivity(activity -> {
                    WebView webView = activity.findViewById(R.id.arena_webview);
                    if (webView == null || innerW <= 0) {
                        return;
                    }
                    int[] loc = new int[2];
                    webView.getLocationOnScreen(loc);
                    float scale = webView.getWidth() / innerW;
                    tap.set(new float[]{loc[0] + cssX * scale, loc[1] + cssY * scale});
                });
                float[] t = tap.get();
                if (t != null) {
                    log("tapping connect row at device " + Math.round(t[0]) + "," + Math.round(t[1]));
                    shell("input tap " + Math.round(t[0]) + " " + Math.round(t[1]));
                    Thread.sleep(4000);
                    eval(scenario, DUMP_ALL, "state-4 after tapping connect row");
                    shell("screencap -p /data/local/tmp/ui-04-after-connect-tap.png");

                    // If a sheet/dialog opened, try to swipe its content up with a real touch.
                    swipeUp(w, h, 0.90f, 0.45f);
                    Thread.sleep(1500);
                    eval(scenario, DUMP_SCROLL, "state-5 after swipe inside dialog");
                    shell("screencap -p /data/local/tmp/ui-05-after-dialog-swipe.png");
                }
            } else {
                log("connect row not found; skipping tap phases");
            }
            log("diagnosis complete");
        }
    }

    private static void swipeUp(int w, int h, float fromF, float toF) throws Exception {
        int y0 = Math.round(h * fromF);
        int y1 = Math.round(h * toF);
        shell("input swipe " + (w / 2) + " " + y0 + " " + (w / 2) + " " + y1 + " 400");
    }

    private static boolean waitForSite(ActivityScenario<MainActivity> scenario) throws Exception {
        long deadline = System.currentTimeMillis() + LOAD_TIMEOUT_MS;
        while (System.currentTimeMillis() < deadline) {
            final AtomicReference<String> url = new AtomicReference<>();
            scenario.onActivity(activity -> {
                WebView webView = activity.findViewById(R.id.arena_webview);
                if (webView != null) {
                    url.set(webView.getUrl());
                }
            });
            String u = url.get();
            if (u != null && u.startsWith("https://arena.ai/")) {
                log("loaded " + u);
                long progressDeadline = System.currentTimeMillis() + 30_000L;
                while (System.currentTimeMillis() < progressDeadline) {
                    final AtomicReference<Integer> progress = new AtomicReference<>(0);
                    scenario.onActivity(activity -> {
                        WebView webView = activity.findViewById(R.id.arena_webview);
                        if (webView != null) {
                            progress.set(webView.getProgress());
                        }
                    });
                    if (progress.get() >= 100) {
                        return true;
                    }
                    Thread.sleep(400);
                }
                return true;
            }
            Thread.sleep(600);
        }
        return false;
    }

    private static void eval(ActivityScenario<MainActivity> scenario, String js, String label)
            throws Exception {
        String out = evalOnce(scenario, js);
        if (label != null && out != null) {
            log("[" + label + "]\n" + out);
        }
    }

    private static String evalOnce(ActivityScenario<MainActivity> scenario, String js)
            throws Exception {
        final CountDownLatch latch = new CountDownLatch(1);
        final AtomicReference<String> out = new AtomicReference<>();
        scenario.onActivity(activity -> {
            WebView webView = activity.findViewById(R.id.arena_webview);
            if (webView == null) {
                out.set(null);
                latch.countDown();
                return;
            }
            webView.evaluateJavascript(js, value -> {
                out.set(value);
                latch.countDown();
            });
        });
        if (!latch.await(25, TimeUnit.SECONDS)) {
            Log.w(TAG, "diagnosis eval timeout");
            return null;
        }
        return unquote(out.get());
    }

    /** Runs a shell command on the device (as the shell user) and waits for it to finish. */
    private static String shell(String cmd) throws Exception {
        UiAutomation ua = InstrumentationRegistry.getInstrumentation().getUiAutomation();
        ParcelFileDescriptor pfd = ua.executeShellCommand(cmd);
        StringBuilder sb = new StringBuilder();
        InputStream in = new FileInputStream(pfd.getFileDescriptor());
        try {
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) > 0) {
                sb.append(new String(buf, 0, n, "UTF-8"));
            }
        } finally {
            closeQuietly(in);
            closeQuietly(pfd);
        }
        return sb.toString();
    }

    private static void closeQuietly(java.io.Closeable c) {
        if (c != null) {
            try {
                c.close();
            } catch (IOException ignored) {
            }
        }
    }

    private static void log(String s) {
        if (s == null) {
            s = "null";
        }
        for (int i = 0; i < s.length(); i += 3000) {
            Log.i(TAG, "diagnosis " + s.substring(i, Math.min(s.length(), i + 3000)));
        }
    }

    /** evaluateJavascript returns a JSON-encoded string; undo that encoding. */
    private static String unquote(String s) {
        if (s == null || s.length() < 2 || s.charAt(0) != '"' || s.charAt(s.length() - 1) != '"') {
            return s;
        }
        String body = s.substring(1, s.length() - 1);
        StringBuilder out = new StringBuilder(body.length());
        for (int i = 0; i < body.length(); i++) {
            char c = body.charAt(i);
            if (c != '\\' || i + 1 >= body.length()) {
                out.append(c);
                continue;
            }
            char d = body.charAt(++i);
            switch (d) {
                case 'n': out.append('\n'); break;
                case 't': out.append('\t'); break;
                case 'r': out.append('\r'); break;
                case 'b': out.append('\b'); break;
                case 'f': out.append('\f'); break;
                case '/': out.append('/'); break;
                case '"': out.append('"'); break;
                case '\\': out.append('\\'); break;
                case 'u':
                    if (i + 4 < body.length()) {
                        try {
                            out.append((char) Integer.parseInt(body.substring(i + 1, i + 5), 16));
                            i += 4;
                        } catch (NumberFormatException e) {
                            out.append('u');
                        }
                    } else {
                        out.append('u');
                    }
                    break;
                default: out.append(d); break;
            }
        }
        return out.toString();
    }

    /** Everything that could identify the cut-off card and whether the page can scroll. */
    private static final String DUMP_ALL = """
            (function(){
              try {
                var L = [];
                var vh = window.innerHeight, vw = window.innerWidth;
                L.push('viewport ' + vw + 'x' + vh + ' scrollY=' + window.scrollY
                  + ' vvScale=' + (window.visualViewport ? window.visualViewport.scale : 'none'));
                L.push('doc ' + document.documentElement.scrollHeight
                  + ' body ' + document.body.scrollHeight
                  + ' client ' + document.documentElement.clientHeight
                  + ' vv ' + (window.visualViewport
                    ? Math.round(window.visualViewport.width) + 'x' + Math.round(window.visualViewport.height)
                    : 'none'));
                var he = getComputedStyle(document.documentElement), be = getComputedStyle(document.body);
                L.push('overflow html=' + he.overflow + '/' + he.overflowY
                  + ' body=' + be.overflow + '/' + be.overflowY
                  + ' bodyPos=' + be.position + ' bodyTransform=' + be.transform.slice(0, 60));
                function tag(el) {
                  var s = el.tagName.toLowerCase();
                  if (el.id) s += '#' + el.id;
                  var c = el.className;
                  if (c && c.toString) c = c.toString();
                  if (c && c.length) s += '.' + c.trim().split(/\\s+/).slice(0, 4).join('.');
                  var role = el.getAttribute('role');
                  if (role) s += '[role=' + role + ']';
                  var ds = el.getAttribute('data-state');
                  if (ds) s += '[data-state=' + ds + ']';
                  return s;
                }
                function fmt(r) {
                  return '[' + Math.round(r.left) + ',' + Math.round(r.top)
                    + ' ' + Math.round(r.width) + 'x' + Math.round(r.height) + ']';
                }
                var p1 = document.elementFromPoint(Math.round(vw / 2), vh - 6);
                L.push('atBottomCenter: ' + (p1
                  ? tag(p1) + ' rect=' + fmt(p1.getBoundingClientRect())
                    + ' text=' + (p1.innerText || '').trim().slice(0, 40)
                  : 'null'));
                var p2 = document.elementFromPoint(Math.round(vw / 2), Math.round(vh / 2));
                L.push('atCenter: ' + (p2 ? tag(p2) : 'null'));
                var all = document.querySelectorAll('body *');
                L.push('elementCount ' + all.length);
                var below = [];
                for (var i = 0; i < all.length && below.length < 30; i++) {
                  var el = all[i], r;
                  try { r = el.getBoundingClientRect(); } catch (e) { continue; }
                  if (r.height > 10 && r.width > 30 && r.top > vh - 80) {
                    below.push(tag(el) + ' rect=' + fmt(r)
                      + ' pos=' + getComputedStyle(el).position
                      + ' text=' + (el.innerText || '').trim().slice(0, 40));
                  }
                }
                L.push('BELOW-FOLD:');
                L.push(below.join('\\n'));
                var positioned = [];
                for (var j = 0; j < all.length && positioned.length < 25; j++) {
                  var el2 = all[j], st;
                  try { st = getComputedStyle(el2); } catch (e) { continue; }
                  if (st.position === 'fixed' || st.position === 'sticky') {
                    var r2 = el2.getBoundingClientRect();
                    if (r2.width > 60 && r2.height > 60) {
                      positioned.push(tag(el2) + ' rect=' + fmt(r2)
                        + ' pos=' + st.position + ' z=' + st.zIndex
                        + ' transform=' + st.transform.slice(0, 60)
                        + ' disp=' + st.display + ' vis=' + st.visibility + ' op=' + st.opacity);
                    }
                  }
                }
                L.push('FIXED-OR-STICKY:');
                L.push(positioned.join('\\n'));
                var cand = [];
                var nodes = document.querySelectorAll(
                  '[role=dialog],[role=alertdialog],[aria-modal=true],[data-state],dialog');
                for (var q = 0; q < nodes.length; q++) {
                  var dn = nodes[q], ds = getComputedStyle(dn), dr = dn.getBoundingClientRect();
                  cand.push(tag(dn) + ' rect=' + fmt(dr) + ' pos=' + ds.position
                    + ' transform=' + ds.transform.slice(0, 80)
                    + ' disp=' + ds.display + ' vis=' + ds.visibility + ' op=' + ds.opacity);
                }
                for (var k = 0; k < all.length && cand.length < 50; k++) {
                  var el3 = all[k];
                  var cl = el3.className;
                  if (cl && cl.toString) cl = cl.toString();
                  if (!cl || !cl.length) continue;
                  var hit = cl.indexOf('modal') >= 0 || cl.indexOf('dialog') >= 0
                    || cl.indexOf('sheet') >= 0 || cl.indexOf('drawer') >= 0
                    || cl.indexOf('overlay') >= 0 || cl.indexOf('popover') >= 0
                    || cl.indexOf('cmdk') >= 0;
                  if (!hit) continue;
                  var st3 = getComputedStyle(el3), r3 = el3.getBoundingClientRect();
                  if (r3.width > 30 || r3.height > 20) {
                    cand.push('C ' + tag(el3) + ' rect=' + fmt(r3) + ' pos=' + st3.position
                      + ' transform=' + st3.transform.slice(0, 80)
                      + ' disp=' + st3.display + ' vis=' + st3.visibility + ' op=' + st3.opacity);
                  }
                }
                L.push('DIALOG-CANDIDATES:');
                L.push(cand.join('\\n'));
                var sc = [];
                for (var m = 0; m < all.length && sc.length < 20; m++) {
                  var el4 = all[m], st4;
                  try { st4 = getComputedStyle(el4); } catch (e) { continue; }
                  if ((st4.overflowY === 'auto' || st4.overflowY === 'scroll')
                    && el4.scrollHeight > el4.clientHeight + 40) {
                    sc.push(tag(el4) + ' rect=' + fmt(el4.getBoundingClientRect())
                      + ' sh=' + el4.scrollHeight + ' ch=' + el4.clientHeight
                      + ' top=' + el4.scrollTop);
                  }
                }
                L.push('SCROLLABLES:');
                L.push(sc.join('\\n'));
                return L.join('\\n');
              } catch (err) {
                return 'ERR ' + (err && err.message ? err.message : err);
              }
            })()
            """;

    /** Short re-check after each swipe: did the document actually move? */
    private static final String DUMP_SCROLL = """
            (function(){
              try {
                var vh = window.innerHeight, vw = window.innerWidth;
                var he = getComputedStyle(document.documentElement), be = getComputedStyle(document.body);
                var p1 = document.elementFromPoint(Math.round(vw / 2), vh - 6);
                var p2 = document.elementFromPoint(Math.round(vw / 2), Math.round(vh / 2));
                return 'viewport ' + vw + 'x' + vh
                  + ' scrollY=' + window.scrollY
                  + ' doc ' + document.documentElement.scrollHeight
                  + ' client ' + document.documentElement.clientHeight
                  + ' overflow html=' + he.overflow + '/' + he.overflowY
                  + ' body=' + be.overflow + '/' + be.overflowY
                  + ' bodyPos=' + be.position
                  + ' atBottomCenter=' + (p1 ? p1.tagName.toLowerCase()
                    + (p1.id ? '#' + p1.id : '') + ':' + (p1.innerText || '').trim().slice(0, 30) : 'null')
                  + ' atCenter=' + (p2 ? p2.tagName.toLowerCase() : 'null');
              } catch (err) {
                return 'ERR ' + (err && err.message ? err.message : err);
              }
            })()
            """;

    /** Locates the innermost element whose visible text is "Connect more apps". */
    private static final String FINDER = """
            (function(){
              try {
                var all = document.querySelectorAll('a,button,div,li,span,[role=button]');
                var best = null, bestA = 1e12, bestTxt = '';
                for (var i = 0; i < all.length; i++) {
                  var el = all[i];
                  var t = el.innerText || '';
                  if (!t || t.length > 80) continue;
                  if (t.toLowerCase().indexOf('connect more apps') < 0) continue;
                  var r = el.getBoundingClientRect();
                  var a = r.width * r.height;
                  if (a > 0 && a < bestA) { best = el; bestA = a; bestTxt = t.trim(); }
                }
                if (!best) return 'NOT_FOUND';
                var r = best.getBoundingClientRect();
                return [Math.round(r.left + r.width / 2), Math.round(r.top + r.height / 2),
                  Math.round(r.left), Math.round(r.top), Math.round(r.width), Math.round(r.height),
                  window.innerWidth, window.innerHeight, bestTxt.slice(0, 40)].join(',');
              } catch (err) {
                return 'ERR ' + (err && err.message ? err.message : err);
              }
            })()
            """;
}
