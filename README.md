# Arena.ai APK - locked-down WebView wrapper

An Android app that shows **https://arena.ai/** in a single WebView and refuses to go anywhere else.
It is a wrapper around the real, live site - it does not reimplement, replace or restyle the Arena.ai
UI, and it does not touch Arena.ai's authentication, CAPTCHA or access rules.

**Installable APK:** [Releases page](https://github.com/markcollege2026-droid/Arena.ai-apk/releases) -
or download the `arena-webview-apk` artifact from the [Actions runs](https://github.com/markcollege2026-droid/Arena.ai-apk/actions).

**Package:** `app.arenawebview.locked` · **versionName:** 1.4.4 (`versionCode 10`) · **minSdk:** 24 (Android 7.0) ·
**targetSdk:** 35 · **permissions:** `INTERNET`, `ACCESS_NETWORK_STATE` only.

> Read [SECURITY.md](SECURITY.md) for the threat model and an honest list of what a WebView wrapper
> *cannot* police. Read [TEST_REPORT.md](TEST_REPORT.md) for what has actually been executed and
> measured, and [docs/EVIDENCE.md](docs/EVIDENCE.md) for the raw CI output.

**What is new in 1.4.0-1.4.4 - connectors, measured responsive pages, reachable small-screen
layouts and a verified-fast Turnstile path:**

* **Verification path measured and kept honest (`1.4.4`).** `TurnstileProbeTest` drives a real
  Cloudflare Turnstile widget - configured with Cloudflare's official always-passes *testing*
  sitekey, so no real challenge is triggered - through the app's full production stack: the loopback
  egress proxy, the hardened WebView and the real policy clients. Measured on CI (two runs): the challenge
  script crossed the proxy in 216-253 ms, the widget used three requests total, and the dummy token
  arrived in 5.2-5.75 s end-to-end, with zero policy refusals - the pins
  (`/turnstile/`, `/cdn-cgi/challenge-platform/`) cover the widget's real production URLs. The same
  release coalesces the sidebar guard's DOM-observer work into one rescan per 200 ms (it previously
  rescanned the whole sidebar on every mutation - exactly during streaming and challenge rendering)
  and documents the full investigation in
  [docs/TURNSTILE_PERF_REPORT.md](docs/TURNSTILE_PERF_REPORT.md), including what was deliberately
  left untouched (site-side script scheduling, preconnect hints, Arena's server-side siteverify).

* **Clipped content becomes reachable on small screens (`1.4.3`).** On short viewports (reported on a
  480x640 phone with a 369x465 CSS viewport) the site's agent page renders a fixed-height app shell
  that *clips* its composer instead of scrolling: the document cannot scroll, no container is
  scrollable, and the chat input hangs below the fold, unreachable - the "top of a dialog box stuck at
  the bottom of the screen". `ArenaWebViewClient.LAYOUT_GUARD_SCRIPT`, injected on first-party product
  pages alongside the sidebar guard, detects exactly that situation - visible in-flow content below
  the reachable document extent while the document cannot scroll - and turns the clipping containers
  along that content's own ancestor chain into scrollable ones (`overflow-y: auto`). Pages whose
  document scrolls, pages whose content is reachable through an inner scroller, and any page while a
  modal dialog is open are left untouched; the guard has no powers beyond adjusting that overflow.
  Verified on an emulator by `LayoutGuardTest`, which reproduces the clipping shell and asserts the
  composer becomes reachable.
* **In-app page diagnostics (`1.4.1`/`1.4.2`).** A read-only geometry probe for layout reports that CI
  cannot reproduce: rest three fingers on the screen for half a second (or press volume-up three times
  on devices that have a rocker) and a report - app/device/WebView facts plus the live page's own
  viewport, document, below-fold, positioned, dialog and scroll-container measurements - is copied to
  the clipboard. See "Reporting a layout problem" above.

* **Connector OAuth hand-offs work inside the app.** The live site audit (see
  [docs/evidence/site-audit/site-audit.md](docs/evidence/site-audit/site-audit.md) and the official
  Arena blog/help articles) found that Agent Mode can connect GitHub, Notion, Linear, Supabase, Vercel,
  Dropbox and Google Workspace. 1.4.0 adds a narrow `Role.CONNECTOR` policy class with exact host **and
  path** pins for `github.com/login/oauth/authorize` + `/login`, `api.notion.com/v1/oauth/authorize`,
  `app.notion.com/install-integration`, `www.notion.so/login` + `/logout`, `linear.app/oauth/authorize`
  + `/login`, `api.supabase.com/v1/oauth/authorize`, `supabase.com/login`,
  `vercel.com/oauth/authorize` + `/login`, `www.dropbox.com/oauth2/authorize` +
  `/oauth2/authorize_error` + `/login`. Pixel 8 diagnostics also captured the Merge return at
  `ah.merge.dev/oauth/callback`; that exact host and exact path are permitted only in the in-app
  connector OAuth window. Google's existing `accounts.google.com` sign-in entry covers the
  Workspace/Google connector hand-off. These pages may be shown **only** in the one in-app OAuth
  window; the main WebView refuses them with `CONNECTOR_WINDOW_ONLY`. The pop-up WebView now survives
  the provider login/consent page, Arena's staging/callback hop and the next provider step, so
  `window.opener`/`postMessage` can complete the flow. A first-party staging URL in a blank pop-up is
  held hidden for at most **8 seconds**; if no OAuth URL arrives, ordinary single-WebView routing wins.
  Provider assets (for example `github.githubassets.com`) stay resource-only.
* **Site audit refreshed from live pages.** `blog.arena.ai` and `news.arena.ai` were removed (both
  return 522; the blog lives at `arena.ai/blog`). `auth.`, `cdn.` and `indexable.arena.ai` are
  resource-only endpoints (document roots return 404) rather than page-capable hosts. `www.`,
  `agent.` and `code.arena.ai` redirect to the canonical product pages. Terms and privacy links land
  on `help.arena.ai`, which remains page-capable. The domain/trust-anchor configuration in
  `network_security_config.xml` was aligned with the audited hosts.
* **Responsive page verified on three screen sizes.** A new `ResponsiveScrollTest` measures the real
  document and sidebar scroll offsets with JavaScript in a real WebView. CI runs it at 720x1280,
  1280x720 and 800x1280. All three report `page-bottom-ok`, `sidebar-scrollable`,
  `sidebar-bottom-ok`, `no-overlap` and `last-visible` - the enlarged Agent Mode page and the last
  conversation are reachable without guessing, on portrait and landscape screens.
* **Security posture is unchanged at the network layer.** Cleartext HTTP, non-443 ports, IP literals,
  `localhost`, userinfo and trailing-dot/non-ASCII hosts remain refused, all WebView traffic still
  goes through the loopback `CONNECT` egress guard, sub-resource HTTPS requests can still reach any
  canonical backend host, and the system-CA-only TLS policy has no debug override.

**Limits you should know about:** consent screens must be served from the exact reviewed paths - an
unreviewed path on a provider host is refused and closes only that OAuth window. A successful live
login needs a real Arena account, a real provider account, the provider's consent page, network
access to the pinned hosts and Arena being available (the runner is often challenged by Cloudflare).
CI proves routing/policy and page rendering; it does **not** prove a human's credentials or a
provider's live consent screen. See [SECURITY.md](SECURITY.md), [TEST_REPORT.md](TEST_REPORT.md) and
[docs/RELEASE_NOTES.md](docs/RELEASE_NOTES.md) for the threat model, exact results and limitations.

**1.3.1 / 1.3.0 background:**
* **Left-sidebar promo removal & small-screen scrollability (`1.3.1`):** Automatically dismisses and
  hides left-sidebar promotional/callout cards (such as `"Try Agent Mode"` banners and YouTube video
  promos) via a `MutationObserver` + scoped CSS injected in `ArenaWebViewClient`, while preserving
  `flex-shrink: 0` on thread groups (`[data-sidebar="group"]`, `[data-sidebar="group-content"]`) and
  `overflow-y: auto` on `[data-sidebar="content"]` so recent conversation groups never overlap and
  always scroll cleanly on small screens.
* **Strict UI sandbox & navigation lockdown preserved:** The user can only view Arena.ai pages, Google
  Sign-In (`accounts.google.com`), and pinned CAPTCHA challenge frames (`DOCUMENT` and `SUBDOCUMENT`
  remain strictly bound to `ArenaAllowlist`). Once Google Sign-In finishes and redirects back to the root
  `https://arena.ai/` page, the sign-in modal automatically closes and returns the user to the main page.
* **Unrestricted HTTPS backend & sub-resource connectivity:** `fetch`/XHR, scripts, media, service-worker
  sub-resources (`TrafficClass.SUBRESOURCE`), and port-443 `CONNECT` tunnels (including `wss://`
  WebSockets) now allow any valid canonical HTTPS host on port 443 while still blocking cleartext HTTP,
  non-443 ports, IP literals (`127.0.0.1`, `10.0.2.2`, `[::1]`), `localhost`, `userinfo@host`, and
  trailing-dot/non-ASCII hosts.
* **In-app file downloads & scoped file uploads:** Policy-verified `https://`, `blob:`, and `data:`
  downloads are saved directly (`DownloadManager` to `Downloads` for `https://`, in-app decoding for
  `data:` and allow-listed `blob:` URLs) without launching any external browser or viewer. File uploads
  use a scoped `Intent.ACTION_OPEN_DOCUMENT` (`CATEGORY_OPENABLE`) picker that accepts only `content://`
  URIs (`setAllowContentAccess(true)`, `setAllowFileAccess(false)`, `file://` URIs rejected).

**1.1.0 / 1.2.0 background:** 1.1.0 fixed Google Sign-In and CAPTCHA iframe rendering by introducing the
`SUBDOCUMENT` traffic class and structured refusal logging; 1.2.0 added the loopback `CONNECT` egress
guard (`net/EgressProxy` + `web/EgressGuard`) and verified pull-to-refresh / keyboard page reload. See
[TEST_REPORT.md](TEST_REPORT.md) and [docs/RELEASE_NOTES.md](docs/RELEASE_NOTES.md) for the full history.

---

## 1. Build it yourself

Prerequisites: JDK 17 and the Android SDK (platform 35, build-tools 35.x). Nothing else - the Gradle
wrapper (8.11) is committed, so no local Gradle installation is needed.

```bash
git clone https://github.com/markcollege2026-droid/Arena.ai-apk.git
cd Arena.ai-apk

./gradlew :app:assembleDebug          # debug APK
./gradlew :app:assembleRelease        # release APK, signed with the committed demo key
./gradlew :app:testDebugUnitTest      # JVM unit tests (security core)
./gradlew :app:connectedDebugAndroidTest   # on-device tests, needs a device or emulator
```

Outputs:

* `app/build/outputs/apk/debug/app-debug.apk` - debuggable, for testing only.
* `app/build/outputs/apk/release/app-release.apk` - non-debug build variant.

Install over USB with `adb install -r app/build/outputs/apk/release/app-release.apk`. In CI, the debug
APK is kept in its own `arena-webview-debug-apk` artifact (90-day retention) and is not attached to
GitHub Releases.

### Signing

The release build is signed with the demo keystore committed at `keystore/arena-webview-demo.p12`
(store/key password `arenawebview`, alias `arenawebview`). **That key is public - it is fine for
sideloading and for CI verification, and it is not a production signing key.** See
[keystore/README.md](keystore/README.md) for the keytool recipe, and set `SIGNING_KEYSTORE_PATH`,
`SIGNING_STORE_PASSWORD`, `SIGNING_KEY_ALIAS`, `SIGNING_KEY_PASSWORD`, `SIGNING_STORE_TYPE` (or the
`SIGNING_KEYSTORE_BASE64` secret in CI) to sign with your own key. The CI release workflow fails closed
for stable `v*` tags without a configured private signing key. An explicit `v*-demo` tag forces the
public demo key and creates a clearly marked test/sideload prerelease instead.

### Continuous integration

`.github/workflows/android.yml` runs four jobs on every push and pull request, plus a three-size responsive matrix:

| Job | What it does |
| --- | --- |
| `unit-tests` | Verifies the Gradle wrapper jar against a pinned SHA-256, then runs the JVM suite (including a seeded 120,000-evaluation URL fuzz, the egress proxy on real loopback sockets and the connector policy pins) |
| `build-apk` | Builds and verifies both variants; publishes the debuggable APK only as a separate `arena-webview-debug-apk` artifact (90 days) and the release APK in its own artifact with its checksum/badging |
| `instrumented-tests` | Boots an API 34 emulator and runs `connectedDebugAndroidTest` (the live-site smoke test is skipped if the runner has no network path to arena.ai) |
| `responsive-tests` | Boots three API 34 emulators at 720x1280, 1280x720 and 800x1280 and measures full document + sidebar scrollability with `ResponsiveScrollTest`; failures are reported as check annotations and the probe/logcat/Gradle output is uploaded |
| `release` | On a `v*` tag: attaches only the non-debug release APK, release-only checksum, badging and release notes. `v*-demo` tags force demo signing and make a prerelease; stable tags require a private key. |

### Live-site drift monitoring and response

`.github/workflows/site-audit.yml` runs daily at **06:17 UTC** on the repository's default branch, and
also runs on pushes to `main`/`arena/**`, pull requests, or a manual dispatch. The scheduled trigger
runs only on the default branch. To repeat an audit manually, use **Actions → Live site audit → Run
workflow** and choose the branch, or run:

```bash
gh workflow run site-audit.yml --ref <branch>
```

Each run uploads a `site-audit` artifact containing probe bodies/errors and fetched script evidence
for 90 days. It also writes a compact snapshot to
[`docs/evidence/site-audit/site-audit.md`](docs/evidence/site-audit/site-audit.md) and commits the
derived report/script-hit summaries back to the run's branch (pull-request runs do not commit). The
audit is evidence, **not** an automatic allowlist change: a `200` response, a JavaScript host mention,
or a link from the site does not by itself justify allowing that host as a page.

For future drift reports:

1. Compare requested/effective URLs, status changes, and the connector/callback references with the
   previous report. Treat `403`, `429`, and `522` as signals to investigate (they can be access controls,
   rate limits, or outages), not proof that an allowlist entry is needed.
2. For a newly blocked popup, capture the device diagnostics showing its exact destination and the
   user action that opened it; verify the flow against Arena's live documentation or the actual redirect
   chain. Keep new entries exact-host and exact-path, connector-window-only where appropriate, and add
   tests that the primary WebView and nearby unapproved destinations remain blocked. Never add wildcard
   subdomains or allow a whole provider domain to silence a refusal.
3. Run Android CI, including its synthetic Notion/Google Calendar connector and forbidden-navigation
   coverage, then retest the affected flow on a device. Synthetic tests verify routing/policy, not a
   real account's provider consent screen; only after the appropriate checks should a policy change be
   included in an app release.

A routine site audit **does not publish an Android release**. It publishes its report/artifact. To ship
an app change, update the app version and release notes, get a green Android CI run, then push a `v*`
tag. Stable tags require a private signing key; a `v*-demo` tag instead forces the public demo key and
creates a test/sideload prerelease. The GitHub Release receives only the non-debug APK and its
release-specific checksum; the debuggable APK stays in its separately named Actions artifact. This
keeps daily site changes from creating noisy or unreviewed app releases.

---

## 2. What the wrapper enforces

Every URL that the WebView is about to load - top-level navigation, redirect, iframe, sub-resource,
`fetch`/XHR, pop-up or service worker request - passes through one pure-Java policy engine
(`policy/UrlPolicy.java`) that is compiled into the APK. There is no JSON, asset or remote
configuration that could be swapped out at runtime.

| # | Guarantee | Mechanism |
| --- | --- | --- |
| 1 | Only `https://` loads | Scheme check; `http://`, `file:`, `content:`, `intent:`, `market:`, `javascript:`, `socket:`, `ws(s):` and every other scheme are refused as URLs (`data:` and allow-listed `blob:` are permitted only for inert sub-resources and downloads, never as pages or frames) |
| 2 | Only exact, listed hosts for pages & frames | Top-level navigations (`DOCUMENT`) and iframes/embeds (`SUBDOCUMENT`) require an exact string match against `ArenaAllowlist` - no suffix or wildcard logic, so `arena.ai.evil.com`, `arena-ai.com`, `arena.ai.` (a trailing dot is a different browser origin) and Unicode/punycode lookalikes never match. `PolicyConfig` refuses to start if a host is listed twice, so no entry can silently shadow another |
| 3 | Ports pinned to 443 | Any other explicit port is refused across documents, sub-documents, sub-resources, and `CONNECT` tunnels |
| 4 | No credentials in URLs | `userinfo@host` is refused (the classic `https://arena.ai@evil.com` confusion) |
| 5 | No IP-literal or local hosts | IPv4/IPv6/hex/decimal literals, `localhost`, single-label hosts, trailing-dot hosts, and non-ASCII hosts are refused |
| 6 | Redirects re-validated | `shouldOverrideUrlLoading` and `shouldInterceptRequest` see every hop; the final URL is re-checked in the history and page-finished callbacks |
| 7 | Sub-requests & sub-documents are checked | `shouldInterceptRequest` classifies `Sec-Fetch-Dest: iframe/frame/embed/object/fencedframe` as `SUBDOCUMENT` (enforcing `ArenaAllowlist`) and allows `SUBRESOURCE` requests to valid canonical HTTPS hosts on port 443 for backend/API connectivity, answering any off-policy request with an in-process `403` response |
| 7a | **Every connection goes through an in-app egress guard** | At start-up the app starts a tiny `CONNECT`-only proxy on `127.0.0.1` (`net/EgressProxy`) and pins the WebView to it with `androidx.webkit.ProxyController` (`web/EgressGuard`) - one rule for every scheme, no direct fallback. The proxy opens a tunnel only to a valid canonical DNS host on port 443 and answers `403` to non-443 ports, IP literals (`127.0.0.1`, `10.0.2.2`, `[::1]`), `localhost`, userinfo, or non-ASCII/trailing-dot hosts, and `400` to cleartext HTTP proxy requests. Nothing loads before the guard is confirmed in place, and if it cannot be installed the app shows an error instead of loading without it. The proxy never terminates TLS: it forwards bytes, so the system-CA-only trust policy and certificate checks are untouched |
| 8 | An embedded document is not a navigation | An iframe/frame/embed is judged as an *embedded* document (`SUBDOCUMENT`): a CAPTCHA or identity widget frame may render from an allow-listed asset host, while the same URL is refused as the app's own page (`DOCUMENT`) and arbitrary third-party iframes are refused |
| 9 | Every refusal is named in the log | One logcat line per distinct refused destination - reason, host and path, never the query string. A page that half-works is diagnosable instead of mysterious |
| 10 | Service worker traffic is checked | `ServiceWorkerController` client applies the same policy |
| 11 | Pop-ups are captured, never shown | `window.open`/`target="_blank"` is intercepted; an allowed URL is routed into the single visible WebView, anything else is refused |
| 12 | The only second window is the in-app sign-in/OAuth window | Google sign-in and Agent Mode connector hand-offs are OAuth *pop-up* flows: the page that opened them receives the result through `window.opener`, so that one window has to stay alive across the provider and Arena hops. It is a plain child view of the same activity (never a second activity, never a system browser, never a Custom Tab), it can always be closed by the user, and the guard destroys it when the flow ends (`window.close()`), when a post-auth redirect lands back on the root `https://arena.ai/` page, when the user closes it, when back is pressed, when the activity is destroyed, or when the watchdog sees it off-policy |
| 13 | The sign-in window is fenced to the hand-off | Inside it, only Google's sign-in pages (`accounts.google.com`), the exact-pinned connector OAuth pages of the reviewed providers and the return hop to an Arena.ai page are displayable. Every other URL - a third party, a look-alike, an unreviewed provider path, or an asset-only host such as `ssl.gstatic.com` - is refused and the window is torn down |
| 14 | CAPTCHAs are shown, never solved | The reCAPTCHA/Turnstile widget hosts are path-scoped *asset* entries, so a challenge renders inside the arena.ai page and the user answers it. The wrapper never reads, pre-answers, automates or bypasses a challenge, and there is no JavaScript bridge through which it could |
| 15 | Sign-in never leaves the app | No `ACTION_VIEW`, no `androidx.browser`/Custom Tab, no chooser, no external `startActivity` - `signInNeverLeavesTheApp` fails the build if any of those appears in the sources |
| 16 | External apps & browsers are unreachable | Public `startActivity`/`startActivityForResult`/`startActivities` overrides refuse all external intents (`ACTION_VIEW`, `ACTION_SEND`, `tel:`, `mailto:`, `market://`, browser launches), incoming intents are only logged, and off-policy custom schemes never reach the platform |
| 17 | Policy-verified in-app downloads | `BlockingDownloadListener` validates download URLs via `evaluateRequest`: allowed `https://` downloads are enqueued with Android's `DownloadManager` into `Downloads`, and `data:` / allow-listed `blob:` downloads are saved in-app without opening any browser or external viewer. Unsafe schemes (`http://`, `file://`, `javascript:`) and untrusted `blob:` origins are refused (`BLOCKED_DOWNLOADS`) |
| 18 | Scoped `content://` file uploads; media capture & geolocation denied | `onShowFileChooser` opens a narrow `Intent.ACTION_OPEN_DOCUMENT` (`CATEGORY_OPENABLE`) picker via `super.startActivityForResult`, enables `setAllowContentAccess(true)` while keeping `setAllowFileAccess(false)`, and filters results through `extractSelectedContentUris` so only `content://` URIs are accepted (`file://` URIs are rejected). Camera/microphone capture and geolocation permissions remain unconditionally denied |
| 19 | TLS failures are fatal | `onReceivedSslError` always cancels, client-certificate requests and HTTP auth are cancelled |
| 20 | Android Safe Browsing is on | `setSafeBrowsingEnabled(true)`; a hit is treated as a blocked navigation |
| 21 | Back stays inside the app | Back closes the sign-in window first, then handles the app's own fullscreen video and overlay, then walks WebView history **only to entries that still pass policy**; leaving the app requires a double press |
| 22 | The app cannot be steered from outside | One exported launcher activity, no deep links, no services/receivers/providers |
| 23 | Resource files cannot break the build quietly | A JVM test parses every XML file under `res/` and applies the two rules `aapt2` enforces - no unescaped apostrophe/quote in a string resource, no duplicate resource name - and asserts that every page-capable host is pinned in `network_security_config.xml` |
| 24 | Runtime re-verification | A watchdog re-checks `WebView.getUrl()` immediately on resume and every 3 seconds while the app is in the foreground, and rewinds to the start page if it is ever off-policy (the request layer and the egress guard refuse the load first; the watchdog is the last line); a restored session is verified synchronously before it is shown; a lost renderer process destroys the dead WebView and replaces it with a fresh one on the start page (a dead sign-in window is simply closed) |
| 25 | Reloading is a navigation too | Pull down from the top of the page, press F5 / Ctrl+R on a keyboard, or use the overlay's button: the current URL is verified again before `WebView.reload()` is called (one call site, like `loadUrl`), and a page that no longer passes is replaced by the start page instead of being reloaded |

Failures are fail-closed: a URL that cannot be parsed, a null/empty URL, or a policy error results in
a refusal plus an in-app explanation, never in a load.

### What is allow-listed

`arena.ai` and `www.arena.ai` are the product. The remaining first-party hosts are the ones Arena.ai
operates for its own assets and links: `auth.`, `cdn.`, `agent.`, `code.`, `indexable.`, `help.`,
`status.` and `trust.arena.ai`. `www.`, `agent.` and `code.` redirect to the canonical pages;
`auth.`, `cdn.` and `indexable.` are **resource-only endpoints** (their document roots return 404).
`blog.arena.ai` and `news.arena.ai` were removed after the live audit (both return 522; the blog is
`arena.ai/blog`). Mail, SSO (`okta.`), e-mail security (`mta-sts.`) and non-production preview hosts
(`*.preview.arena.ai`) are deliberately **not** listed.

**Sign-in, connector and CAPTCHA hosts (enabled in this build).** Arena.ai lets you create an account
and sign in **with a Google account** ("Continue with Google"), Agent Mode can connect external apps,
and the site sits behind Cloudflare, so a CAPTCHA can appear. Each capability is allow-listed as
narrowly as its flow tolerates:

* `accounts.google.com` is the Google sign-in host (`Role.SIGN_IN`). It normally appears in the in-app
  sign-in window (the OAuth pop-up); if Arena.ai navigates the main view there instead (a
  redirect-based flow), that is allowed too. Google's OAuth pages live at many paths under that one
  host, so it is listed without a path restriction. No other Google host can ever become a page.
* Connector provider pages are `Role.CONNECTOR`: exact host **and exact path** entries for the OAuth
  authorize/login/consent URLs listed in the connectors section above. They can only be displayed in the
  in-app OAuth window, never in the main WebView (`CONNECTOR_WINDOW_ONLY`) and never in a system browser.
* Everything else Google needs is an **asset-only** entry (`Role.ASSET`: it can be fetched and embedded
  in an iframe, and the app is never navigated to it). These are path-pinned, with **two reviewed
  exceptions**: `ssl.gstatic.com` and `www.gstatic.com` are unrestricted because Google serves its whole
  identity UI from content-hashed paths
  (`www.gstatic.com/_/mss/boq-identity/_/js/k=boq-identity.AccountsSignInUi.en.<hash>/...`) that change
  with every deployment - pinning them by prefix is guaranteed to break sign-in again. The other entries
  stay scoped: `apis.google.com/js/`, `/gsi/`, `/_/`; `fonts.gstatic.com/s/`;
  `lh3.googleusercontent.com/a/` (account avatars).
* The CAPTCHA widget hosts are asset-only too: `www.google.com/recaptcha/`,
  `www.recaptcha.net/recaptcha/`, `www.gstatic.com/recaptcha/` and `challenges.cloudflare.com` on
  `/turnstile/` and `/cdn-cgi/challenge-platform/` (the frame Cloudflare's own documentation shows the
  widget rendering in).

Google Search outside `/recaptcha/`, social sites, and every other third party remain unreachable
**as pages or embedded frames (`DOCUMENT` / `SUBDOCUMENT`)** - they are not in `ArenaAllowlist`, so the
user can never browse to them or have them take over the screen. Connector providers' own API domains
(for example `api.github.com`) are reachable as sub-resources/backends but never as pages. Outbound
HTTPS sub-resource requests (`SUBRESOURCE`) and port-443 `CONNECT` tunnels are permitted to valid
canonical DNS hosts so Arena.ai's backend APIs, CDNs, WebSockets, uploads, and downloads work without
restriction.

The wrapper **never solves, pre-answers, automates or bypasses a CAPTCHA**, and it never reads, stores
or transmits a credential: it has no JavaScript bridge, and it renders whatever challenge the site
sends for the user to answer. The three switches are `ArenaAllowlist.ENABLE_GOOGLE_SIGN_IN`,
`ArenaAllowlist.ENABLE_CAPTCHA_WIDGETS` and `ArenaAllowlist.ENABLE_AGENT_CONNECTORS`; setting any of
them to `false` removes those hosts entirely and the `unit-tests` job pins the exact resulting host list
(see SECURITY.md §5).

### Reloading a page

A page can be reloaded without leaving the app: pull down from the top edge of the page (the
pull-to-refresh gesture, with a short dead zone so ordinary scrolling is not affected), press **F5**,
**Ctrl+R** or a keyboard's refresh key, or tap **Back to arena.ai** on the blocked/error overlay. Every
one of these goes through the same verification as any other navigation (guarantee 25).

### Reporting a layout problem

Layout bugs can depend on the exact device, screen size, WebView build and signed-in page state,
which CI cannot reproduce. To capture all of that from the device itself: **rest three fingers on
the screen for half a second** (a haptic tick confirms it), or press volume-up three times quickly on
devices that have a volume rocker. A report is copied to the clipboard — app, device and WebView
facts plus the live page's own geometry (viewport, document, elements below the fold, positioned and
dialog-like elements, scroll containers, what sits under the positions being pointed at). Paste it
into the issue. The probe is read-only: it changes nothing, sends nothing, and the gesture is
observed, never consumed — the page still receives every touch.

### Non-goals

* No bypassing Arena.ai authentication, CAPTCHA or access restrictions.
* No reimplementation or restyling of the Arena.ai interface - the real site is loaded.
* No JavaScript bridge, no `addJavascriptInterface`, no debug WebView.

---

## 3. Known limitations (honest list)

1. **The guard decides by host and port, not by content.** WebSockets, worker fetches and every other
   connection are forced through the in-app egress proxy, which enforces canonical DNS host validation on
   port 443 and refuses non-443 ports, cleartext HTTP, IP literals, `localhost`, and malformed hosts -
   but it forwards TLS bytes without reading them, so *what* a host sends or receives is not inspected
   (and could not be, without breaking TLS). WebRTC is disabled at the permission level.
   See SECURITY.md §4.
2. **A hostile page in the allow-list would be trusted.** The guarantee is "only these hosts", not
   "only well-behaved content".
3. **A rooted/compromised device, or a modified APK, defeats all of this.** The wrapper protects
   against a hostile page, not against a hostile device owner.
4. **The demo signing key is public.** It proves the build chain; it is not a production key.
5. **Google's sign-in form did load in this WebView - but Google, not this app, decides whether it
   keeps doing so.** On the API 34 emulator used by CI, `accounts.google.com` served its real sign-in
   page (`title=Sign in - Google Accounts`, the "Email or phone" identifier field present, no
   "this browser or app may not be secure" page) - see TEST_REPORT.md §3 and
   [docs/EVIDENCE.md](docs/EVIDENCE.md) §6 for the raw log line. Google nonetheless documents sign-in
   inside a WebView as unsupported and may refuse at a later step (for example after the identifier is
   submitted), which is a server-side decision this wrapper does not, and will not, work around: no
   `ACTION_VIEW`, no Custom Tab, and exactly **one** deliberate user-agent change - the `; wv` token
   that marks a WebView is removed (`WebViewHardening`); the Chrome/Android version string is left as
   it is, nothing is impersonated beyond that, and it is disclosed here and in SECURITY.md §4. So: the
   hand-off mechanism, the window and the allow-list are verified; a *completed* sign-in is not claimed.
   Arena.ai's own sign-in inside the same WebView is unaffected either way.
6. **A CAPTCHA has to be answered by you.** The widget loads and renders (reCAPTCHA or Cloudflare
   Turnstile, in an iframe, from the widget hosts above), but the wrapper will not interact with it, so a
   challenge that never clears - or a site that demands an unavailable third-party host - ends in the
   app's own "cannot load" message.
7. **A CAPTCHA that insists on a pop-up window would be refused.** Widget hosts are asset-only, so they
   may render inside the page but can never *become* a window or the app's page. reCAPTCHA and Turnstile
   both render in iframes, which is the layout this app supports; a challenge implementation that opened
   its challenge in a separate window would be blocked. That is the deliberate trade for never letting a
   third party take over the screen.
8. **Redirects are re-validated per hop, not pre-enumerated.** If Arena.ai ever redirects to a host
   that is not on the list, the wrapper refuses and reports instead of following it.
9. **The policy is Android-free unit-tested, but the WebView wiring is tested on an emulator.** Where
   a claim depends on device behaviour it is marked as such in TEST_REPORT.md.
10. **The egress guard is a loopback listener.** It binds `127.0.0.1` on a random port for the life of
    the process, so another app on the same device could connect to it - and obtain a TCP tunnel to a
    canonical DNS host on port 443, nothing else (no cookies, no session, no loopback/RFC1918 IP literal
    access, no non-443 ports). It also means HTTP/3 (QUIC) is not used by the WebView - everything
    is HTTP/1.1 or HTTP/2 inside an ordinary TLS tunnel - and that a device-wide HTTP proxy, if one is
    configured, is chained through rather than bypassed.

---

## 4. Repository layout

```
app/src/main/java/app/arenawebview/locked/
  MainActivity.java            single activity: WebView lifecycle, egress guard start-up, watchdog, reload, back handling
  net/EgressProxy.java         pure Java CONNECT-only loopback proxy: the policy applied to every connection
  policy/                      pure Java, no Android imports - the security core
    UrlPolicy.java             the validator (schema, host, port, path, fail-closed)
    ArenaAllowlist.java        the one and only allow-list
    AllowEntry.java            exact host + optional raw-path prefixes
    PolicyConfig.java          allow-list + entry points
    BlockReason.java           machine-readable reasons
    PolicyResult.java          immutable decision
    PolicyMetrics.java         counters + last blocked URLs (diagnostics)
    BackNavigator.java         where "back" may go
  web/                         Android side
    WebViewHardening.java      hardened settings, cookies, ServiceWorker guard
    EgressGuard.java           starts the proxy and pins the WebView to it (ProxyController), fail-closed
    ArenaWebViewClient.java    navigation/request interception
    ArenaWebChromeClient.java  pop-ups, dialogs, permissions, fullscreen
    PopupRouterClient.java     pop-up window: routed to the main view, refused, or promoted to the Google/connector OAuth window
    GuardHost.java             the callbacks the activity implements
    BaseGuardHost.java         no-op base for tests
    BlockedResponses.java      the in-process 403 response
  ui/StatusOverlay.java        native "blocked / error" card
  ui/PullToRefreshFrame.java   pull-to-refresh container around the primary WebView
  ui/AuthWindow.java           in-app sign-in window (a view, not an activity)
app/src/test/                  JVM tests: URL policy table (292 cases in this configuration) + seeded fuzz + invariants + the egress proxy on real loopback sockets
app/src/androidTest/           emulator tests (guards, escapes, live smoke)
.github/workflows/android.yml  CI: tests, responsive matrix, APK build + verification, release
.github/workflows/site-audit.yml  Actions-only live-site audit that produced docs/evidence/site-audit/
scripts/responsive-probe.sh  single-command WebView scrollability probe run by the emulator runner
docs/                          evidence, release notes
keystore/                      demo signing key + guidance
SECURITY.md                    threat model, guarantees, limitations
TEST_REPORT.md                 brief test report (what ran, what it proved)
```
