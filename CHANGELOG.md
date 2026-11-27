# Changelog

All notable changes to **Wizhy Calculator** are documented chronologically in this file.

---

## [Phase 0] — 2026-11-27 — Project Audit and Foundation

### Summary
Completed initial audit of the Google AI Studio Android workspace, confirmed a fresh Compose starter template, initialized Wizhy Calculator identity and provisional application ID, disabled unused online/Firebase/networking dependencies to enforce V1 offline-first compliance, verified baseline compilation and JVM tests, and established the full Phase 0 governance, architecture, specification, audit, and execution-tracking documentation.

### Features Added
- Established foundational documentation suite:
  - `README.md`
  - `CHANGELOG.md`
  - `KNOWN_ISSUES.md`
  - `docs/PROJECT_AUDIT.md`
  - `docs/ARCHITECTURE.md`
  - `docs/PROJECT_RULES.md`
  - `docs/PRODUCT_SPEC.md`
  - `docs/EXECUTION_STATE.md`
- Created pre-modification backup snapshot under `backups/backup_27_November_2026_07-50_b4_phase0_foundation/`.

### Features Changed
- Updated `metadata.json` with project name `"Wizhy Calculator"` and product description (preserving required platform capability).
- Updated `settings.gradle.kts` `rootProject.name` from `"My Application"` to `"Wizhy Calculator"`.
- Updated `app/src/main/res/values/strings.xml` `app_name` from `"My Application"` to `"Wizhy Calculator"`.
- Updated `app/build.gradle.kts` `applicationId` from `"com.example"` to provisional `"in.wizhy.calculator"` (keeping `namespace = "com.example"` and all `signingConfigs` untouched).
- Commented out unused online/Firebase/networking dependencies (`firebase-bom`, `firebase-ai`, `firebase-appcheck-*`, `retrofit`, `converter-moshi`, `okhttp`, `logging-interceptor`, `moshi-kotlin`, `ksp(moshi-kotlin-codegen)`) in `app/build.gradle.kts`.
- Updated `app/src/test/java/com/example/ExampleRobolectricTest.kt` expected `app_name` string to `"Wizhy Calculator"`.

### Bugs Fixed
- None (initial foundation phase).

### Files or Modules Affected
- **Created:** `README.md`, `CHANGELOG.md`, `KNOWN_ISSUES.md`, `docs/PROJECT_AUDIT.md`, `docs/ARCHITECTURE.md`, `docs/PROJECT_RULES.md`, `docs/PRODUCT_SPEC.md`, `docs/EXECUTION_STATE.md`, `backups/backup_27_November_2026_07-50_b4_phase0_foundation/*`
- **Modified:** `metadata.json`, `settings.gradle.kts`, `app/build.gradle.kts`, `app/src/main/res/values/strings.xml`, `app/src/test/java/com/example/ExampleRobolectricTest.kt`

### Tests Performed
- `compile_applet` (Android debug build): **PASSED**
- `gradle :app:testDebugUnitTest`:
  - `ExampleUnitTest.addition_isCorrect`: **PASSED** (1/1)
  - `ExampleRobolectricTest`: **FAILED** due to Maven Central HTTP `429` rate-limiting download of `org.robolectric:android-all-instrumented:16-robolectric-13921718-i7.jar` (external environment issue, not a code defect).

### Build Status
- Debug build: **SUCCESS**

### Known Limitations
- GitHub synchronization is **BLOCKED**: no `.git` repository or authenticated GitHub remote (`wizhy-calculator-android`) exists in this cloud workspace.
- Starter template UI remains in `MainActivity.kt` until Phase 1.
- Robolectric runtime SDK 36 artifact fetch encountered HTTP 429 from Maven Central in the sandbox.

### Git Commit Reference
- **Status:** `BLOCKED` — No commit SHA available (no `.git` repository in container; pending user GitHub synchronization via AI Studio menu).
