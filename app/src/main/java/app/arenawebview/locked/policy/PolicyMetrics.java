package app.arenawebview.locked.policy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Local, in-process record of everything the wrapper allowed and refused.
 *
 * <p>This exists so that the security behaviour of the app is observable on a device: the app can show
 * a copy-to-clipboard report, logcat shows the counters, and the instrumented tests assert on them.
 * In debug builds, a bounded in-memory ring retains query/fragment-stripped blocked destinations. In
 * release builds, the same ring retains only popup-related refusals so the user-requested page-diagnostics
 * gesture can identify a failed in-app authorization window; all other blocked URLs remain unrecorded.</p>
 *
 * <p>Pure Java; unit tested by {@code PolicyMetricsTest}.</p>
 */
public final class PolicyMetrics {

    /** Counters a test or the in-app report can assert on. */
    public enum Counter {
        /** Main-frame navigations that passed the policy. */
        ALLOWED_NAVIGATIONS,
        /** Documents (main frame / iframes / redirects / popups) that were refused. */
        BLOCKED_NAVIGATIONS,
        /** Non-document requests (scripts, images, XHR/fetch, service workers, ...) that were refused. */
        BLOCKED_REQUESTS,
        /** Refusals that arrived with {@code WebResourceRequest.isRedirect()} set. */
        BLOCKED_REDIRECTS,
        /** {@code window.open}/{@code target=_blank} attempts that were refused before any window existed. */
        BLOCKED_POPUPS,
        /** {@code window.open}/{@code target=_blank} targets that were verified and re-routed into the single WebView. */
        ROUTED_POPUPS,
        /** Sign-in windows opened inside the app for a verified sign-in page (never a system browser). */
        SIGN_IN_WINDOWS,
        /** Downloads permitted and handled inside the app. */
        ALLOWED_DOWNLOADS,
        /** Download attempts refused (unverifiable or unsafe URL scheme). */
        BLOCKED_DOWNLOADS,
        /** Attempts to start another Android app, refused in {@code Activity.startActivity(...)}. */
        BLOCKED_EXTERNAL_INTENTS,
        /** File-picker requests permitted for in-app upload. */
        ALLOWED_FILE_CHOOSERS,
        /** File-picker launches refused when unavailable or blocked. */
        BLOCKED_FILE_CHOOSERS,
        /** Camera/microphone requests refused. */
        BLOCKED_MEDIA_PERMISSIONS,
        /** Geolocation requests refused. */
        BLOCKED_GEOLOCATION,
        /** TLS errors refused - {@code SslErrorHandler.proceed()} is never called. */
        BLOCKED_SSL_ERRORS,
        /** Safe Browsing hits sent back to safety. */
        BLOCKED_SAFE_BROWSING,
        /** HTTP basic/digest authentication prompts refused. */
        BLOCKED_HTTP_AUTH,
        /** Client-certificate requests refused. */
        BLOCKED_CLIENT_CERT,
        /** Times the app reset the WebView to the start page because it was not on an approved URL. */
        RECOVERY_RELOADS,
        /** Times the periodic watchdog verified the current URL. */
        WATCHDOG_CHECKS,
        /** Renderer process losses handled by tearing the WebView down. */
        RENDERER_GONE,
        /** Incoming intents from other apps that were ignored (the app has no deep-link handling). */
        IGNORED_INCOMING_INTENTS,
        /** TLS tunnels the in-app egress proxy opened to an allow-listed host on port 443. */
        TUNNELS_OPENED,
        /** {@code CONNECT} requests the egress proxy refused (host not listed, wrong port, malformed). */
        BLOCKED_TUNNELS,
        /** Reloads the user asked for (pull-to-refresh, F5 / Ctrl+R); every one re-verifies the URL first. */
        USER_RELOADS
    }

