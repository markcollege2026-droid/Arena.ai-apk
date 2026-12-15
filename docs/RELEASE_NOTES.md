# Release notes - Arena WebView (Locked) 1.4.4

Tenth build (`versionCode 10`, `versionName 1.4.4`). Verification-path measurement and cleanup:
`TurnstileProbeTest` runs a real Cloudflare Turnstile widget with Cloudflare's documented
always-passes testing sitekey through the app's full production stack and measures it (216-253 ms
script fetch through the loopback egress proxy across two runs, 5.2-5.75 s to the dummy token,
three requests, zero policy refusals - the pinned challenge paths cover the widget's real production URLs). The sidebar
guard's DOM observer now coalesces rescans to one per 200 ms instead of rescanning on every
mutation. Dead code removed (unused imports, an unreferenced string resource) and MainActivity's
two clipboard helpers unified. The Build APK job retries once on the demonstrated Maven-Central 429
infrastructure flake, and a suite that reports no test cases at all (the demonstrated emulator
"0 test cases" flake) is retried once by scripts/instrumented-run.sh and the responsive probe
before the run is allowed to fail - real test failures are never retried. Full investigation,
before/after test results and the deliberately-untouched
items: [docs/TURNSTILE_PERF_REPORT.md](TURNSTILE_PERF_REPORT.md).

The 2026-12-15 Pixel 8 diagnostics also captured the Merge-hosted OAuth return at
`https://ah.merge.dev/oauth/callback`. The policy permits only that exact host/path in the in-app
connector window; sibling paths, subdomains, cleartext/non-443 transport, and the primary WebView remain
blocked. The host is pinned with subdomains disabled in Android's network security configuration.

---

# Release notes - Arena WebView (Locked) 1.4.3

Ninth build (`versionCode 9`, `versionName 1.4.3`), together with 1.4.1/1.4.2 (`versionCode` 7/8).
These builds address a reported layout failure on a small phone: on a 480x640 screen (369x465 CSS
viewport) the bottom of the agent page showed only the top edge of a card, and nothing could bring
the rest into view. The page's own diagnostics (captured with the new in-app probe) showed why: the
site's app shell is a fixed-height container that *clips* instead of scrolling. The document reports
`scrollHeight == clientHeight`, nothing in the page is scrollable, and the composer - the chat input
and the Agent/Model toolbar, the only way to use the product - hangs below the fold, unreachable
even by pinch-zoom, because the layout viewport itself is only as tall as the screen.

## What is new in 1.4.1 - 1.4.3

* **In-app page diagnostics (`1.4.1`, `1.4.2`).** A read-only probe that runs in whatever page is on
  screen and reports the geometry the page itself sees: viewport, document, everything below the
  fold, every positioned/dialog-like element, every scroll container, and what sits under the screen
  positions being pointed at. Trigger: rest three fingers on the screen for half a second (a haptic
  tick confirms it), or press volume-up three times quickly on devices that have a volume rocker -
  the Qin F21 Pro this was reported on has none, hence the gesture. The report is copied to the
  clipboard. The probe changes nothing, sends nothing; the gesture is observed, never consumed.
* **Small-screen layout guard (`1.4.3`).** `ArenaWebViewClient.LAYOUT_GUARD_SCRIPT`, injected on
  first-party product pages alongside the existing sidebar guard, detects the exact failure above -
  visible in-flow content below the reachable document extent on a page whose document cannot
  scroll - and turns the clipping containers along that content's own ancestor chain into
  scrollable ones (`overflow-y: auto !important`, marked for idempotency). Pages whose document
  scrolls are untouched; so are pages whose content is reachable through an inner scroller; and so
  is any page while a modal dialog is open, so the site's own scroll-lock is never fought. The guard
  has no network, storage or DOM-rewriting powers, records its outcome in
  `data-arena-layout-guard` (surfaced by the diagnostics probe) and re-checks after hydration.
