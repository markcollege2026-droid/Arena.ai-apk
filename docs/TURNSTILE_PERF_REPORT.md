# Cloudflare verification performance investigation, code cleanup and full test report

**Date:** 2026-11-30 · **Branch:** `arena/c47799c2-arena-ai-apk` · **Resulting version:** 1.4.4
(`versionCode 10`)

Scope: (1) conservative code cleanup, (2) full test suite before/after, (3) investigation of
anything in this wrapper that could slow the CAPTCHA/verification flow, specifically the Cloudflare
Turnstile integration. This repository is a locked-down WebView wrapper around the live
arena.ai site - it is a *client*, not the site - so everything server-side (Arena's backend, its
`siteverify` calls, Cloudflare's risk engine) is out of reach and is reported as such, not silently
skipped.

---

## 1. Code cleanup performed

All cleanup is dead-code or duplicate-logic removal; no behaviour change except the observer
coalescing (§4.3), which is a performance fix. Nothing speculative was touched.

| Change | File | What and why |
| --- | --- | --- |
| Unused imports removed | `app/src/main/java/app/arenawebview/locked/web/BaseGuardHost.java` | `PolicyConfig` and `PolicyMetrics` were imported and never referenced. |
| Unused imports removed | `app/src/androidTest/java/app/arenawebview/locked/web/LayoutGuardTest.java`, `ResponsiveScrollTest.java` | `android.view.ViewGroup` unused after earlier refactors. |
| Dead resource removed | `app/src/main/res/values/strings.xml` | `start_url` was declared but never referenced; the start URL has always come from the policy layer (`PolicyConfig`/`ArenaAllowlist`). Verified by grepping every source and resource. |
| Duplicate logic unified | `app/src/main/java/app/arenawebview/locked/MainActivity.java` | `copyReportToClipboard` (page diagnostics) and `copyDiagnosticsToClipboard` (policy diagnostics) were two copies of the same clipboard code; both now delegate to one `copyToClipboard(report, successMessage)`. |
| Member/dependency/resource audit | whole tree | Every `R.string`/`R.id`/`R.drawable`/`R.color` is referenced; every Gradle dependency is used (`androidx.webkit` by `EgressGuard`/`ProxyController`, `swiperefreshlayout` by `PullToRefreshFrame`); every private member of `MainActivity` is live. Nothing else found worth removing. |

Deliberately **not** "cleaned up": the near-duplicate `waitForSite` helpers in
`LiveArenaSmokeTest` and `TurnstileProbeTest` (slightly different semantics - progress waiting - and
cross-test refactoring of passing tests is churn without benefit); the committed evidence under
`docs/evidence/` (referenced by `TEST_REPORT.md` as records, not clutter).

## 2. Full test-suite results, before and after

All validation is Actions-only (this environment has no Android SDK); that is the repository's
documented convention.

**Before (1.4.3, commit `0f08594`, run
[46422135019](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/46422135019)):**

| Suite | Result |
| --- | --- |
| Unit tests (JVM) | 2810 test cases, 0 failed |
| Instrumented (emulator) | 63 test cases, 0 failed |
| Responsive (720x1280, 1280x720, 800x1280) | 3/3 passed |
| Build APK | green; badging clean |
| Publish release | skipped (no tag) |

**After (1.4.4, final run
[46488251727](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/46488251727),
commit `2c30f64`):**

| Suite | Result |
| --- | --- |
| Unit tests (JVM) | 2813 test cases, 0 failed (+3: `SidebarGuardScriptTest`) |
| Instrumented (emulator) | 64 test cases, 0 failed (+1: `TurnstileProbeTest`) |
| Live Turnstile probe | 216 ms script fetch, token in 5.22 s, 3 requests, 0 refusals (§3) |
| Responsive (three sizes) | 3/3 passed |
| Build APK | green; badging clean (`versionCode 10`, `versionName 1.4.4`) |

**Intermediate failures, honestly reported:**

| Run | Failure | Cause | Resolution |
| --- | --- | --- | --- |
| [46477919549](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/46477919549) | Build APK job | **Maven Central answered HTTP 429** to the shared runner while resolving `jsr305-3.0.2.pom` - infrastructure flake, not a code failure (the new build-failure annotation captured the exact stack). Occurred twice on this workflow historically. | CI now retries the build once after 60 s, only when the log shows a 429/transport error from a dependency store; real failures still fail. |
| [46479857844](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/46479857844) | `TurnstileProbeTest` | Test bug (mine): `webView.getUrl()` called off the main thread. | Fixed; read through `runOnMainSync`. |
| [46481276763](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/46481276763) | Instrumented job, "0 test cases reported, 0 failed" | Emulator/instrumentation delivered no results at all - the same transient harness flake documented earlier in this repository. | Re-dispatched the *same commit* as run [46482116940](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/46482116940): all green. No code change involved. The harness now retries such a zero-result run once automatically (`scripts/instrumented-run.sh`; the responsive probe carries the same guard), and a second zero fails the step. |

No unfixed failures remain. Flaky observations (emulator boot, Maven 429) are documented above with
their evidence; neither is caused by the app's code.

## 3. How the Cloudflow Turnstile flow was measured

New instrumented test **`TurnstileProbeTest`**
(`app/src/androidTest/java/app/arenawebview/locked/TurnstileProbeTest.java`): launches the real
`MainActivity` (so the process-wide loopback egress proxy is live), then loads a probe page carrying
a real Turnstile widget configured with **Cloudflare's official testing sitekey**
`1x00000000000000000000AA` ("always passes, visible") - per the task's constraint, automated tests
must not trigger real challenges. The widget's traffic crosses the production stack: script and XHRs
as sub-resources, the challenge iframe as a sub-document of `challenges.cloudflare.com`
(path-pinned), and every TLS connection through `EgressProxy`.

Two implementation facts discovered on the way, recorded because they are easy to trip over:

1. Probe HTML cannot be loaded into the app's *primary* WebView: `loadDataWithBaseURL` with a null
   history URL turns the entry into a `data:` URL, and the app's watchdog - correctly - refuses
   `data:` pages and recovers. The probe therefore uses its own WebView attached to the activity's
   window, with the production hardening, cookie policy and the real `ArenaWebViewClient`.
2. `ArenaWebViewClient.shouldInterceptRequest` refuses main-frame `data:` loads by design
   (fail-closed; the production app never data-loads). The probe's client subclass passes through
   only its own scaffolding document; every request the **widget** makes is evaluated by the
   unmodified production policy.

**Measured (final run
[46488251727](https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/46488251727),
annotation "Live probes on the device"):**

```text
turnstile probe: scriptLoaded=true scriptDurationMs=216 widgetRendered=false token=received
tokenAtMs=5218 error=none pageUrl=https://arena.ai/turnstile-probe pageState=probe=1
readyState=complete resources=3
challengeResources=https://challenges.cloudflare.com/turnstile/v0/api.js,
https://challenges.cloudflare.com/turnstile/v0/api.js?onload=...,
https://challenges.cloudflare.com/cdn-cgi/challenge-platform/h/g/turnstile/f/av0/rch/...
```

- Turnstile script fetch through the loopback egress proxy: **216 ms**.
- End-to-end (page load to dummy token, includes widget boot and the test-key verification round
  trip): **5.22 s**.
- **3** challenge-related requests in total - no duplicate script loads, no request storm.
- **Zero** policy refusals of widget traffic; the real production challenge-platform URL
  (`/cdn-cgi/challenge-platform/h/g/turnstile/f/av0/rch/…`) sits inside the pinned
  `/cdn-cgi/challenge-platform/` prefix.
- The page stayed on its first-party URL throughout.
- `widgetRendered=false` is expected, not a failure: the top document's resource log contains no
  frame navigation at all (only the script and the `rch` call), i.e. with the official
  always-passes *testing* sitekey Cloudflare's script completes the challenge **without ever
  inserting its cross-origin iframe**. The rendered interactive-widget path is deliberately not
  exercised - that would mean triggering real challenges, which this test must never do. The
  transport, policy and timing signals above are exactly the parts the wrapper controls.

An earlier run of the same probe (46485500142, prior probe revision) independently measured
**253 ms** script fetch and **5.75 s** to the token - two runs, same conclusion.

## 4. Findings, root-cause analysis, and what was changed

### 4.1 Confirmed: the app's network path does not slow Turnstile (no change needed)

Root-cause analysis of the transport: `EgressProxy` uses a cached thread pool with one thread per
tunnel, a 128-tunnel cap (never approached - a page load opens tens), `TCP_NODELAY` on both hops,
16 KiB pump buffers, no payload inspection or buffering, and a 20 s upstream connect timeout.
`shouldInterceptRequest` returns `null` for allowed requests, so Chromium's own cache, cookies,
range requests and HTTP/2 stay in play. Measured result: the script crossed the proxy in 253 ms.
**No bottleneck found; nothing changed.**

### 4.2 Confirmed: the policy pins match the real widget (no change needed)

`challenges.cloudflare.com` is sub-document-allowed at `/turnstile/` and `/cdn-cgi/challenge-platform/`
(prefix matching, `AllowEntry.matchesPath`); the live widget's requests in §3 all landed inside the
pins, and `PolicyCases` (JVM) has pinned those URL shapes - including the
`/cdn-cgi/challenge-platform/h/b/turnstile/if/…` iframe form - for several releases. Sub-resource
traffic is allowed to any canonical HTTPS host, so the widget's script/XHRs cannot be refused for
host reasons. **A mis-blocked challenge asset would have shown as a refusal in the probe; none
occurred. No change needed.**

### 4.3 Confirmed inefficiency, fixed: full sidebar rescan on every DOM mutation

`SIDEBAR_GUARD_SCRIPT`'s `MutationObserver` called `scanSidebar()` on **every** mutation
(`childList`, `subtree: true`) with no coalescing. `scanSidebar()` walks every sidebar's
`div/section/article` elements and reads their text - on a busy page (streamed output, or a
challenge widget inserting and updating nodes) that is dozens of full scans per second during
exactly the moments a verification renders, on the UI thread. This was the only per-mutation
JavaScript this app injects.

**Fix** (`ArenaWebViewClient.java`): the initial scan stays synchronous (so behaviour right after
injection, and the assertions of `NavigationGuardTest`/`ResponsiveScrollTest`, are unchanged);
observer callbacks now coalesce into one rescan per 200 ms. Pinned by the new
`SidebarGuardScriptTest` (synchronous first scan; 200 ms coalescing; no network/storage powers).
This is a clear best practice for observer-driven page scripts; whether it *caused* the user's
perceived verification slowness is not claimed - no before/after device measurement exists for that.

### 4.4 Confirmed: no app-side misconfiguration that would force challenge failures/retries

`WebViewHardening` leaves the cache at the default (enabled - challenge scripts are cached and
revalidated, not refetched), DOM storage on, third-party cookies on (the widget's iframe needs
them), JavaScript on, and the user agent presents the platform Chrome build with only the `; wv`
token removed (bot-protection pages refuse the `wv` token outright; this has been in place since
1.1.0). **No change needed.**

### 4.5 Observed: which CAPTCHA the live site actually serves here

The live-page probe (`GoogleSignInLiveTest.reportWhichCaptchaTheSiteReferences`) shows the arena.ai
page loaded on the CI runner references **reCAPTCHA Enterprise** and the Cloudflare Insights
beacon - no Turnstile in that page load. Turnstile/challenges appear flow-specific (login and
challenge moments). Implication, stated as a hypothesis only: slowness a user attributes to
"Turnstile" may be Cloudflare's edge challenge (server-side risk decision) or reCAPTCHA Enterprise
in some flows. The app's pins cover both families, so it is not an app-side refusal either way.

## 5. Investigated but deliberately NOT changed

| Suspect (from the task list) | Verdict | Why no change |
| --- | --- | --- |
| Delayed or duplicated loading of the Turnstile script | Not reproducible in the app's path: exactly one script fetch, 253 ms, 3 resources total. Script scheduling is arena.ai's HTML; the wrapper does not modify it. | Nothing to fix in this repo. |
| Missing `preconnect`/`dns-prefetch` hints | The hints would have to live in arena.ai's HTML. Injecting third-party preconnects into first-party pages from the wrapper would be a speculative DOM mutation for a widget that may never appear, and the measured connection cost (253 ms script fetch) is not the bottleneck. | Out of the wrapper's remit and unjustified by measurement. Revisit if future measurements show DNS/TLS dominating. |
| Unnecessary re-renders / repeated widget initialization | Widget internals are Cloudflare's; the app's only injected per-mutation work was §4.3 (fixed). | Site/cloud-side beyond that. |
| Blocking scripts, excessive requests, inefficient client code | Measured: 3 challenge requests, async script, no blocking observed in the app's path. | Nothing to fix in this repo. |
| Server-side `siteverify` timeouts/retries/caching/monitoring | **Not in this repository** - that is Arena's backend. | Cannot inspect or change. Recommendation for the site's maintainers: explicit connect/read timeouts of a few seconds, bounded retries with jitter, no token caching beyond Cloudflare's own idempotency window, and latency metrics on `/siteverify`; Cloudflare's official testing secret keys (always-passes `1x00…0AA`, always-fails `2x00…0AA`, already-spent `3x00…0AA`) are the right fixtures if they automate that path. |
| Misconfiguration causing challenge failures/retries | No app-side cause found (pins correct, cookies/storage on, honest UA, zero refusals in the probe). Cloudflare legitimately challenges unusual clients more - a server-side decision. | Nothing to fix in this repo. |

## 6. Changes implemented (complete list)

| File | Change | Rationale |
| --- | --- | --- |
| `app/src/main/java/app/arenawebview/locked/web/ArenaWebViewClient.java` | Observer coalescing (200 ms) + doc comment | §4.3 - the app's only hot-path client code; best-practice fix, behaviour-preserving. |
| `app/src/androidTest/java/app/arenawebview/locked/TurnstileProbeTest.java` | New probe | §3 - validates and measures the Turnstile path with Cloudflare's official test sitekey. |
| `app/src/test/java/app/arenawebview/locked/web/SidebarGuardScriptTest.java` | New source pins | Keeps the coalescing from being silently removed. |
| `.github/workflows/android.yml` | Build job captures Gradle output and retries once on 429/transport errors | §2 - demonstrated infrastructure flake; real failures still fail. |
| `app/src/main/java/app/arenawebview/locked/MainActivity.java` | Unified clipboard helper | §1 duplicate logic. |
| `app/src/main/java/app/arenawebview/locked/web/BaseGuardHost.java` | Unused imports | §1. |
| `app/src/main/res/values/strings.xml` | Dead `start_url` | §1. |
| `app/src/androidTest/java/app/arenawebview/locked/web/{LayoutGuardTest,ResponsiveScrollTest}.java` | Unused import | §1. |
| `app/build.gradle` | 1.4.4 / versionCode 10 | Repository convention: version bump for any app change (the observer coalescing). |
| `docs/TURNSTILE_PERF_REPORT.md` + README/TEST_REPORT/RELEASE_NOTES | This report; docs updated to 1.4.4 | The task requires the findings on record, and the repository documents every released version. |
| `scripts/instrumented-run.sh`, `scripts/responsive-probe.sh`, `.github/workflows/android.yml` | A suite that reports **no test cases at all** is retried once on the same emulator; a second zero fails the step | The demonstrated flake (§2, run 46481276763) is a missing verdict, not a failure; the retry keys on "zero cases", which a real failure never produces, so it cannot mask one. This also closes the inverse hole: a gradle exit 0 with no results previously passed the step with only a non-failing annotation. |

## 7. Remaining risks, limitations, follow-ups

- The probe validates the **app's** transport and policy path with a test key. It cannot say
  anything about Cloudflare's real risk decisions for a given user/IP (a real user may still be
  issued interactive challenges - server-side), nor about Arena's backend latency.
- Timings are two-run, single-runner measurements (216/253 ms script fetch; 5.22/5.75 s
  end-to-end). They establish "fast and unobstructed" but are not a statistical baseline. Follow-up:
  collect the probe's timings across N runs or from real devices (the in-app page-diagnostics probe
  from 1.4.1 could carry the same measurements from a user's phone).
- Emulator-boot flake ("0 test cases") and Maven 429s are each mitigated with one bounded,
  evidence-keyed retry (§6; the build job's 429 guard) but not eliminated; both are upstream of
  this repository. A run is retried only when it produced no verdict at all - a real failure
  reports its cases and is never retried.
- If slow verification is still reported on real devices after 1.4.3/1.4.4, the next data point to
  collect is a page-diagnostics dump from the moment it feels slow - it will show whether a
  challenge iframe is present, how long the page has been waiting, and whether any element is
  clipped (the 1.4.3 fix already removed one confirmed way a challenge area could be unreachable
  and *look* stuck).
