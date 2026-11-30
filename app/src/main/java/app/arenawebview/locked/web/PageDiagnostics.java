package app.arenawebview.locked.web;

import android.content.Context;
import android.webkit.WebView;

/**
 * Live-page diagnostics, runnable on the user's own device.
 *
 * <p>A reported layout problem ("the top of a dialog is visible at the bottom of the screen and
 * nothing brings the rest into view") depends on the exact device, WebView build and signed-in page
 * state, which CI cannot reproduce. This class is the in-app probe: its script runs in the page the
 * user is looking at and reports the geometry the page itself sees - viewport, document, everything
 * below the fold, every positioned/dialog-like element and every scroll container - plus what sits
 * at the exact screen positions the user is pointing at.</p>
 *
 * <p>Trigger: three quick presses of volume-up in the app (see MainActivity). The report is copied
 * to the clipboard so it can be pasted into a bug report.</p>
 *
 * <p>The script only reads geometry; it changes nothing, sends nothing, and is subject to the same
 * origin isolation as any other page script.</p>
 */
public final class PageDiagnostics {

    private PageDiagnostics() {
    }

    /**
     * Device and app facts that frame the page dump: what build of Android, what WebView, what
     * screen the layout was measured on.
     */
    public static String describeDevice(Context context, WebView webView) {
        StringBuilder out = new StringBuilder();
        try {
            out.append("app: ").append(context.getPackageName());
            android.content.pm.PackageInfo self =
                    context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            out.append(' ').append(self.versionName == null ? "?" : self.versionName).append('\n');
        } catch (Throwable t) {
            out.append("app: ? (").append(t).append(")\n");
        }
        out.append("device: ").append(android.os.Build.MANUFACTURER).append(' ')
                .append(android.os.Build.MODEL).append(", Android ")
                .append(android.os.Build.VERSION.RELEASE).append(" (SDK ")
                .append(android.os.Build.VERSION.SDK_INT).append(")\n");
        try {
            Object webviewPackage = WebView.getCurrentWebViewPackage();
            out.append("webview: ").append(webviewPackage).append('\n');
        } catch (Throwable t) {
            out.append("webview: unavailable (").append(t.getClass().getSimpleName()).append(")\n");
        }
        android.util.DisplayMetrics dm = context.getResources().getDisplayMetrics();
        out.append("screen: ").append(dm.widthPixels).append('x').append(dm.heightPixels)
                .append(" px, density ").append(dm.densityDpi).append('\n');
        if (webView != null) {
            int[] loc = new int[2];
            webView.getLocationOnScreen(loc);
            out.append("webview view: ").append(webView.getWidth()).append('x').append(webView.getHeight())
                    .append(" px at ").append(loc[0]).append(',').append(loc[1])
                    .append(", scale ").append(webView.getScale())
                    .append(", scrollY ").append(webView.getScrollY())
                    .append(", contentHeight ").append(webView.getContentHeight()).append('\n');
        }
        return out.toString();
    }

    /** Geometry dump for the page currently shown. Returns a multi-line plain-text report. */
    public static String script() {
        return """
                (function(){
                  try {
                    var L = [];
                    var vh = window.innerHeight, vw = window.innerWidth;
                    L.push('url ' + location.href);
                    L.push('title ' + document.title);
                    L.push('viewport ' + vw + 'x' + vh + ' scrollY=' + window.scrollY
                      + ' dpr=' + window.devicePixelRatio
                      + ' vvScale=' + (window.visualViewport ? window.visualViewport.scale : 'none'));
                    L.push('doc ' + document.documentElement.scrollHeight
                      + ' body ' + document.body.scrollHeight
                      + ' client ' + document.documentElement.clientHeight
                      + ' vv ' + (window.visualViewport
                        ? Math.round(window.visualViewport.width) + 'x'
                          + Math.round(window.visualViewport.height)
                          + ' offY=' + Math.round(window.visualViewport.offsetTop)
                        : 'none'));
                    var he = getComputedStyle(document.documentElement), be = getComputedStyle(document.body);
                    L.push('layoutGuard ' + (document.documentElement.getAttribute('data-arena-layout-guard') || 'none'));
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
    }

    /**
     * evaluateJavascript hands back a JSON-encoded string; undo that encoding so the report the
     * user reads is plain text. Anything that is not a JSON string is returned unchanged.
     */
    public static String unquote(String s) {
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
}
