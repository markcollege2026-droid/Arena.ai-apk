package app.arenawebview.locked.web;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.WebView;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

import java.lang.reflect.Constructor;

import app.arenawebview.locked.policy.ArenaAllowlist;
import app.arenawebview.locked.policy.BlockReason;
import app.arenawebview.locked.policy.PolicyConfig;
import app.arenawebview.locked.policy.PolicyMetrics;

/**
 * On-device behaviour of the Agent Mode connector exception.
 *
 * <p>The policy is pure Java, but the decision that matters here is which WebView owns a page: these
 * tests drive the real {@link PopupRouterClient} and {@link ArenaWebViewClient} and assert that an OAuth
 * window survives the provider -> Arena staging -> callback sequence while the single visible WebView
 * never accepts a provider page.</p>
 */
@RunWith(AndroidJUnit4.class)
public class ConnectorWindowTest {

    private static final PolicyConfig POLICY = ArenaAllowlist.productionConfig();

    @Test
    public void connectorHandOffStaysInOneWindowAcrossTheStagingHop() {
        final RecordingGuardHost host = new RecordingGuardHost(POLICY);
        final WebView[] holder = new WebView[1];
        final boolean[] alive = new boolean[1];
        final boolean[] sawCallback = new boolean[1];
        InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
            @Override
            public void run() {
                WebView popup = new WebView(InstrumentationRegistry.getInstrumentation().getTargetContext());
                holder[0] = popup;
                final PopupRouterClient client = new PopupRouterClient(host, popup, null);

                assertFalse("about:blank must bootstrap the pop-up",
                        client.shouldOverrideUrlLoading(popup, FakeWebResourceRequest.navigation("about:blank")));

                // Arena writes its own staging URL into the blank window before the provider hop.
                assertFalse("the staging page must not be routed into the main view yet",
                        client.shouldOverrideUrlLoading(popup, FakeWebResourceRequest.navigation(
                                "https://arena.ai/api/connectors/github/start")));
                assertFalse("the staging page is not a visible auth window yet", client.isSignInWindow());
                assertNull("nothing may be loaded in the main WebView", host.lastLoadedUrl);

                assertFalse("the provider's login page must load in this window",
                        client.shouldOverrideUrlLoading(popup, FakeWebResourceRequest.navigation(
                                "https://github.com/login/oauth/authorize?client_id=arena")));
                assertTrue("the window is now the in-app sign-in window", client.isSignInWindow());

                assertFalse("the callback staging hop must stay in the same window",
                        client.shouldOverrideUrlLoading(popup, FakeWebResourceRequest.navigation(
                                "https://arena.ai/api/connectors/github/callback?code=abc&state=xyz")));
                sawCallback[0] = "https://arena.ai/api/connectors/github/callback?code=abc&state=xyz"
                        .equals(host.lastSignInWindowNavigated);
                assertFalse("the final provider/consent hop must stay in the same window",
                        client.shouldOverrideUrlLoading(popup, FakeWebResourceRequest.navigation(
                                "https://github.com/login?client_id=arena")));

                alive[0] = popup.getSettings() != null;
            }
        });

        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.SIGN_IN_WINDOWS));
        assertEquals("the first visible URL must be the provider's authorize page",
                "https://github.com/login/oauth/authorize?client_id=arena", host.lastSignInWindowUrl);
        assertTrue("the return hop must be reported as a navigation of the same window", sawCallback[0]);
        assertNull("a connector hand-off must never take over the main WebView", host.lastLoadedUrl);
        assertEquals(0, host.metrics().count(PolicyMetrics.Counter.ROUTED_POPUPS));
        assertTrue("the OAuth WebView must still be alive for window.opener", alive[0]);
        assertNull(holder[0].getParent());
    }

    @Test
    public void everyConnectorProviderCanOpenTheWindow() {
        final String[] urls = {
                "https://github.com/login/oauth/authorize?client_id=arena",
                "https://api.notion.com/v1/oauth/authorize?client_id=arena",
                "https://app.notion.com/install-integration?client_id=arena",
                "https://linear.app/oauth/authorize?client_id=arena",
                "https://api.supabase.com/v1/oauth/authorize?client_id=arena",
                "https://vercel.com/oauth/authorize?client_id=arena",
                "https://www.dropbox.com/oauth2/authorize?client_id=arena",
                "https://accounts.google.com/o/oauth2/v2/auth?client_id=arena",
        };
        for (final String url : urls) {
            final RecordingGuardHost host = new RecordingGuardHost(POLICY);
            InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
                @Override
                public void run() {
                    WebView popup = new WebView(InstrumentationRegistry.getInstrumentation().getTargetContext());
                    PopupRouterClient client = new PopupRouterClient(host, popup, null);
                    assertFalse("must stay in the window: " + url,
                            client.shouldOverrideUrlLoading(popup, FakeWebResourceRequest.navigation(url)));
                    assertTrue("must be recognised as a hand-off: " + url, client.isSignInWindow());
                }
            });
            assertEquals(url, 1, host.metrics().count(PolicyMetrics.Counter.SIGN_IN_WINDOWS));
            assertNull("must not be routed into the main view: " + url, host.lastLoadedUrl);
        }
    }

    @Test
    public void notionPopupLifecyclePassesTransportConsentAndCallbackRequests() {
        final RecordingGuardHost host = new RecordingGuardHost(POLICY);
        final boolean[] aliveBeforeClose = new boolean[1];
        final String authorize = "https://api.notion.com/v1/oauth/authorize?client_id=synthetic";
        final String consent = "https://app.notion.com/install-integration?client_id=synthetic";
        final String callback = "https://arena.ai/?code=synthetic&state=synthetic";

        InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
            @Override
            public void run() {
                PopupHarness popup = createPopupHarness(host);
                assertNull("the WebViewTransport popup must stay hidden until promoted", popup.webView.getParent());
                assertTrue(popup.webView.getWebViewClient() instanceof PopupRouterClient);
                PopupRouterClient client = (PopupRouterClient) popup.webView.getWebViewClient();

                assertFalse("Notion authorize must promote the existing popup",
                        client.shouldOverrideUrlLoading(popup.webView,
                                FakeWebResourceRequest.navigation(authorize)));
                assertTrue(client.isSignInWindow());
                assertEquals(authorize, host.lastSignInWindowUrl);
                assertNull("the promoted Notion authorize request must pass the popup-aware request guard",
                        client.shouldInterceptRequest(popup.webView,
                                FakeWebResourceRequest.navigation(authorize)));

                assertFalse("the audited Notion consent redirect must stay in the same window",
                        client.shouldOverrideUrlLoading(popup.webView,
                                FakeWebResourceRequest.redirect(consent)));
                assertNull("the Notion consent request must pass the popup-aware request guard",
                        client.shouldInterceptRequest(popup.webView,
                                FakeWebResourceRequest.navigation(consent)));

                assertFalse("the Arena OAuth return hop must stay in the same window",
                        client.shouldOverrideUrlLoading(popup.webView,
                                FakeWebResourceRequest.navigation(callback)));
                assertNull("the Arena return request must pass the popup-aware request guard",
                        client.shouldInterceptRequest(popup.webView,
                                FakeWebResourceRequest.navigation(callback)));
                assertEquals(callback, host.lastSignInWindowNavigated);
                assertNull("the connector must never be routed into the primary WebView", host.lastLoadedUrl);
                aliveBeforeClose[0] = popup.webView.getSettings() != null;

                // Production uses a separate Chrome client for window.close(); the activity then releases
                // the popup from the original client's live-window budget before destroying it.
                ArenaWebChromeClient authChrome = new ArenaWebChromeClient(popup.context, host);
                popup.webView.setWebChromeClient(authChrome);
                authChrome.onCloseWindow(popup.webView);
                popup.chrome.releasePopup(popup.webView);
                popup.chrome.destroyPopups();
                popup.primary.destroy();
            }
        });

        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.SIGN_IN_WINDOWS));
        assertEquals(0, host.metrics().count(PolicyMetrics.Counter.BLOCKED_POPUPS));
        assertTrue("the OAuth WebView must remain alive through the callback", aliveBeforeClose[0]);
        assertTrue("window.close must reach cleanup", host.events().contains("popup closed"));
    }

    @Test
    public void googleCalendarPopupLoadsBlankThenGoogleAccountAndReturnsInPlace() {
        final RecordingGuardHost host = new RecordingGuardHost(POLICY);
        final boolean[] aliveBeforeClose = new boolean[1];
        final String account = "https://accounts.google.com/o/oauth2/v2/auth?client_id=synthetic";
        final String callback = "https://arena.ai/?code=synthetic&state=synthetic";

        InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
            @Override
            public void run() {
                PopupHarness popup = createPopupHarness(host);
                PopupRouterClient client = (PopupRouterClient) popup.webView.getWebViewClient();

                assertFalse("Google's named OAuth popup starts at about:blank",
                        client.shouldOverrideUrlLoading(popup.webView,
                                FakeWebResourceRequest.navigation("about:blank")));
                assertNull("the hidden about:blank bootstrap is not sent to the network",
                        client.shouldInterceptRequest(popup.webView,
                                FakeWebResourceRequest.navigation("about:blank")));
                assertEquals(0, host.metrics().count(PolicyMetrics.Counter.SIGN_IN_WINDOWS));

                assertFalse("the Google Calendar OAuth URL must promote this same popup",
                        client.shouldOverrideUrlLoading(popup.webView,
                                FakeWebResourceRequest.navigation(account)));
                assertTrue(client.isSignInWindow());
                assertEquals(account, host.lastSignInWindowUrl);
                assertNull("Google account navigation must pass without widening the primary-page policy",
                        client.shouldInterceptRequest(popup.webView,
                                FakeWebResourceRequest.navigation(account)));

                assertFalse("the OAuth return remains in the auth window",
                        client.shouldOverrideUrlLoading(popup.webView,
                                FakeWebResourceRequest.navigation(callback)));
                assertNull("the return request must pass the same popup guard",
                        client.shouldInterceptRequest(popup.webView,
                                FakeWebResourceRequest.navigation(callback)));
                assertEquals(callback, host.lastSignInWindowNavigated);
                assertNull("Google Calendar auth must not replace the Arena page", host.lastLoadedUrl);
                aliveBeforeClose[0] = popup.webView.getSettings() != null;

                ArenaWebChromeClient authChrome = new ArenaWebChromeClient(popup.context, host);
                popup.webView.setWebChromeClient(authChrome);
                authChrome.onCloseWindow(popup.webView);
                popup.chrome.releasePopup(popup.webView);
                popup.chrome.destroyPopups();
                popup.primary.destroy();
            }
        });

        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.SIGN_IN_WINDOWS));
        assertEquals(0, host.metrics().count(PolicyMetrics.Counter.BLOCKED_POPUPS));
        assertTrue(aliveBeforeClose[0]);
        assertTrue(host.events().contains("popup closed"));
    }

    @Test
    public void mergeOAuthCallbackStaysInThePromotedAuthWindow() {
        final RecordingGuardHost host = new RecordingGuardHost(POLICY);
        final String authorize = "https://accounts.google.com/o/oauth2/v2/auth?client_id=synthetic";
        final String callback = "https://ah.merge.dev/oauth/callback?code=synthetic&state=synthetic";

        InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
            @Override
            public void run() {
                PopupHarness popup = createPopupHarness(host);
                PopupRouterClient client = (PopupRouterClient) popup.webView.getWebViewClient();
                assertFalse(client.shouldOverrideUrlLoading(popup.webView,
                        FakeWebResourceRequest.navigation(authorize)));
                assertTrue("the Google step must promote the same popup", client.isSignInWindow());

                assertFalse("the captured Merge callback must remain in the promoted auth window",
                        client.shouldOverrideUrlLoading(popup.webView,
                                FakeWebResourceRequest.navigation(callback)));
                assertEquals(callback, host.lastSignInWindowNavigated);
                assertNull("the callback must pass the request-layer check",
                        client.shouldInterceptRequest(popup.webView,
                                FakeWebResourceRequest.navigation(callback)));
                assertNull("the callback must not replace the primary Arena page", host.lastLoadedUrl);

                ArenaWebChromeClient authChrome = new ArenaWebChromeClient(popup.context, host);
                popup.webView.setWebChromeClient(authChrome);
                authChrome.onCloseWindow(popup.webView);
                popup.chrome.releasePopup(popup.webView);
                popup.chrome.destroyPopups();
                popup.primary.destroy();
            }
        });

        assertEquals(1, host.metrics().count(PolicyMetrics.Counter.SIGN_IN_WINDOWS));
        assertEquals("the captured callback must not be counted as blocked", 0,
                host.metrics().count(PolicyMetrics.Counter.BLOCKED_POPUPS));
        assertTrue(host.events().contains("popup closed"));
    }

    @Test
    public void promotedAuthPopupStillRefusesUnreviewedHostsSchemesAndPaths() {
        final String[][] refused = {
                {"http://accounts.google.com/signin/v2/identifier", BlockReason.SCHEME_NOT_HTTPS.name()},
                {"https://accounts.google.com:8443/signin/v2/identifier", BlockReason.PORT_NOT_ALLOWED.name()},
                {"https://evil.example/oauth/authorize", BlockReason.HOST_NOT_ALLOWED.name()},
                {"https://api.notion.com/v1/users", BlockReason.PATH_NOT_ALLOWED.name()},
                {"https://ah.merge.dev/", BlockReason.PATH_NOT_ALLOWED.name()},
                {"https://ah.merge.dev/oauth/callback/", BlockReason.PATH_NOT_ALLOWED.name()},
                {"https://ah.merge.dev/oauth/callback/continue", BlockReason.PATH_NOT_ALLOWED.name()},
                {"https://ah.merge.dev/oauth/callback-evil", BlockReason.PATH_NOT_ALLOWED.name()},
                {"https://evil.ah.merge.dev/oauth/callback", BlockReason.HOST_NOT_ALLOWED.name()},
                {"http://ah.merge.dev/oauth/callback", BlockReason.SCHEME_NOT_HTTPS.name()},
                {"https://ah.merge.dev:8443/oauth/callback", BlockReason.PORT_NOT_ALLOWED.name()},
                {"https://calendar.google.com/calendar/u/0/", BlockReason.HOST_NOT_ALLOWED.name()},
                {"data:text/plain,not-allowed", BlockReason.UNSUPPORTED_SCHEME.name()},
                {"blob:https://arena.ai/synthetic-id", BlockReason.UNSUPPORTED_SCHEME.name()},
        };
        for (final String[] testCase : refused) {
            final RecordingGuardHost host = new RecordingGuardHost(POLICY);
            InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
                @Override
                public void run() {
                    WebView popup = new WebView(InstrumentationRegistry.getInstrumentation().getTargetContext());
                    PopupRouterClient client = new PopupRouterClient(host, popup, null);
                    assertFalse(client.shouldOverrideUrlLoading(popup, FakeWebResourceRequest.navigation(
                            "https://accounts.google.com/o/oauth2/v2/auth?client_id=synthetic")));
                    assertTrue("unreviewed navigation must close the popup: " + testCase[0],
                            client.shouldOverrideUrlLoading(popup,
                                    FakeWebResourceRequest.navigation(testCase[0])));
                }
            });
            assertEquals(testCase[0], host.lastPopupBlocked);
            assertEquals(testCase[1], host.metrics().recentBlocks().get(0).reason().name());
            assertNull("a forbidden provider URL must never be routed to the primary view", host.lastLoadedUrl);
        }
    }

    @Test
    public void mainWebViewNeverAcceptsConnectorLoginPages() {
        final RecordingGuardHost host = new RecordingGuardHost(POLICY);
        InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
            @Override
            public void run() {
                WebView view = new WebView(InstrumentationRegistry.getInstrumentation().getTargetContext());
                ArenaWebViewClient client = new ArenaWebViewClient(host);
                assertTrue("the main view must refuse a provider page",
                        client.shouldOverrideUrlLoading(view, FakeWebResourceRequest.navigation(
                                "https://github.com/login/oauth/authorize?client_id=arena")));
                assertTrue("the main view must refuse a Notion consent page",
                        client.shouldOverrideUrlLoading(view, FakeWebResourceRequest.navigation(
                                "https://app.notion.com/install-integration?client_id=arena")));
                assertTrue("the main view must refuse a Dropbox consent page",
                        client.shouldOverrideUrlLoading(view, FakeWebResourceRequest.navigation(
                                "https://www.dropbox.com/oauth2/authorize?client_id=arena")));
                assertTrue("the main view must refuse the Merge callback page",
                        client.shouldOverrideUrlLoading(view, FakeWebResourceRequest.navigation(
                                "https://ah.merge.dev/oauth/callback?code=synthetic&state=synthetic")));
                assertNull("the main view must not load any of them", host.lastLoadedUrl);
                assertNotNull("a refused document must be answered",
                        client.shouldInterceptRequest(view, FakeWebResourceRequest.navigation(
                                "https://github.com/login/oauth/authorize?client_id=arena")));
                assertNotNull("the Merge callback is also refused at the request layer in the primary view",
                        client.shouldInterceptRequest(view, FakeWebResourceRequest.navigation(
                                "https://ah.merge.dev/oauth/callback?code=synthetic&state=synthetic")));
                assertNull("backend API traffic is still unrestricted",
                        client.shouldInterceptRequest(view, FakeWebResourceRequest.subresource(
                                "https://api.github.com/user")));
            }
        });
        for (String url : new String[]{
                "https://github.com/login/oauth/authorize?client_id=arena",
                "https://app.notion.com/install-integration?client_id=arena",
                "https://www.dropbox.com/oauth2/authorize?client_id=arena",
                "https://ah.merge.dev/oauth/callback?code=synthetic&state=synthetic"}) {
            assertTrue("main view must report the refusal: " + url,
                    host.events().contains("navigation blocked " + url));
        }
        assertNotNull(POLICY.evaluatePrimaryDocument("https://github.com/login/oauth/authorize"));
        assertEquals(BlockReason.CONNECTOR_WINDOW_ONLY,
                POLICY.evaluatePrimaryDocument("https://github.com/login/oauth/authorize").reason());
    }

    @Test
    public void connectorPathsOutsideTheReviewedSetStillCloseTheWindow() {
        final RecordingGuardHost host = new RecordingGuardHost(POLICY);
        InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() {
            @Override
            public void run() {
                WebView popup = new WebView(InstrumentationRegistry.getInstrumentation().getTargetContext());
                PopupRouterClient client = new PopupRouterClient(host, popup, null);
                assertFalse(client.shouldOverrideUrlLoading(popup, FakeWebResourceRequest.navigation(
                        "https://github.com/login/oauth/authorize?client_id=arena")));
                assertTrue("an unrelated page on the provider host must be refused",
                        client.shouldOverrideUrlLoading(popup, FakeWebResourceRequest.navigation(
                                "https://github.com/settings/tokens")));
            }
        });
        assertEquals("https://github.com/settings/tokens", host.lastPopupBlocked);
        assertNull(host.lastLoadedUrl);
    }

    private static PopupHarness createPopupHarness(RecordingGuardHost host) {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        WebView primary = new WebView(context);
        ArenaWebChromeClient chrome = new ArenaWebChromeClient(context, host);
        WebView.WebViewTransport transport;
        try {
            Constructor<WebView.WebViewTransport> constructor =
                    WebView.WebViewTransport.class.getDeclaredConstructor(WebView.class);
            constructor.setAccessible(true);
            transport = constructor.newInstance(primary);
        } catch (Throwable t) {
            org.junit.Assume.assumeNoException("WebViewTransport is not constructible on this SDK", t);
            throw new AssertionError("assumption should stop the test", t);
        }

        Message result = new Handler(Looper.getMainLooper()).obtainMessage();
        result.obj = transport;
        assertTrue("onCreateWindow must hand Chromium a guarded popup",
                chrome.onCreateWindow(primary, false, true, result));
        WebView popup = transport.getWebView();
        assertNotNull("WebViewTransport must receive the new WebView", popup);
        assertNull("the new WebView must remain hidden until promoted", popup.getParent());
        return new PopupHarness(context, primary, chrome, popup);
    }

    private static final class PopupHarness {
        final Context context;
        final WebView primary;
        final ArenaWebChromeClient chrome;
        final WebView webView;

        PopupHarness(Context context, WebView primary, ArenaWebChromeClient chrome, WebView webView) {
            this.context = context;
            this.primary = primary;
            this.chrome = chrome;
            this.webView = webView;
        }
    }
}
