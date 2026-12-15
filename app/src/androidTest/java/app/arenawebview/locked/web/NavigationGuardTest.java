package app.arenawebview.locked.web;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import app.arenawebview.locked.policy.ArenaAllowlist;
import app.arenawebview.locked.policy.PolicyConfig;
import app.arenawebview.locked.policy.PolicyMetrics;

/**
 * Drives the real {@link ArenaWebViewClient} on a device with synthesized requests.
 *
 * <p>No network is used: these assertions are about the guard's decisions, which is what decides whether
 * a request ever leaves the device.</p>
 */
@RunWith(AndroidJUnit4.class)
public class NavigationGuardTest {

    private WebView webView;
    private RecordingGuardHost host;
    private ArenaWebViewClient client;
    private PolicyConfig policy;

    @Before
    public void setUp() {
        policy = ArenaAllowlist.productionConfig();
        host = new RecordingGuardHost(policy);
        client = new ArenaWebViewClient(host);
        InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
            @Override
            public void run() {
                webView = new WebView(InstrumentationRegistry.getInstrumentation().getTargetContext());
                WebViewHardening.applyHardenedSettings(webView.getSettings());
            }
        });
    }

    @Test
    public void allowsTheSiteItself() {
        assertFalse(client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.navigation("https://arena.ai/chat")));
        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.ALLOWED_NAVIGATIONS));
        assertNull(client.shouldInterceptRequest(webView, FakeWebResourceRequest.navigation("https://arena.ai/chat")));
        assertNull(client.shouldInterceptRequest(webView, FakeWebResourceRequest.subresource("https://cdn.arena.ai/x.js")));
    }

    @Test
    public void allowsRestoredAuthPageNavigationWithoutWideningTransportOrHostPolicy() {
        assertFalse("auth.arena.ai pages must be navigable in the primary WebView",
                client.shouldOverrideUrlLoading(webView,
                        FakeWebResourceRequest.navigation("https://auth.arena.ai/sign-in")));
        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.ALLOWED_NAVIGATIONS));

        assertTrue("cleartext auth navigation must remain blocked",
                client.shouldOverrideUrlLoading(webView,
                        FakeWebResourceRequest.navigation("http://auth.arena.ai/sign-in")));
        assertTrue("a non-443 auth port must remain blocked",
                client.shouldOverrideUrlLoading(webView,
                        FakeWebResourceRequest.navigation("https://auth.arena.ai:8443/sign-in")));
        assertTrue("an unlisted auth subdomain must remain blocked",
                client.shouldOverrideUrlLoading(webView,
                        FakeWebResourceRequest.navigation("https://login.auth.arena.ai/sign-in")));
        assertTrue("an auth look-alike must remain blocked",
                client.shouldOverrideUrlLoading(webView,
                        FakeWebResourceRequest.navigation("https://auth.arena.ai.evil.example/sign-in")));
        assertEquals(4, host.metrics().count(PolicyMetrics.Counter.BLOCKED_NAVIGATIONS));
    }

    @Test
    public void allowsPostNavigationsWithoutTouchingThem() {
        // A "return true" here would silently turn a form POST into a GET; the guard must not do that.
        assertFalse(client.shouldOverrideUrlLoading(webView,
                new FakeWebResourceRequest("https://arena.ai/api/chat", true, false, true, "POST")));
    }

    @Test
    public void refusesThirdPartyNavigation() {
        assertTrue(client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.navigation("https://evil.example/")));
        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.BLOCKED_NAVIGATIONS));
        assertEquals("https://evil.example/", host.lastBlockedNavigation);
        PolicyMetrics.BlockEvent event = host.metrics().recentBlocks().get(0);
        assertEquals("evil.example", event.host());
        assertEquals(PolicyMetrics.BlockContext.MAIN_FRAME_NAVIGATION, event.context());
        assertEquals("https://evil.example/", event.url());
    }

    @Test
    public void allowsBackendSubresourcesWhileRefusingUnsafeSubresources() {
        // Valid HTTPS backend/API sub-resources are allowed (null == carry on normally).
        assertNull(client.shouldInterceptRequest(webView,
                FakeWebResourceRequest.subresource("https://api.example.com/v1/models")));
        // Unsafe sub-resources (cleartext HTTP, non-443 port, file://) are still refused in-process.
        WebResourceResponse response = client.shouldInterceptRequest(webView,
                FakeWebResourceRequest.subresource("http://evil.example/tracker.js"));
        assertNotNull("a refused request must be answered in-process, not with null", response);
        assertEquals(403, response.getStatusCode());
        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.BLOCKED_REQUESTS));
    }

    @Test
    public void refusesThirdPartyIframes() {
        assertTrue(client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.subframe("https://evil.example/frame")));
        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.BLOCKED_REQUESTS));
        assertEquals(PolicyMetrics.BlockContext.SUBFRAME_NAVIGATION,
                host.metrics().recentBlocks().get(0).context());
    }


    /**
     * A CAPTCHA widget is a third-party <em>document in an iframe</em>. Refusing those means the challenge
     * can never render and any form that needs its token can never be submitted - which is exactly what
     * happened to the sign-in forms of this app in the field. An embedded document is judged as an
     * embedded document, not as the app's page.
     */
    @Test
    public void allowsWidgetIframesThatAPageNeedsToRender() {
        assertFalse("the reCAPTCHA anchor frame must be allowed to render",
                client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.subframe(
                        "https://www.google.com/recaptcha/enterprise/anchor?ar=1&k=6LeTGMcsAAAAA")));
        assertFalse("a Google identity frame must be allowed to render",
                client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.subframe(
                        "https://www.gstatic.com/accounts/gsi/iframe.html")));
        assertFalse("the Turnstile challenge frame must be allowed to render",
                client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.subframe(
                        "https://challenges.cloudflare.com/cdn-cgi/challenge-platform/h/g/turnstile/if/ov2/x")));
    }

    /**
     * ...but the very same URLs must never replace the app's own page: an iframe is not a navigation.
     * This is the invariant that keeps "the widget can render" from turning into "the app can browse a
     * third party".
     */
    @Test
    public void refusesToNavigateTheAppItselfToAWidgetHost() {
        assertTrue(client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.navigation(
                "https://www.google.com/recaptcha/enterprise/anchor?ar=1&k=6LeTGMcsAAAAA")));
        assertTrue(client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.navigation(
                "https://challenges.cloudflare.com/cdn-cgi/challenge-platform/h/g/turnstile/if/ov2/x")));
        assertTrue(client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.navigation(
                "https://www.gstatic.com/_/mss/boq-identity/_/js/k=boq-identity.x/y")));
        assertEquals(3, host.metrics().count(PolicyMetrics.Counter.BLOCKED_NAVIGATIONS));
    }

    /** An iframe still cannot reach a host that is not on the allow-list at all. */
    @Test
    public void refusesIframesToUnlistedHosts() {
        assertTrue(client.shouldOverrideUrlLoading(webView,
                FakeWebResourceRequest.subframe("https://evil.example/frame")));
        assertTrue(client.shouldOverrideUrlLoading(webView,
                FakeWebResourceRequest.subframe("https://accounts.google.com.evil.example/frame")));
        assertEquals(2, host.metrics().count(PolicyMetrics.Counter.BLOCKED_REQUESTS));
    }

    /**
     * Refusals are captured with their context in the debug diagnostics, with the host and path but
     * never the query string, which is where tokens live.
     */
    @Test
    public void everyRefusalIsCapturedInCopyableDiagnosticsWithHostPathAndContext() {
        client.shouldInterceptRequest(webView, FakeWebResourceRequest.subresource(
                "https://evil.example:8443/steal?token=supersecret"));
        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.BLOCKED_REQUESTS));
        PolicyMetrics.BlockEvent event = host.metrics().recentBlocks().get(0);
        assertEquals("evil.example", event.host());
        assertEquals(PolicyMetrics.BlockContext.SUBRESOURCE_REQUEST, event.context());
        String report = host.metrics().snapshot();
        assertTrue("the copied diagnostics must name the refused host: " + report, report.contains("evil.example"));
        assertTrue("the copied diagnostics must name the request context: " + report,
                report.contains("context=subresource-request"));
        assertFalse("no query string may be recorded: " + report, report.contains("supersecret"));
    }

    @Test
    public void refusesRedirectsToThirdParties() {
        assertTrue(client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.redirect("https://evil.example/")));
        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.BLOCKED_REDIRECTS));
        assertEquals(PolicyMetrics.BlockContext.MAIN_FRAME_REDIRECT,
                host.metrics().recentBlocks().get(0).context());
        // ... and the redirect target is refused at the network layer as well.
        WebResourceResponse response = client.shouldInterceptRequest(webView,
                new FakeWebResourceRequest("https://evil.example/step2", true, true, false, "GET"));
        assertNotNull(response);
        assertEquals(403, response.getStatusCode());
        assertEquals(2, host.metrics().count(PolicyMetrics.Counter.BLOCKED_REDIRECTS));
    }

    @Test
    public void refusesCustomSchemes() {
        String[] schemes = {
                "intent://scan/#Intent;scheme=zxing;end",
                "market://details?id=com.example",
                "mailto:someone@arena.ai",
                "tel:+15551234567",
                "whatsapp://send?text=hi",
                "javascript:alert(1)",
                "file:///etc/hosts",
                "content://com.android.providers.media.documents/document/1",
        };
        for (String url : schemes) {
            assertTrue("must be refused: " + url,
                    client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.navigation(url)));
        }
        assertEquals(schemes.length, host.metrics().count(PolicyMetrics.Counter.BLOCKED_NAVIGATIONS));
    }

    @Test
    public void refusesCleartextHttp() {
        assertTrue(client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.navigation("http://arena.ai/")));
        assertNotNull(client.shouldInterceptRequest(webView, FakeWebResourceRequest.subresource("http://arena.ai/x.js")));
    }

    @Test
    public void refusesLookAlikeHosts() {
        String[] hosts = {
                "https://arena-ai.com/",
                "https://arena.ai.evil.example/",
                "https://\u0430rena.ai/",
                "https://xn--rena-4qa.ai/",
                "https://mail.arena.ai/",
                "https://sub.arena.ai/",
                "https://arena.ai@evil.example/",
                "https://arena.ai:8443/",
        };
        for (String url : hosts) {
            assertTrue("must be refused: " + url,
                    client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.navigation(url)));
        }
    }

    @Test
    public void failsClosedOnUnusableRequests() {
        assertTrue(client.shouldOverrideUrlLoading(webView, FakeWebResourceRequest.navigation(null)));
        WebResourceResponse response = client.shouldInterceptRequest(webView, FakeWebResourceRequest.subresource(null));
        assertNotNull(response);
        assertEquals(403, response.getStatusCode());
        assertTrue(host.metrics().count(PolicyMetrics.Counter.BLOCKED_NAVIGATIONS) >= 1);
        assertTrue(host.metrics().count(PolicyMetrics.Counter.BLOCKED_REQUESTS) >= 1);
    }

    @Test
    public void dataUrlsAreNeverDocuments() {
        assertTrue(client.shouldOverrideUrlLoading(webView,
                FakeWebResourceRequest.navigation("data:text/html,<script>alert(1)</script>")));
        // ... but an inline resource is fine.
        assertNull(client.shouldInterceptRequest(webView,
                FakeWebResourceRequest.subresource("data:image/png;base64,iVBORw0KGgo=")));
    }

    @Test
    public void sidebarGuardHidesPromoCardsAndMakesSidebarScrollable() throws Exception {
        final java.util.concurrent.CountDownLatch latch = new java.util.concurrent.CountDownLatch(1);
        final java.util.concurrent.atomic.AtomicReference<String> probe =
                new java.util.concurrent.atomic.AtomicReference<String>();
        final String html = """
                <!doctype html>
                <html><body>
                  <aside data-sidebar="sidebar" style="overflow:hidden;height:320px;display:flex;flex-direction:column;">
                    <nav data-sidebar="header">
                      <a id="nav-agent" href="/agent">Agent</a>
                    </nav>
                    <div id="agent-promo" style="height:260px;">
                      <h4>Try Agent Mode</h4>
                      <p>Build and test full apps in a sandbox.</p>
                      <button id="dismiss-agent" aria-label="Dismiss" onclick="window.__dismissedAgent = true;">×</button>
                    </div>
                    <div id="chat-list" data-sidebar="content" style="display:flex;flex-direction:column;overflow:hidden;min-height:0;flex:1;">
                      <div id="group-today" data-sidebar="group" style="display:flex;flex-direction:column;">
                        <div data-sidebar="group-content" style="display:flex;flex-direction:column;">
                          <a id="chat-1" href="/c/111" style="height:48px;display:block;">Today conversation 1</a>
                          <a href="/c/112" style="height:48px;display:block;">Today conversation 2</a>
                          <a href="/c/113" style="height:48px;display:block;">Today conversation 3</a>
                          <a href="/c/114" style="height:48px;display:block;">Today conversation 4</a>
                        </div>
                      </div>
                      <div id="group-earlier" data-sidebar="group" style="display:flex;flex-direction:column;">
                        <div data-sidebar="group-content" style="display:flex;flex-direction:column;">
                          <a id="chat-2" href="/c/222" style="height:48px;display:block;">Earlier conversation 1</a>
                          <a href="/c/223" style="height:48px;display:block;">Earlier conversation 2</a>
                          <a href="/c/224" style="height:48px;display:block;">Earlier conversation 3</a>
                          <a href="/c/225" style="height:48px;display:block;">Earlier conversation 4</a>
                        </div>
                      </div>
                    </div>
                    <div data-sidebar="footer">
                      <div id="yt-promo">
                        <a href="https://www.youtube.com/watch?v=dQw4w9WgXcQ">
                          <img src="https://i.ytimg.com/vi/dQw4w9WgXcQ/hqdefault.jpg" />
                          <span>Watch on YouTube</span>
                        </a>
                      </div>
                    </div>
                  </aside>
                </body></html>
                """;
        InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
            @Override
            public void run() {
                webView.setWebViewClient(new android.webkit.WebViewClient() {
                    @Override
                    public void onPageFinished(WebView view, String url) {
                        client.injectSidebarGuard(view);
                        view.evaluateJavascript("""
                                (function() {
                                  var agentPromo = document.getElementById('agent-promo');
                                  var ytPromo = document.getElementById('yt-promo');
                                  var navAgent = document.getElementById('nav-agent');
                                  var chat1 = document.getElementById('chat-1');
                                  var chatList = document.getElementById('chat-list');
                                  var g1 = document.getElementById('group-today').getBoundingClientRect();
                                  var g2 = document.getElementById('group-earlier').getBoundingClientRect();
                                  var noOverlap = g2.top >= g1.bottom - 1;
                                  return [
                                    window.getComputedStyle(agentPromo).display,
                                    window.getComputedStyle(ytPromo).display,
                                    window.__dismissedAgent === true ? 'dismissed' : 'not-dismissed',
                                    window.getComputedStyle(navAgent).display,
                                    window.getComputedStyle(chat1).display,
                                    window.getComputedStyle(chatList).overflowY,
                                    noOverlap ? 'no-overlap' : ('overlap:' + g1.bottom + '>' + g2.top)
                                  ].join('|');
                                })()
                                """, value -> {
                            probe.set(value);
                            latch.countDown();
                        });
                    }
                });
                webView.loadDataWithBaseURL("https://arena.ai/", html, "text/html", "utf-8", null);
            }
        });
        assertTrue("sidebar guard probe timed out", latch.await(15, java.util.concurrent.TimeUnit.SECONDS));
        assertEquals("\"none|none|dismissed|inline|block|auto|no-overlap\"", probe.get());
    }
}
