# Wizhy Calculator (Android)

**Brand:** Wizhy Studio  
**Platform:** Native Android (Kotlin, Jetpack Compose, Material 3)  
**Application ID:** `in.wizhy.calculator`  
**Version:** `1.0` (`versionCode = 1`)  
**Current Phase:** Phase 10 — Google Play Store ASO and Publishing Readiness (V1 Roadmap Complete; Pending Local Build & User Submission)

---

## Overview

Wizhy Calculator is a planned all-in-one, offline-first Android calculator application designed for everyday users, students, professionals, shoppers, and business owners.

### Planned V1 Modules
1. **Basic Calculator** — Standard arithmetic with precedence, parentheses, percentage semantics, sign toggle, live preview, and result copy (Phase 2)
2. **Scientific Calculator** — Expandable scientific keypad with trigonometry (`DEG`/`RAD`), logarithms, powers, roots, factorial, constants, and scientific notation (Phase 3)
3. **Percentage & Financial Tools** — 4 percentage utilities plus Discount, Tip, Profit/Loss, Simple Interest, and EMI calculators with INR (`₹`) default formatting (Phase 4)
4. **Unit Converter** — 13 categories (Length, Weight/Mass, Temperature, Area, Volume, Speed, Time, Data Storage, Energy, Pressure, Power, Angle, Fuel Economy) with instant swap and search (Phase 5)
5. **History, Memory & Settings** — Persistent Room calculation history, `MC`/`MR`/`M+`/`M−`/`MS` memory register, DataStore preferences, Light/Dark/System themes, precision controls, and haptics (Phase 6)

### Offline-First & Privacy Commitment
- 100% offline operation in V1
- No `INTERNET` permission requested
- No user accounts, login, cloud sync, analytics, tracking, or advertisements in V1

---

## Development Roadmap

| Phase | Scope | Status |
|---|---|---|
| Phase 0 | Project Audit and Foundation | COMPLETED |
| Phase 1 | Design System and Application Foundation | NEEDS REVIEW (Implemented & Synced; Local Build/Test Toolchain Pending) |
| Phase 2 | Basic Calculator | NEEDS REVIEW (Implemented & Synced; Local Build/Test Toolchain Pending) |
| Phase 3 | Scientific Calculator | NEEDS REVIEW (Implemented & Synced; Local Build/Test Toolchain Pending) |
| Phase 4 | Percentage and Financial Tools | NEEDS REVIEW (Implemented & Synced; Local Build/Test Toolchain Pending) |
| Phase 5 | Unit Converter (13 Categories) | NEEDS REVIEW (Implemented & Synced; Local Build/Test Toolchain Pending) |
| Phase 6 | History, Memory and Settings | NEEDS REVIEW (Implemented & Synced; Local Build/Test Toolchain Pending) |
| Phase 7 | Integration and UI Polish | NEEDS REVIEW (Implemented & Synced; Local Build/Test Toolchain Pending) |
| Phase 8 | Functional QA and Regression | NEEDS REVIEW (Independent Review & Fixes Synced; Runtime Tests Pending Toolchain) |
| Phase 9 | Security, Performance and Release Build | NEEDS REVIEW (Audit, R8, Docs Synced; AAB/APK Build Pending Toolchain & Keystore) |
| Phase 10 | Google Play Store ASO and Publishing Readiness | NEEDS REVIEW (ASO, Listing, Privacy, Icon & Feature Graphic Ready; Screenshots & User Inputs Pending) |

---

## Project Documentation

- [`docs/EXECUTION_STATE.md`](docs/EXECUTION_STATE.md) — Live phase tracker, test results, build status, and GitHub sync status
- [`docs/PROJECT_AUDIT.md`](docs/PROJECT_AUDIT.md) — Phase 0 project and dependency audit
- [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md) — MVVM architecture plan and package layout
- [`docs/PRODUCT_SPEC.md`](docs/PRODUCT_SPEC.md) — Approved V1 product requirements
- [`docs/PROJECT_RULES.md`](docs/PROJECT_RULES.md) — Execution rules, backup discipline, and security standards
- [`CHANGELOG.md`](CHANGELOG.md) — Detailed chronological changelog
- [`KNOWN_ISSUES.md`](KNOWN_ISSUES.md) — Active defects, blockers, and environment constraints

---

## Building & Testing Locally

```bash
# Assemble debug APK
gradle :app:assembleDebug

# Run JVM & Robolectric unit tests
gradle :app:testDebugUnitTest
```
