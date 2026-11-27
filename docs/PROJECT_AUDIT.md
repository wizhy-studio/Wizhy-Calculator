# Wizhy Calculator — Phase 0 Project Audit & Dependency Review

**Audit Date:** 2026-11-27  
**Auditor:** AI Engineering Agent  
**Project State Prior to Phase 0:** Fresh / New Android Compose Template (zero existing Wizhy features)

---

## 1. Executive Summary

Inspection of the Google AI Studio Android workspace confirms that the repository started from a clean Android Jetpack Compose starter template (`My Application`, `com.example`). No pre-existing Wizhy Calculator screens, calculation engines, unit converters, Room tables, DataStore preferences, or project documentation were present.

During Phase 0, baseline project identity was initialized (`Wizhy Calculator`, `in.wizhy.calculator`), unused online/Firebase/networking dependencies were commented out to enforce V1 offline-first compliance, backups were created prior to editing, baseline compilation and unit tests were executed, and foundational project documentation was established.

---

## 2. Detailed Inspection Findings

### 2.1 Gradle & Build Configuration
- **Build System:** Gradle Kotlin DSL (`build.gradle.kts`, `app/build.gradle.kts`, `settings.gradle.kts`) with Version Catalog (`gradle/libs.versions.toml`).
- **Toolchain Versions:**
  - Android Gradle Plugin (AGP): `9.1.1`
  - Kotlin: `2.4.21` (Compose plugin `org.jetbrains.kotlin.plugin.compose`)
  - KSP: `2.3.5`
  - Jetpack Compose BOM: `2024.09.00`
  - Java Compatibility: `JavaVersion.VERSION_11`
- **Build Features:** `compose = true`, `buildConfig = true`, `testOptions.unitTests.isIncludeAndroidResources = true`.
- **Signing Configurations:** Pre-configured `debugConfig` (`debug.keystore`) and `release` (reads `KEYSTORE_PATH`, `STORE_PASSWORD`, `KEY_PASSWORD` from environment variables). Preserved untouched.
- **Root Project Name:** Updated from `"My Application"` to `"Wizhy Calculator"` in `settings.gradle.kts`.

### 2.2 Android Configuration & Target API Compliance
- **`compileSdk`:** Android 16 (API 36, minor API level 1)
- **`targetSdk`:** `36` — **Compliant** with post-31 August 2026 Google Play target API 36+ requirement.
- **`minSdk`:** `24` (Android 7.0 Nougat)
- **`versionCode`:** `1` | **`versionName`:** `"1.0"`
- **Permissions (`AndroidManifest.xml`):** **None declared** (zero `INTERNET`, storage, location, or sensitive permissions). Compliant with Offline-First V1.
- **App Launcher Theme:** `Theme.MyApplication` (`android:Theme.DeviceDefault.NoActionBar`), scheduled for Wizhy branding update in Phase 1.

### 2.3 Application Identity
- **`namespace`:** `com.example` (kept unchanged per build environment guidelines to preserve generated `R` class and directory structure).
- **`applicationId`:** Updated from `"com.example"` to provisional `"in.wizhy.calculator"` per Product Spec Section 1.1.
- **`app_name` (`strings.xml`) & `metadata.json`:** Synchronized to `"Wizhy Calculator"` (16 characters, compliant with Google Play's 30-character title limit).

### 2.4 Dependency Review (`app/build.gradle.kts` & `gradle/libs.versions.toml`)

| Dependency | Template State | Phase 0 Action | Rationale / Target Phase |
|---|---|---|---|
| Compose BOM, UI, Material 3, Icons Core & Extended | Enabled | Kept enabled | Core UI framework (Phase 1+) |
| Activity Compose, Core KTX, Lifecycle Runtime/VM | Enabled | Kept enabled | Core MVVM & Edge-to-Edge (Phase 1+) |
| Kotlin Coroutines Core & Android | Enabled | Kept enabled | Async Room/DataStore/VM flows |
| Room Runtime, Room KTX, KSP Room Compiler (`2.7.0`) | Enabled | Kept enabled | Persistent history database (Phase 6) |
| Navigation Compose (`2.8.9`) | Commented out | Scheduled for Phase 1 | 5-tab navigation shell |
| DataStore Preferences (`1.1.7`) | Commented out | Scheduled for Phase 6 | Offline settings & memory persistence |
| Firebase BOM, Firebase AI, App Check (`recaptcha`, `debug`) | Enabled | **Commented out** | Violates V1 offline-first / no-AI rule |
| Retrofit, OkHttp, Logging Interceptor, Moshi + KSP | Enabled | **Commented out** | Unused networking stack; reduces APK size & enforces offline-first |
| JUnit 4, Coroutines Test, Robolectric (`4.16.1`), Compose UI Test | Enabled | Kept enabled | Automated testing (Phases 1–8) |

*Note:* The `google-services` Gradle plugin remains declared in `build.gradle.kts` / `app/build.gradle.kts` with `googleServices.missing.passthrough=true` (no `google-services.json` present, zero Firebase SDKs packaged). Final plugin audit will occur in Phase 9.

### 2.5 Existing Source Code, Navigation & UI
- `MainActivity.kt`: Template `enableEdgeToEdge()` Compose host displaying `Greeting("Android")`.
- `ui/theme/{Color.kt, Theme.kt, Type.kt}`: Default Material Purple/Pink starter theme with system default font. No Inter font bundled yet.
- Navigation: None implemented yet (scheduled Phase 1).
- Engines & Persistence: None implemented yet (scheduled Phases 2–6).
- Existing Tests:
  - `ExampleUnitTest.kt`: Pure JVM JUnit test (`2 + 2 == 4`).
  - `ExampleRobolectricTest.kt`: Robolectric SDK 36 test reading `R.string.app_name` (updated to expect `"Wizhy Calculator"`).

### 2.6 Documentation Status
- Pre-Phase 0: Zero markdown documentation files existed.
- Post-Phase 0: Created `README.md`, `CHANGELOG.md`, `KNOWN_ISSUES.md`, `docs/PROJECT_AUDIT.md`, `docs/ARCHITECTURE.md`, `docs/PROJECT_RULES.md`, `docs/PRODUCT_SPEC.md`, and `docs/EXECUTION_STATE.md`.

### 2.7 GitHub Repository Connection
- Inspected workspace root (`/`): **No `.git` directory exists** in this cloud container.
- No authenticated remote for `wizhy-calculator-android` is available to the agent.
- **Status:** `BLOCKED` (see `KNOWN_ISSUES.md` and `docs/EXECUTION_STATE.md`).

### 2.8 Build & Test Verification (Executed in Phase 0)
- **Debug Compilation (`compile_applet`):** **PASSED** (`Build succeeded - the applet is compiled`).
- **Unit Test Suite (`gradle :app:testDebugUnitTest`):**
  - `ExampleUnitTest.addition_isCorrect`: **PASSED** (1/1, 0.002s).
  - `ExampleRobolectricTest`: **FAILED** due to external Maven Central HTTP `429 Too Many Requests` when Robolectric attempted to download `org.robolectric:android-all-instrumented:16-robolectric-13921718-i7.jar` at test runtime. Pure JVM unit tests execute cleanly with zero network dependency.