* **Validation.** `LayoutGuardTest` reproduces the clipping shell on an emulator and asserts the
  composer becomes reachable after the guard; `LayoutGuardScriptTest` pins the guard's source
  invariants; `PageDiagnosticsTest` pins the probe. Authoritative run
  [46402142866](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/46402142866):
  **2810 JVM tests, 63 instrumented tests, 0 failures**, all three responsive jobs green, build green.
  The shipped release APK is `versionCode 9` / `versionName 1.4.3`, targetSdk 35, with only `INTERNET`
  and `ACCESS_NETWORK_STATE`; sha256
  `17468aa24bd195e846ba361d83181f695140495f62b467469cfcfd2260251990` (release) and
  `6710d55447714dce66bf7b3fcf971ccf99f0f2eae641c16d9d793a15d5a64adb` (debug), attached to the run as
  the `arena-webview-apk` artifact. The small-screen reproduction evidence (real touch events at
  480x640, both densities) is committed under `docs/evidence/screen-diagnosis/`.

---

# Release notes - Arena WebView (Locked) 1.4.0

Sixth build (`versionCode 6`, `versionName 1.4.0`). This release is based on a fresh, Actions-only
audit of the live site and its linked help/blog pages. It adds Agent Mode connector OAuth hand-offs
in the existing in-app window, updates the host/pin set to the audited state, and measures that the
enlarged Agent Mode page and its sidebar remain fully scrollable at three screen sizes.

## What is new in 1.4.0

* **Re-audited site set.** Main root, `/agent`, `/code`, `/history/search`, the changelog, `/about`,
  `/blog`, blog posts, `/cms/` (redirect), `www.`, `agent.` and `code.` still resolve to the expected
  first-party pages. Terms and privacy redirect to `help.arena.ai`, which remains reachable.
  `auth.`, `cdn.` and `indexable.arena.ai` serve resources but their document roots return 404, so
  they were moved to `Role.RESOURCE` (sub-resources/subdocuments only). `blog.arena.ai` and
  `news.arena.ai` were removed: both return 522 and the site links the blog at `arena.ai/blog`.
* **Agent Mode connectors.** Official documentation and the 2026-10-27 Arena blog post list GitHub,
  Notion, Linear, Supabase, Vercel, Dropbox and Google Workspace (Drive/Docs/Sheets/Slides, Gmail,
  Calendar). 1.4.0 adds `Role.CONNECTOR` entries with exact paths for the OAuth authorize/login/consent
  URLs that the CI audit confirmed on the live providers, plus provider assets as resource-only.
  Google Workspace continues through the existing `accounts.google.com` entry. Connector hand-offs are
  kept in the single in-app OAuth window across provider login, Arena staging/callback and follow-up
  provider pages, so `window.opener`/`postMessage` can complete. The main WebView rejects connector
  pages (`CONNECTOR_WINDOW_ONLY`). An Arena staging URL in a blank pop-up gets at most 8 seconds of
  hidden grace; otherwise the normal one-WebView routing wins.
* **Security impact and sandbox preservation.** No system browser, Custom Tab or external `startActivity`
  was added. The egress guard, HTTPS-only rule, port-443-only tunnels, system-CA-only TLS config,
  Safe Browsing, hardened WebView settings, CAPTCHA non-bypass and no-JavaScript-bridge invariants are
  unchanged. The exception is *which URLs may be displayed in the one OAuth window*: exact connector
  pages are added there and nowhere else. `network_security_config.xml` mirrors the audited hosts.
* **Responsive verification.** `ResponsiveScrollTest` runs in CI at 720x1280, 1280x720 and 800x1280.
  Every run reported `page-bottom-ok`, `sidebar-scrollable`, `sidebar-bottom-ok`, `no-overlap` and
  `last-visible`: the 2400px page scrolls to its end and the last of ten sidebar conversations is
  reachable; promo cards do not overlap thread groups. The workflow annotations and uploaded evidence
  contain the raw probe, logcat and Gradle output for each size.
* **Validation.** Actions run
  [45869528987](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/45869528987):
  2801 JVM tests, 62 instrumented tests and all three responsive jobs passed with 0 failures. The
  shipped release APK is `versionCode 6` / `versionName 1.4.0`, targetSdk 35, with only `INTERNET`
  and `ACCESS_NETWORK_STATE`; sha256
  `e5ef275ff6c059cd1c313f0ef4be49f75a539bc010587b76108cf7fec50e068b`.

## Known limitations / external requirements

* A real connection still needs a logged-in Arena account, a provider account, the provider's live
  consent screen, per-turn connector opt-in in Arena and network access to the pinned hosts. CI
  verifies routing, policy and rendering with synthetic OAuth URLs; it cannot type a user's password
  or approve a real consent screen.
* Only the exact audited OAuth paths are displayable. A provider that changes its authorize/login
  path, adds a new domain, or requires an unreviewed interstitial will be refused; update the allow-list
  deliberately after a new audit.