    /** Where a refused URL was encountered. Labels are stable and suitable for copied diagnostics. */
    public enum BlockContext {
        UNSPECIFIED("unspecified"),
        MAIN_FRAME_NAVIGATION("main-frame-navigation"),
        SUBFRAME_NAVIGATION("subframe-navigation"),
        MAIN_FRAME_REDIRECT("main-frame-redirect"),
        SUBFRAME_REDIRECT("subframe-redirect"),
        MAIN_FRAME_REQUEST("main-frame-request"),
        SUBDOCUMENT_REQUEST("subdocument-request"),
        SUBRESOURCE_REQUEST("subresource-request"),
        MAIN_FRAME_REQUEST_REDIRECT("main-frame-request-redirect"),
        SUBDOCUMENT_REQUEST_REDIRECT("subdocument-request-redirect"),
        SUBRESOURCE_REQUEST_REDIRECT("subresource-request-redirect"),
        POPUP_MAIN_FRAME_NAVIGATION("popup-main-frame-navigation"),
        POPUP_SUBFRAME_NAVIGATION("popup-subframe-navigation"),
        POPUP_MAIN_FRAME_REDIRECT("popup-main-frame-redirect"),
        POPUP_SUBFRAME_REDIRECT("popup-subframe-redirect"),
        POPUP_MAIN_FRAME_REQUEST("popup-main-frame-request"),
        POPUP_MAIN_FRAME_REQUEST_REDIRECT("popup-main-frame-request-redirect"),
        SERVICE_WORKER_REQUEST("service-worker-request"),
        EGRESS_TUNNEL("egress-tunnel"),
        RELOAD_VERIFICATION("reload-verification"),
        RESTORE_VERIFICATION("restore-verification"),
        INTERNAL_NAVIGATION("internal-navigation"),
        FINAL_URL_VERIFICATION("final-url-verification"),
        HISTORY_VERIFICATION("history-verification"),
        PRIMARY_WATCHDOG("primary-watchdog"),
        AUTH_WINDOW_WATCHDOG("auth-window-watchdog"),
        TLS_ERROR("tls-error"),
        SAFE_BROWSING_MAIN_FRAME("safe-browsing-main-frame"),
        SAFE_BROWSING_SUBRESOURCE("safe-browsing-subresource"),
        DOWNLOAD("download"),
        POPUP_CREATION("popup-creation"),
        EXTERNAL_INTENT("external-intent"),
        CAPABILITY("capability");

        private final String label;

        BlockContext(String label) {
            this.label = label;
        }

        public String label() {
            return label;
        }
    }

    /** One refused destination; release builds retain only popup-context events for on-demand diagnostics. */
    public static final class BlockEvent {
        private final BlockReason reason;
        private final BlockContext context;
        private final String host;
        private final String url;
        private final long timestampMs;

        BlockEvent(BlockReason reason, BlockContext context, String host, String url, long timestampMs) {
            this.reason = reason;
            this.context = context == null ? BlockContext.UNSPECIFIED : context;
            this.host = host == null ? "" : host;
            this.url = url == null ? "" : url;
            this.timestampMs = timestampMs;
        }

        public BlockReason reason() {
            return reason;
        }

        public BlockContext context() {
            return context;
        }

        public String host() {
            return host;
        }

        /** Query string and fragment removed; length capped. */
        public String url() {
            return url;
        }

        public long timestampMs() {
            return timestampMs;
        }

        public String describe() {
            String who = host.isEmpty() ? "?" : host;
            return (reason == null ? "?" : reason.name()) + " context=" + context.label()
                    + " host=" + who + " url=" + url;
        }
    }

    private static final int MAX_RECENT_BLOCKS = 50;
    private static final int MAX_URL_LENGTH = 200;
    private static final PolicyMetrics PROCESS_INSTANCE = new PolicyMetrics();

