# Wizhy Calculator — Architecture Plan & Package Structure

**Status:** Planned Baseline (Established in Phase 0 — 2026-11-27)  
**Architecture Pattern:** MVVM + Repository Pattern + Pure-Kotlin Domain Engines  
**Namespace:** `com.example` (preserved per build environment requirements)  
**Application ID:** `in.wizhy.calculator`

---

## 1. Architectural Layers

Wizhy Calculator strictly separates UI rendering from computation and storage so every engine can be independently unit-tested on the JVM without Android framework dependencies:

1. **Presentation / UI (`ui/`)**: Stateless Jetpack Compose screens and reusable Material 3 + Wizhy design-token components. Zero mathematical or financial evaluation logic inside composables.
2. **State Management / ViewModels (`ui/.../*ViewModel.kt`)**: Immutable `StateFlow` UI state models, user-intent handlers, and coroutine orchestration using `collectAsStateWithLifecycle`.
3. **Domain / Calculation Engines (`domain/`)**: Pure Kotlin modules with zero Android UI dependencies:
   - `domain/math/`: Tokenizer, Shunting-Yard / Recursive-Descent expression parser & evaluator, scientific functions, DEG/RAD trigonometry, controlled `BigDecimal` / double-precision hybrid handling, and number formatter.
   - `domain/percentage/`: Four percentage computation modes with zero-denominator validation.
   - `domain/financial/`: Discount, Tip, Profit/Loss, Simple Interest, and EMI calculators + Indian/international currency formatting helpers.
   - `domain/converter/`: Reusable conversion engine covering all 13 unit categories (linear factors, affine temperature formulas, reciprocal fuel economy formulas, SI vs IEC data storage).
4. **Data & Persistence (`data/`)**:
   - `data/local/history/`: Room database (`WizhyDatabase`), `CalculationHistoryEntity`, `HistoryDao`, explicit migration registry, and `HistoryRepository`.
   - `data/preferences/`: Jetpack DataStore (`PreferencesDataStore`) for theme, display precision, angle mode, haptics, thousands separators, currency display, and persistent calculator memory register (`MC`/`MR`/`M+`/`M−`/`MS`).
5. **App Wiring (`di/` or manual `AppContainer`)**: Lightweight manual constructor injection via `WizhyAppContainer` initialized once in `Application` / `MainActivity` (avoids heavy DI boilerplate while keeping every ViewModel and Repository fully testable).

---

## 2. Planned Folder & Package Structure

Root source package remains `app/src/main/java/com/example/` (matching `namespace = "com.example"`):

```text
app/src/main/java/com/example/
├── MainActivity.kt
├── WizhyApplication.kt                 # (Phase 6) Initializes AppContainer (Room + DataStore)
├── di/
│   └── AppContainer.kt                 # Manual constructor injection container
├── domain/
│   ├── math/
│   │   ├── AngleMode.kt                # DEG / RAD
│   │   ├── EvalResult.kt               # Sealed result (Success / Error)
│   │   ├── ExpressionTokenizer.kt      # Lexical analysis
│   │   ├── MathEngine.kt               # Precedence, parentheses, %, scientific ops
│   │   └── NumberFormatter.kt          # Precision, scientific notation, grouping
│   ├── percentage/
│   │   └── PercentageEngine.kt         # 4 percentage calculators
│   ├── financial/
│   │   ├── CurrencyConfig.kt           # Display-only currency formatting (INR default)
│   │   └── FinancialEngine.kt          # Discount, Tip, Profit/Loss, SI, EMI
│   └── converter/
│       ├── UnitCategory.kt             # 13 categories + unit definitions
│       └── UnitConverterEngine.kt      # Linear, temperature, reciprocal conversions
├── data/
│   ├── local/
│   │   ├── WizhyDatabase.kt            # Room database + migrations
│   │   ├── HistoryEntity.kt            # Entity storing type, inputs, result, timestamp, meta
│   │   └── HistoryDao.kt               # Flow queries, insert, delete, clearAll
│   ├── repository/
│   │   └── HistoryRepository.kt
│   └── preferences/
│       ├── UserPreferences.kt          # Immutable preferences model
│       └── PreferencesRepository.kt    # DataStore Preferences + memory value
└── ui/
    ├── theme/
    │   ├── Color.kt                    # Approved Wizhy light & dark blue palette
    │   ├── WizhyTokens.kt              # Custom extended design tokens & glassmorphism helpers
    │   ├── Type.kt                     # Bundled Inter typography scale
    │   └── Theme.kt                    # Light / Dark / System WizhyTheme
    ├── navigation/
    │   ├── WizhyDestination.kt         # 5 bottom-nav destinations
    │   └── WizhyNavHost.kt             # State-preserving adaptive NavBar / NavRail shell
    ├── components/
    │   ├── WizhyGlassCard.kt           # Subtle glass display surface
    │   ├── CalculatorKeyButton.kt      # High-contrast solid keypad keys (>=48dp)
    │   └── EmptyStateView.kt           # Shared empty/error state components
    ├── calculator/                     # Basic & expandable Scientific calculator + Memory
    ├── converter/                      # 13-category converter UI + search + swap
    ├── tools/                          # Percentage + 5 Financial calculators
    ├── history/                        # Persistent history list, reuse, copy, delete, clear
    └── settings/                       # Appearance, precision, haptics, angle, about, privacy
```

Documentation & non-source directories:
```text
├── README.md
├── CHANGELOG.md
├── KNOWN_ISSUES.md
├── backups/                            # Timestamped pre-modification backups
├── docs/                               # Audit, spec, architecture, QA, Play Store docs
└── play-store-assets/                  # (Phase 10) Play Store graphics & screenshots
```

---

## 3. Dependency Strategy

- **Active Core Dependencies (Verified in Phase 0):**
  - Jetpack Compose BOM `2024.09.00` (Material 3, UI, Material Icons Core & Extended)
  - AndroidX Activity Compose `1.10.1`, Core KTX `1.18.0`, Lifecycle Runtime/ViewModel Compose `2.8.7`
  - Kotlin Coroutines Core & Android `1.10.2`
  - Room `2.7.0` (`room-runtime`, `room-ktx`, KSP `room-compiler`)
  - Unit & Robolectric Testing: JUnit `4.13.2`, Robolectric `4.16.1`, Coroutines Test `1.10.2`, Compose UI Test JUnit4
- **Disabled / Commented Out in Phase 0 (Offline-First Enforcement):**
  - `firebase-bom`, `firebase-ai`, `firebase-appcheck-recaptcha`, `firebase-appcheck-debug`
  - `retrofit`, `converter-moshi`, `okhttp`, `logging-interceptor`, `moshi-kotlin`, `ksp(moshi-kotlin-codegen)`
- **Planned Additions by Phase (Already Declared in `gradle/libs.versions.toml`):**
  - **Phase 1:** Uncomment `libs.androidx.navigation.compose` (`2.8.9`)
  - **Phase 6:** Uncomment `libs.androidx.datastore.preferences` (`1.1.7`)

No third-party analytics, ads, or network libraries will be added in V1.