* Some Arena pages are protected by Cloudflare verification and the CI runner receives HTTP 403 on
  `/leaderboard`; live sign-in probes depend on Google/Cloudflare serving a form to an embedded WebView.
  This app does not solve or bypass those challenges - the user does.
* Connected services' own APIs are reached as generic HTTPS sub-resources/`CONNECT` tunnels; their
  *pages* are confined to the OAuth window, so a connector that tries to open its full web app as a
  page will be refused by design.

---

# Release notes - Arena WebView (Locked) 1.3.1

Fifth build (`versionCode 5`, `versionName 1.3.1`). It adds automatic removal of left-sidebar promotional
pop-up cards (`"Try Agent Mode"` banners and YouTube video promos) and ensures the left-sidebar
conversation list is always vertically scrollable on small screens without compressing or layering thread
groups on top of one another.

## What is new in 1.3.1

* **Automatic left-sidebar promo card dismissal & removal (`ArenaWebViewClient.SIDEBAR_GUARD_SCRIPT`).**
  Injects a `MutationObserver` and scoped CSS on first-party Arena.ai pages that detects promotional
  callout cards inside the sidebar (`"Try Agent Mode"`, YouTube video promos, and dismissible footer
  banners), clicks their dismiss button so dismissal state persists, and collapses the promo container
  (`display: none !important`) while protecting `<nav>`, `[data-sidebar="header"]`,
  `[data-sidebar="menu"]`, `[data-sidebar="content"]`, and `[data-sidebar="group"]`.
* **Small-screen sidebar scrollability without overlapping thread groups.**
  Enforces `overflow-y: auto !important; flex: 1 1 0% !important; min-height: 160px !important;` on
  `[data-sidebar="content"]` (`[data-slot="sidebar-content"]`) and `flex-shrink: 0 !important;` on
  `[data-sidebar="group"]` and `[data-sidebar="group-content"]` so date-grouped conversation sections
  never shrink below their content height or overlap adjacent thread groups.
* **Verified in CI:** JVM unit test suite and 57/57 emulator instrumented tests on Android API 34 passed
  with 0 failures (including `NavigationGuardTest.sidebarGuardHidesPromoCardsAndMakesSidebarScrollable`,
  which verifies promo removal, scrollability, and bounding-box non-overlap across thread groups).

---

# Release notes - Arena WebView (Locked) 1.3.0

Fourth build (`versionCode 4`, `versionName 1.3.0`). It loosens backend/sub-resource network, download,
and upload restrictions so Arena.ai's full web functionality (third-party APIs, CDNs, WebSockets,
attachment uploads, and file/media exports) works seamlessly, while keeping the strict UI sandbox,
navigation allow-list, and anti-escape guarantees intact.

## What is new in 1.3.0

* **Strict UI sandbox & page/frame allow-list preserved (`DOCUMENT` and `SUBDOCUMENT`).**
  Top-level navigations and embedded frames (`Sec-Fetch-Dest: iframe/frame/embed/object/fencedframe`)
  remain strictly bound to `ArenaAllowlist`: only Arena.ai first-party pages, Google Sign-In
  (`accounts.google.com`), and the path-pinned Google/Cloudflare/hCaptcha challenge frames may render.
  Users still cannot browse to arbitrary websites, open external browsers/apps, or trigger deep links.
* **Automatic return to the main page after Google Sign-In.**
  When an OAuth redirect in the in-app `AuthWindow` completes and lands back on the root main page
  (`https://arena.ai/`) without OAuth callback parameters (`code`, `state`, `id_token`, `token`, etc.),
  `MainActivity.onSignInWindowNavigated` automatically closes the sign-in modal and returns the user to
  the main page, while intermediate callback hops stay open until `window.opener` / `postMessage` /
  `window.close()` complete.
* **Unrestricted HTTPS port-443 backend & sub-resource connectivity.**
  `TrafficClass.SUBRESOURCE` (`fetch`, XHR, scripts, stylesheets, images, media, fonts, service-worker
  requests) and `UrlPolicy.evaluateTunnel` (loopback `CONNECT` proxy for HTTPS and `wss://` WebSockets)
  now permit any valid canonical ASCII DNS host on port `443`. Cleartext `http://`, unsafe schemes
  (`file:`, `javascript:`, `intent:`), non-443 ports, IP literals (`127.0.0.1`, `10.0.2.2`, `[::1]`),
  `localhost`, `userinfo@host`, backslashes, and trailing-dot/non-ASCII hosts remain blocked.