    private final Map<Counter, AtomicLong> counters = new EnumMap<Counter, AtomicLong>(Counter.class);
    private final List<BlockEvent> recentBlocks = new ArrayList<BlockEvent>();
    private volatile boolean blockedUrlDiagnosticsEnabled = true;
    private long sequence;

    public PolicyMetrics() {
        for (Counter counter : Counter.values()) {
            counters.put(counter, new AtomicLong());
        }
    }

    /** The process-wide instance used by the app. */
    public static PolicyMetrics get() {
        return PROCESS_INSTANCE;
    }

    /** Increment a counter by one. */
    public void increment(Counter counter) {
        increment(counter, 1);
    }

    /** Increment a counter by {@code delta}. */
    public void increment(Counter counter, long delta) {
        AtomicLong value = counters.get(counter);
        if (value != null) {
            value.addAndGet(delta);
        }
    }

    /** Current value of a counter. */
    public long count(Counter counter) {
        AtomicLong value = counters.get(counter);
        return value == null ? 0 : value.get();
    }

    /** Record a refusal with unspecified context (primarily for compatibility and policy-only tests). */
    public void recordBlock(BlockReason reason, String host, String rawUrl) {
        recordBlock(reason, host, rawUrl, BlockContext.UNSPECIFIED);
    }

    /** Record a refusal (bounded ring buffer, newest first) with its navigation/network context. */
    public void recordBlock(BlockReason reason, String host, String rawUrl, BlockContext context) {
        synchronized (recentBlocks) {
            sequence++;
            // Release builds retain only the bounded popup trace. The page-diagnostics gesture is an
            // explicit local request; every stored URL is stripped of its query and fragment first.
            if (!blockedUrlDiagnosticsEnabled && !isPopupDiagnosticContext(context)) {
                return;
            }
            String diagnosticHost = host == null || host.isEmpty() ? hostFromUrl(rawUrl) : host;
            BlockEvent event = new BlockEvent(reason, context, diagnosticHost, sanitizeUrl(rawUrl), nowMs());
            recentBlocks.add(0, event);
            if (recentBlocks.size() > MAX_RECENT_BLOCKS) {
                recentBlocks.remove(recentBlocks.size() - 1);
            }
        }
    }

    /**
     * Enable or disable retaining general refused URLs for diagnostics. Release builds still retain
     * query/fragment-stripped popup events only, so an explicit page-diagnostics report can explain a
     * failed popup without keeping unrelated navigation or resource URLs.
     */
    public void setBlockedUrlDiagnosticsEnabled(boolean enabled) {
        synchronized (recentBlocks) {
            blockedUrlDiagnosticsEnabled = enabled;
            if (!enabled) {
                recentBlocks.clear();
            }
        }
    }

    /** Snapshot of the most recent refusals, newest first. */
    public List<BlockEvent> recentBlocks() {
        synchronized (recentBlocks) {
            return Collections.unmodifiableList(new ArrayList<BlockEvent>(recentBlocks));
        }
    }

    /** Number of refusals recorded so far (may exceed {@link #recentBlocks()}.size()). */
    public long recordedBlockCount() {
        synchronized (recentBlocks) {
            return sequence;
        }
    }

    /** Clear every counter and the ring buffer (used between tests and by "clear diagnostics"). */
    public void reset() {
        for (AtomicLong value : counters.values()) {
            value.set(0);
        }
        synchronized (recentBlocks) {
            recentBlocks.clear();
            sequence = 0;
        }
    }

    /** Human readable report, including blocked URLs only when diagnostics are enabled. */
    public String snapshot() {
        return snapshot(blockedUrlDiagnosticsEnabled);
    }

