# Wizhy Calculator — Functional QA & Regression Report

**QA Date:** 2026-11-27  
**Phase:** Phase 8 — Functional QA and Regression  
**Review Method:** Independent second-agent static code & test-evidence audit (`research` subagent) + regression fixes

---

## 1. Independent QA Audit Summary

An independent second-agent reviewer audited all source, manifest, Gradle, resource, and unit test files across V1 modules:
- **Offline-First & Privacy:** Verified zero `INTERNET` or dangerous permissions in `AndroidManifest.xml`, and zero ads, analytics, Firebase, Retrofit, or OkHttp runtime dependencies in `app/build.gradle.kts`.
- **Target API & SDK:** Verified `compileSdk = 36`, `targetSdk = 36`, `minSdk = 24`.
- **Core Engines:** Verified recursive-descent `MathEngine` (`BigDecimal` `DECIMAL128`), `PercentageEngine` (4 modes), `FinancialEngine` (5 calculators + reducing-balance EMI + 0% fallback), and `UnitConverterEngine` (all 13 categories).
- **Persistence & UI:** Verified Room `WizhyDatabase`, DataStore `PreferencesRepository`, `MC`/`MR`/`M+`/`M−`/`MS` memory register, 5-tab adaptive navigation, and Light/Dark/System themes.

## 2. Defects Found & Resolved in Phase 8

| # | Severity | Defect | Resolution |
|---|---|---|---|
| 1 | Medium | Portrait `CalculatorScreen` could clip bottom keypad rows on compact phones (360×640dp) when Scientific mode is expanded | Added `.verticalScroll(rememberScrollState())` and removed fixed spacer in portrait `Column` (`CalculatorScreen.kt`) |
| 2 | Medium | `1e-12` zero-snapping in `MathEngine.cleanDouble` and `UnitConverterEngine.convert` zeroed valid tiny values (`sqrt(1E-26)`, `1 bit → TB`) | Restricted `1e-12` zero-snap to `cleanTrig` only; removed from `cleanDouble` and `UnitConverterEngine.convert` + added regression tests |
| 3 | Low | `KeyboardType.Decimal` on some soft keyboards omits `-` for negative temperatures | Added `±` sign toggle button in `ConverterScreen` input field when `category == TEMPERATURE` |
| 4 | Low | Extreme EMI tenure/rate could overflow `Double` (`Infinity/Infinity = NaN`) in `FinancialEngine` | Added `isNaN()` / `isInfinite()` guard returning controlled `FinancialResult.Error` + regression test |
| 5 | Low | Chaining after `=` used rounded `resultDisplay` instead of exact `BigDecimal` result | Added `lastExactResult` in `CalculatorUiState` / `CalculatorViewModel` for exact operator chaining |

## 3. Execution Status (Honest Reporting)
- **Static & Code Review:** **PASSED** (all inspected files free of syntax/import errors and V1 scope violations).
- **Local Gradle Build & Test Execution:** **NOT RUN / BLOCKED** — Android SDK (API 36) and Gradle `9.3.1` / `gradlew.bat` are not installed on this Windows host. All unit tests (`MathEngineTest`, `PercentageEngineTest`, `FinancialEngineTest`, `UnitConverterEngineTest`, `CalculatorViewModelTest`, `CalculatorMemoryAndPreferencesTest`, `WizhyDesignSystemTest`, `WizhyDestinationTest`) must be executed in Android Studio / CI with SDK 36 before release sign-off.