* **In-app file downloads enabled.**
  `WebViewHardening.BlockingDownloadListener` checks download URLs against `evaluateRequest(url)`:
  * Valid `https://` downloads are enqueued via Android's `DownloadManager` into
    `Environment.DIRECTORY_DOWNLOADS` with sanitized filenames and cookies from `CookieManager`, without
    launching any external viewer or browser intent.
  * `data:` and allow-listed `blob:` downloads are decoded in-process and written to the app's downloads
    directory (`getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)`).
  * Unsafe download URLs (`http://`, `file://`, `javascript:`, untrusted `blob:` origins) are still
    refused and counted under `BLOCKED_DOWNLOADS`.
* **Scoped `content://` file uploads enabled.**
  * `WebViewHardening` enables `setAllowContentAccess(true)` while keeping `setAllowFileAccess(false)`,
    `setAllowFileAccessFromFileURLs(false)`, and `setAllowUniversalAccessFromFileURLs(false)`.
  * `ArenaWebChromeClient.onShowFileChooser` delegates to `MainActivity.onFileChooserRequested`, which
    opens a narrow `Intent.ACTION_OPEN_DOCUMENT` (`CATEGORY_OPENABLE`) picker via
    `super.startActivityForResult` and validates results with `extractSelectedContentUris` so only
    `content://` URIs are ever returned to the WebView (`file://` URIs are rejected).
* **Verified in CI:** JVM unit test suite and 56/56 emulator instrumented tests on Android API 34 passed
  with 0 failures, and live `arena.ai` smoke testing confirmed 0 blocked sub-resource requests during
  page load.

---

# Release notes - Arena WebView (Locked) 1.2.0

Third build. It closes the one gap SECURITY.md had always listed first - connections the `WebViewClient`
hooks never see - adds a way to **reload the page without leaving the app**, and carries the code-review
follow-ups below. Nothing new becomes reachable.

## What is new in 1.2.0

* **Every connection the WebView opens now goes through an in-app egress guard.** At start-up the app
  starts a tiny `CONNECT`-only proxy on `127.0.0.1` (`net/EgressProxy`, pure Java, 500 lines) and pins
  the WebView to it with `androidx.webkit.ProxyController` (`web/EgressGuard`): one rule for every
  scheme, no direct fallback, no implicit localhost bypass, never cleared. The proxy opens a tunnel only to an allow-listed host on
  port 443 and answers `403` to anything else, so a **WebSocket**, a worker fetch, a preconnect - anything
  that used to bypass `shouldInterceptRequest` - is stopped at the host level, counted
  (`BLOCKED_TUNNELS`) and listed in the diagnostics report as `connect://host:port`. Nothing is loaded
  before the WebView has confirmed the guard is in place; if the device's WebView cannot be routed (no
  `PROXY_OVERRIDE` support, i.e. a very old System WebView) the app shows an error and loads nothing
  rather than loading unguarded. The proxy never terminates TLS; certificate checks and the system-CA-only
  trust policy are untouched. Side effects: no HTTP/3 (QUIC does not traverse a `CONNECT` tunnel), and a
  device-wide HTTP proxy is chained through instead of bypassed.
* **Reload without leaving the app.** Pull down from the top edge of the page, press F5 / Ctrl+R / a
  keyboard's refresh key, or use the overlay button. A reload is a navigation: the current URL is verified
  again first (`MainActivity.reloadCurrentPage`, the only `WebView.reload()` call site), and a page that
  no longer passes is replaced by the start page instead. Counted as `USER_RELOADS`.
* **Watchdog: immediate check on resume, then every 3 seconds** (was every second). The request layer
  and the egress guard refuse an off-policy load before it starts; the watchdog is the last line, not the
  first, and no longer needs to wake the main thread once a second.
* **Documentation now matches the code on three points** found in the review: the single deliberate
  user-agent change (the `; wv` WebView marker is removed; nothing else is impersonated) is disclosed
  instead of being contradicted by a "no user-agent spoofing" sentence; `accounts.google.com` is
  documented as allowed in the main view as well as in the sign-in window (which is what the live test
  always exercised); and the WebSocket limitation is restated as "host-checked, not content-checked".