    /** Human readable report; release reports expose only the bounded popup trace. */
    public String snapshot(boolean includeBlockedUrls) {
        StringBuilder sb = new StringBuilder();
        sb.append("Arena WebView (locked) - policy diagnostics\n");
        for (Counter counter : Counter.values()) {
            sb.append(String.format(Locale.US, "%-28s %d%n", counter.name(), count(counter)));
        }
        sb.append("recent blocked destinations (newest first):\n");
        List<BlockEvent> events = recentBlocks();
        if (includeBlockedUrls && blockedUrlDiagnosticsEnabled) {
            if (events.isEmpty()) {
                sb.append("  (none)\n");
            } else {
                for (BlockEvent event : events) {
                    sb.append("  ").append(event.describe()).append('\n');
                }
            }
            return sb.toString();
        }

        sb.append("  (non-popup blocked URL details disabled outside debug builds)\n");
        sb.append("  popup-only details; query and fragment removed:\n");
        boolean foundPopupBlock = false;
        for (BlockEvent event : events) {
            if (isPopupDiagnosticContext(event.context())) {
                sb.append("    ").append(event.describe()).append('\n');
                foundPopupBlock = true;
            }
        }
        if (!foundPopupBlock) {
            sb.append("    (none)\n");
        }
        return sb.toString();
    }

    private static boolean isPopupDiagnosticContext(BlockContext context) {
        if (context == null) {
            return false;
        }
        switch (context) {
            case POPUP_MAIN_FRAME_NAVIGATION:
            case POPUP_SUBFRAME_NAVIGATION:
            case POPUP_MAIN_FRAME_REDIRECT:
            case POPUP_SUBFRAME_REDIRECT:
            case POPUP_MAIN_FRAME_REQUEST:
            case POPUP_MAIN_FRAME_REQUEST_REDIRECT:
            case POPUP_CREATION:
                return true;
            default:
                return false;
        }
    }

    /**
     * Best-effort host extraction for reporting only, used when the policy could not produce a
     * canonical host (for example, a URL rejected for an explicit non-443 port). It never affects a
     * policy decision and refuses ambiguous authorities instead of displaying userinfo or malformed
     * host text.
     */
    private static String hostFromUrl(String rawUrl) {
        if (rawUrl == null) {
            return "";
        }
        int schemeEnd = rawUrl.indexOf("://");
        if (schemeEnd < 0) {
            return "";
        }
        int start = schemeEnd + 3;
        int end = rawUrl.length();
        for (char delimiter : new char[]{'/', '?', '#'}) {
            int index = rawUrl.indexOf(delimiter, start);
            if (index >= 0 && index < end) {
                end = index;
            }
        }
        String authority = rawUrl.substring(start, end);
        if (authority.isEmpty() || authority.indexOf('@') >= 0
                || authority.indexOf('[') >= 0 || authority.indexOf(']') >= 0) {
            return "";
        }
        int colon = authority.lastIndexOf(':');
        if (colon >= 0) {
            if (authority.indexOf(':') != colon) {
                return "";
            }
            String port = authority.substring(colon + 1);
            if (port.isEmpty()) {
                return "";
            }
            for (int i = 0; i < port.length(); i++) {
                if (port.charAt(i) < '0' || port.charAt(i) > '9') {
                    return "";
                }
            }
            authority = authority.substring(0, colon);
        }
        String canonical = UrlPolicy.canonicalizeHost(authority);
        return canonical == null ? "" : canonical;
    }

    /** Removes query string and fragment, then caps the length. */
    static String sanitizeUrl(String rawUrl) {
        if (rawUrl == null) {
            return "";
        }
        int cut = rawUrl.length();
        int query = rawUrl.indexOf('?');
        int fragment = rawUrl.indexOf('#');
        if (query >= 0 && query < cut) {
            cut = query;
        }
        if (fragment >= 0 && fragment < cut) {
            cut = fragment;
        }
        String trimmed = rawUrl.substring(0, cut);
        if (trimmed.length() > MAX_URL_LENGTH) {
            trimmed = trimmed.substring(0, MAX_URL_LENGTH) + "...";
        }
        return trimmed;
    }

    private static long nowMs() {
        return System.currentTimeMillis();
    }
}
