# Wizhy Calculator — Known Issues & Blockers

**Last Updated:** 2026-11-27 (Phase 1)

---

## Active Blockers

### 1. Local Android SDK & Gradle Toolchain Missing (`BLOCKED` for local builds/tests)
- **Severity:** Blocker (for local `./gradlew` / `gradle` build and unit test verification)
- **Observation:** OpenJDK `17.0.20.1` is installed, but no Android SDK (`ANDROID_HOME` / `ANDROID_SDK_ROOT`) and no Gradle `9.3.1` binary or `gradlew.bat` wrapper exist on the current Windows host.
- **Impact:** `:app:assembleDebug` and `:app:testDebugUnitTest` cannot be executed locally until Android SDK (API 36) and Gradle are installed.

## Resolved Blockers
- **GitHub Synchronization:** Resolved — Repository is cloned and synchronized on `main` (`https://github.com/wizhy-studio/Wizhy-Calculator`).

---

## Known Limitations / Pending Implementation (Expected at Phase 0)

1. **V1 Roadmap Phases 0–10 Complete; Local Build, Screenshots & User Submission Pending:** All code, tests, security audit, and Play Store publishing materials are synced on GitHub. Remaining actions require Android SDK 36 + Gradle 9.3.1 + upload keystore (to run tests, build AAB/APK, and capture real-app screenshots) plus user Play Console submission (`docs/PLAY_STORE_RELEASE_CHECKLIST.md`).
3. **Provisional Application ID:** `applicationId` has been set to `in.wizhy.calculator` per Section 1.1; confirm before final Play Store release in Phase 9.
4. **Google Services Gradle Plugin Present:** `alias(libs.plugins.google.services)` remains declared in Gradle with `googleServices.missing.passthrough=true` as part of the host template, while all Firebase runtime dependencies have been commented out. Full plugin/release audit will be finalized in Phase 9.
5. **Robolectric Runtime Artifact Fetch (HTTP 429):** During `gradle :app:testDebugUnitTest`, `ExampleRobolectricTest` failed to download `org.robolectric:android-all-instrumented:16-robolectric-13921718-i7.jar` from Maven Central due to an external HTTP `429 Too Many Requests` response. Pure JVM JUnit tests (`ExampleUnitTest`) execute and pass offline.