* **Dependencies:** `androidx.webkit:webkit:1.12.1` (the only supported API for a WebView proxy) and
  `androidx.swiperefreshlayout:swiperefreshlayout:1.1.0`. No permission changes; the CI badging check is
  unchanged.
* **New tests:** `EgressProxyTest` (the proxy on real loopback sockets with a fake upstream: transparent
  bytes both ways, every refusal class, `502` on upstream failure, concurrency), `TunnelPolicyTest`
  (including "the tunnel decision is never looser than the navigation decision" across the whole case
  table), two new source invariants (one `reload()` call site; no load before the guard, no direct
  fallback, loopback only), and on the device `EgressGuardTest` (raw `CONNECT` to the running guard, a
  page-script WebSocket to a foreign host, a second plain WebView). JVM suite: 2420 tests; device suite:
  55 tests. The green run and what its device log shows - including Chromium's own autofill query to
  `content-autofill.googleapis.com` being refused, a connection no previous build could see - is in
  TEST_REPORT.md.

## Code-review follow-ups (also in this build)

Changes from the examination documented in `REVIEW.md`. Two things that the documentation already
promised are now true in the code, and one crash-recovery path now follows the platform contract.

* **`arena.ai.` (trailing dot) is refused**, as README rule 2 always said. The policy used to fold it into
  `arena.ai`; a browser treats it as a different origin, so such a page would have been a logged-out,
  CORS-broken copy of the site. Found by a differential fuzz against the WHATWG URL parser (446 of
  80,000 mutated inputs disagreed, all of this one shape; now 0).
* **A `blob:` URL is judged by its origin, as an embedded document.** Blobs minted by the CAPTCHA and
  identity *frames* (asset hosts, path-pinned) were refused because the blob's UUID was treated as a path
  on the host and the origin was asked the "may this be the page?" question. A blob is still never a page
  or a frame.
* **`PolicyConfig` refuses an allow-list that names a host twice** instead of silently using the first
  entry, and the primary URL must be a product page (not merely "allowed", which `about:blank` is).
* **A missing traffic class fails closed** instead of throwing inside a WebView callback.
* **A lost renderer process now destroys the dead WebView and attaches a fresh one** on the start page
  (the previous code reloaded into the dead view, which shows nothing). A dead sign-in window or hidden
  pop-up is simply closed.
* **A restored session is verified synchronously** before it can be displayed (previously: on the first
  watchdog tick, up to one watchdog interval later).
* **The network-layer check asks the document question for main-frame requests** instead of the
  sub-resource question for everything.
* **New tests:** `UrlPolicyFuzzTest` (seeded, 40,000 mutated URLs x 3 traffic classes, invariants rather
  than expectations - kills the six policy mutants tried in the review), `PolicyConfigTest`, 20 new table
  rows, and a source invariant for the renderer-loss path. JVM suite: 2397 tests.

# Release notes - Arena WebView (Locked) 1.1.0

Second build of the locked-down WebView wrapper for **https://arena.ai/**. It adds **sign-in with a
Google account** and lets the site's **CAPTCHA widget load so the user can answer it** - both as narrowly
as the flows tolerate, and without the wrapper ever touching a credential or a challenge.

> The 1.0.0 notes are kept at the bottom of this file. The APK for 1.1.0 is published by the Actions run
> only after its three jobs pass; the checksum section below is filled in from that run.

## What is new in 1.1.0

* **"Continue with Google" works as far as the site and Google allow it.** `accounts.google.com` is the
  only third-party host that can ever become a visible page, and only inside a new in-app sign-in window.
* **The sign-in window** is a plain view inside the existing activity - not a second activity, not a
  system browser, not a Custom Tab. It exists because Google's hand-off is an OAuth *pop-up*: the page
  that opened the window receives the result through `window.opener`, so the window must stay alive. It
  can always be closed by the user; the guard closes it on `window.close()`, on back, on
  `onDestroy`, and whenever the watchdog sees it off-policy; and it is fenced to Google's sign-in pages
  plus the return hop to Arena.ai.
* **Google's supporting assets are path-pinned and asset-only** (`ssl.gstatic.com/accounts/`,`/gsi/`;
  `www.gstatic.com/accounts/`,`/gsi/`,`/recaptcha/`; `apis.google.com/js/`,`/gsi/`;
  `fonts.gstatic.com/s/`; `lh3.googleusercontent.com/a/`). None of them can be displayed as a page.
