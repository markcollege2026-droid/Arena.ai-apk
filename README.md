# Arena.ai Android WebView

A hardened Android WebView for the live [arena.ai](https://arena.ai/) site. It loads the real site; it does not recreate the interface, bypass authentication, or solve CAPTCHAs.

> **Current test/sideload build — v1.4.4-demo**
> [Download the APK](https://github.com/markcollege2026-droid/Arena.ai-apk/releases/download/v1.4.4-demo/Arena-WebView-v1.4.4-demo-release.apk) · [SHA-256](https://github.com/markcollege2026-droid/Arena.ai-apk/releases/download/v1.4.4-demo/Release-APK-SHA256SUMS.txt) · [Badging](https://github.com/markcollege2026-droid/Arena.ai-apk/releases/download/v1.4.4-demo/apk-badging.txt) · [Release notes](https://github.com/markcollege2026-droid/Arena.ai-apk/releases/tag/v1.4.4-demo)
>
> **Demo-key-signed prerelease—not production-signed or Play Store-ready.** The debug APK is separate from Releases; CI keeps it in the `arena-webview-debug-apk` artifact for 90 days.

**Package:** `app.arenawebview.locked` · **Version:** `1.4.4` (`versionCode 10`) · **Android:** 7.0+ (`minSdk 24`, `targetSdk 35`) · **Permissions:** `INTERNET`, `ACCESS_NETWORK_STATE` only.

## What it does

- Pins page and frame navigation to reviewed hosts and paths; connector sign-in pages are confined to the in-app OAuth window. The Merge return is limited to `https://ah.merge.dev/oauth/callback`.
- Keeps HTTPS and port 443, routes WebView traffic through an in-app egress guard, and refuses unsafe destinations, external app launches, and TLS bypasses.
- Includes responsive-layout safeguards and read-only device diagnostics. The app does not include a JavaScript bridge or CAPTCHA solver.

See [SECURITY.md](SECURITY.md) for the full threat model and limitations, [TEST_REPORT.md](TEST_REPORT.md) for test evidence, and [docs/RELEASE_NOTES.md](docs/RELEASE_NOTES.md) for version history. The 1.4.4 Turnstile investigation is in [docs/TURNSTILE_PERF_REPORT.md](docs/TURNSTILE_PERF_REPORT.md).

## Install

Download the [v1.4.4-demo APK](https://github.com/markcollege2026-droid/Arena.ai-apk/releases/download/v1.4.4-demo/Arena-WebView-v1.4.4-demo-release.apk) and verify it with the attached SHA-256 file before installing. With Android platform tools:

```bash
sha256sum -c Release-APK-SHA256SUMS.txt
adb install -r Arena-WebView-v1.4.4-demo-release.apk
```

The demo key is public and intended for testing only. Android will not install it as an update over an APK signed with a different key; uninstalling the other build first removes its local app data. Browse [all GitHub Releases](https://github.com/markcollege2026-droid/Arena.ai-apk/releases) for available builds.

## Build and test

Prerequisites: JDK 17 and Android SDK platform 35 / build-tools 35.x. The Gradle 8.11 wrapper is committed.

```bash
./gradlew :app:assembleDebug :app:assembleRelease
./gradlew :app:testDebugUnitTest
./gradlew :app:connectedDebugAndroidTest  # requires an emulator or device
```

The CI workflow runs JVM policy/security tests, API 34 emulator instrumentation, responsive probes at 720×1280, 1280×720 and 800×1280, and APK verification. Its connector and forbidden-navigation coverage uses **synthetic URLs**: it does not sign in to real Notion, Google, or other provider accounts. See [docs/EVIDENCE.md](docs/EVIDENCE.md) for CI records.

## Signing and release artifacts

The checked-in demo keystore (`keystore/arena-webview-demo.p12`) is public. It is appropriate only for test/sideload builds. `v*-demo` tags force this key and publish a clearly labeled prerelease. Stable `v*` releases fail closed unless a private signing key is configured; see [keystore/README.md](keystore/README.md) for signing setup.

GitHub Releases contain only the non-debug APK, its release-specific checksum, badging, and notes. The debuggable APK remains a separate `arena-webview-debug-apk` Actions artifact (90-day retention). A routine site audit never publishes an Android release.

## Live-site drift: how to respond

[`.github/workflows/site-audit.yml`](.github/workflows/site-audit.yml) runs daily at **06:17 UTC** on the default branch and can also be started manually:

```bash
gh workflow run site-audit.yml --ref <branch>
```

Each run keeps probe/error and script evidence for 90 days and updates [`docs/evidence/site-audit/site-audit.md`](docs/evidence/site-audit/site-audit.md). The audit is evidence, not an automatic allowlist update.

When a report shows drift:

1. Compare requested and effective URLs, redirects, and statuses with the previous snapshot. A `200`, a script mention, or a link does not justify allowing a host; `403`, `429`, and `522` are signals to investigate, not proof of a needed change.
2. For a blocked flow, capture the device diagnostics and exact user action, then verify the destination against live documentation or the observed redirect chain.
3. If a policy change is justified, add only the exact host/path needed, keep connector pages in the OAuth window, and add tests for the allowed flow plus nearby forbidden paths, hosts, schemes, and ports. Do not add wildcards or broaden HTTPS/443 rules.
4. Run Android CI and retest the affected flow on a device. Synthetic Notion/Google Calendar tests establish routing and policy only; they do not replace a real provider sign-in. Update the evidence and release notes if an app change is shipped.

## Device diagnostics

To report a layout issue, rest three fingers on the screen for half a second, or press volume-up three times quickly on devices with a rocker. The app copies a read-only report of device/WebView and page geometry to the clipboard. Review it for personal data before sharing.

- [Security model](SECURITY.md)
- [Test report](TEST_REPORT.md)
- [CI evidence](docs/EVIDENCE.md)
- [Site-audit snapshot](docs/evidence/site-audit/site-audit.md)
- [Release notes](docs/RELEASE_NOTES.md)