* **CAPTCHAs render, and only you answer them.** reCAPTCHA and Cloudflare Turnstile widget assets
  (`www.google.com/recaptcha/`, `www.recaptcha.net/recaptcha/`, `www.gstatic.com/recaptcha/`,
  `challenges.cloudflare.com/turnstile/`) are reachable as sub-resources only. There is still no
  JavaScript bridge, no injected script and no solver: the wrapper does not read, pre-answer, automate
  or bypass a challenge, and Gmail, Drive, Docs, Play, `googleapis.com`, Google Search outside
  `/recaptcha/` and every other third party stay unreachable.
* **Two bugs found and fixed while building this** (both would have hurt sign-in specifically): the
  sign-in window had no `WebChromeClient`, so a page's `window.close()` could never end the hand-off and
  the window would have lingered; and every hidden pop-up leaked, because the teardown was posted
  through `WebView.post()` on a view that is never attached, so after three pop-ups the app would have
  refused all further `window.open()` calls. Details in TEST_REPORT.md §2.
* **The bug that mattered most, found by a user report and fixed here.** The first build could open the
  sign-in screens but could not submit an email in either form (the prompt sat superimposed over the
  typed address). Three silent policy gaps caused it: Google's identity UI is served from content-hashed
  paths under `www.gstatic.com/_/mss/...` that the allow-list had pinned away (so the page never became
  interactive), CAPTCHA widget **iframes** were judged as if they were the app's own page (so the widget
  never rendered and no form could get its token), and Turnstile's real challenge frame lives under
  `/cdn-cgi/challenge-platform/`, not `/turnstile/`. Fixed with a new `SUBDOCUMENT` traffic class (an
  iframe may embed an asset host; the app is still never navigated to one), asset-only hosts without
  brittle path pins where Google's paths are content-hashed (a reviewed exception, pinned by test),
  Turnstile's real paths, refusal logging (one logcat line per distinct refused destination), and a
  device-side invariant that fails the build if any allow-listed host is ever refused while the real
  sign-in page and the site's CAPTCHAs load.
* **A third bug, found by CI:** the new sign-in copy contained an unescaped apostrophe in a string
  resource, which `aapt2` rejects - a resource rule the JVM suite could not see. Fixed, and
  `ResourcePolicyTest` now applies that rule (plus duplicate resource names and the network-config
  wiring) on the JVM.
* Version bumped to `versionCode 2` / `versionName 1.1.0`; `accounts.google.com` added to the pinned
  `network_security_config.xml` host list (which the unit suite asserts is a subset of the runtime
  allow-list).

## What it is

A single-activity Android app that renders the real, live arena.ai site in one hardened WebView and
refuses to load anything that is not on a short, exact allow-list of first-party hosts. It is a wrapper,
not a clone: no page of the Arena.ai interface is reimplemented or restyled, no JavaScript bridge exists,
and nothing in the app touches Arena.ai authentication, CAPTCHA or access rules.

## Highlights

* **Exact-host allow-list** (no wildcards): `arena.ai`, `www.`, `auth.`, `cdn.`, `agent.`, `code.`,
  `indexable.`, `blog.`, `news.`, `help.`, `status.`, `trust.arena.ai` - plus the sign-in and
  CAPTCHA entries described above and nothing else.
* **HTTPS only**, port 443 only, no `userinfo@host`, no IP literals, no lookalike domains.
* Navigations, redirects, iframes, sub-resources, `window.open` pop-ups and service-worker traffic all
  pass through the same fail-closed policy; a URL that cannot be parsed is refused.
* Off-policy requests are answered with an in-process empty response, so nothing leaves the device.
* External apps are unreachable: `startActivity*` is refused, downloads are refused, file uploads, media
  capture and geolocation prompts are denied.
* Back navigation stays inside the app; leaving needs a deliberate double press.
* A blocked navigation shows a native explanation card with the reason, plus a diagnostics report that can
  be copied from the app.

## Verified for this release

* **2225 JVM tests, 0 failures** against a real `javac` and JVM while preparing the change (272-case URL
  table x 8 assertions, allow-list regression over the whole enforced set, back navigation, metrics,
  policy purity, manifest + network security config, source invariants). The GitHub Actions run re-runs
  the same suite with the project's JDK 17/Gradle toolchain and is the authoritative result.
* **52 instrumented tests** on an API 34 emulator: WebView settings, navigation/redirect/iframe/request
  guards, all three pop-up outcomes, the sign-in window itself (hosting, reuse, close, back), escape
  attempts, watchdog recovery, back handling, downloads - plus two device probes that *log* what Google
  and the site actually served. On the first 1.1.0 run 45 passed; the one failure was a test reading a
  WebView's state from the wrong thread (a bug in the test, fixed). The probes reported that arena.ai
  uses **Google reCAPTCHA Enterprise** on exactly the hosts this build allows (`window.grecaptcha`
  present) and that Google **served its real sign-in identifier page to this WebView** - evidence that
  the mechanism and the allow-list are wired to reality, not a claim that a human completed a sign-in.
* **APK checksums and `aapt2` badging** for 1.1.0 are printed by that run and filled in below.

On the 1.0.0 emulator run the wrapper reached `https://arena.ai/`, the site's own JavaScript executed
(`evaluateJavascript` returned `2`), and the page's third-party beacons
(`static.cloudflareinsights.com`, `browser-intake-us3-datadoghq.com`) were refused by the policy.

See [TEST_REPORT.md](../TEST_REPORT.md) for what each test proves and [EVIDENCE.md](EVIDENCE.md) for the
raw CI output.

## Checksums

For 1.1.0, from the green run [38321983881](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/38321983881) (commit `4685e71`):

```
6184548f1af25b4e90102834ebced1b92576fa1fe6777b888e7a2aade634bad3  app/build/outputs/apk/release/app-release.apk
86d9bdc8405cd4fcee96b4b3d840bb0c57a174596ef1b433c833804eff3d445a  app/build/outputs/apk/debug/app-debug.apk
```

and the same run prints both hashes
(`APK-SHA256SUMS.txt` next to the APKs). Nothing is claimed here until that run exists.

For reference, the 1.0.0 release was built by
[run 38289760091](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/38289760091) from
commit `5134404` (tag `v1.0.0`):

```
dcf418e8438071badf57f52411533f9b2a9fa987b07e52311ffc6af608500a3a  app-release.apk   (42,420 bytes)
ac9a86673d0c18faa14e806712b3e89fdd929b57bc4449c107ee7e7c5743ec1f  app-debug.apk     (53,560 bytes)
```

Verify with `sha256sum app-release.apk` (or `certutil -hashfile app-release.apk SHA256` on Windows)
before installing; `APK-SHA256SUMS.txt` and the full `aapt2` badging output are attached next to the
APKs. APKs are not bit-for-bit reproducible across builds (signing timestamps), so rebuilding from
source yields a different checksum than the one above.

## Signing

The APK attached here is signed with the **demo key committed in the repository**
(`keystore/arena-webview-demo.p12`, password `arenawebview`). That key is public by design - it makes the
build verifiable by anyone, and it is explicitly not a production signing key. Build from source or set
the `SIGNING_*` environment variables / repository secrets to use your own key.

## Known limitations (unchanged from the README)

* **Google decides whether to serve its sign-in form to an embedded browser.** `accounts.google.com` is
  reachable and displayed in the in-app window, but Google documents WebView sign-in as unsupported and
  commonly answers with a "this browser or app may not be secure" page. This app reports that outcome
  rather than working around it (no user-agent spoofing, no Custom Tab, no `ACTION_VIEW`); Arena.ai's own
  email/password sign-in inside the same WebView is unaffected.
* **A CAPTCHA has to be answered by you**, and a challenge that never clears ends in the app's own
  "cannot load" message.
* WebSocket and WebRTC payloads cannot be inspected by `shouldInterceptRequest`; their handshake URL is
  policy-checked, the stream is not.
* A rooted device or a repackaged APK defeats all of this.
* Only the hosts on the allow-list are reachable; if Arena.ai ever serves a required asset from a new
  host, the wrapper refuses it and reports it instead of silently following.

---

# Release notes - Arena WebView (Locked) 1.0.0

First public build of the locked-down WebView wrapper for **https://arena.ai/** (no Google sign-in, no
CAPTCHA hosts: every third-party host was refused). Its verified results were 1640 JVM tests, 32
instrumented tests and the release + debug APKs built by
[run 38289760091](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/38289760091) from
commit `5134404` (tag `v1.0.0`), with `app-release.apk`
`dcf418e8438071badf57f52411533f9b2a9fa987b07e52311ffc6af608500a3a` (42,420 bytes).
