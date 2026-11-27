# Wizhy Calculator — Approved Product Specification (V1)

**Application Name:** Wizhy Calculator  
**Developer Brand:** Wizhy Studio  
**Platform:** Native Android (Kotlin + Jetpack Compose + Material 3)  
**Application ID (Provisional):** `in.wizhy.calculator`  
**Target SDK / Compile SDK:** Android 16 (API 36) | **Min SDK:** API 24  
**Specification Status:** Approved Baseline (Implementation Planned Phases 1–10)

---

## 1. Product Vision & Principles

Wizhy Calculator is a single, reliable, offline-first Android application combining everyday math, scientific functions, percentage utilities, 13-category unit conversions, five financial calculators, and persistent calculation history.

Core principles:
- Accuracy before visual effects
- Simplicity before unnecessary complexity
- Offline-first operation (zero login, zero ads, zero tracking, zero Internet permission in V1)
- Fast interactions, high readability, and accessible 48dp+ touch targets

---

## 2. Approved Design System (Implementation Planned: Phase 1)

### Colour Tokens
| Token | Light Theme | Dark Theme |
|---|---|---|
| Primary | `#08127E` | `#93A6FD` |
| Secondary | `#93A6FD` | `#B4C0F6` |
| Background | `#F6F8FE` | `#111522` |
| Surface | `#FFFFFF` | `#1C2438` |
| Soft / Elevated Surface | `#EEF1FF` | `#252F49` |
| Border | `#E0E5F5` | `#303D62` (subtle) |
| Main Text | `#171C35` | `#F4F6FF` |
| Secondary Text | `#68708A` | `#A8B1CA` |
| Operator Key | `#DCE4FF` | `#303D62` |
| Equals Key | `#08127E` | `#93A6FD` |
| Error | `#C62828` | `#FF7777` |
| Success | `#247A54` | `#52C792` |

### Visual Style & Typography
- **Style:** Premium minimal with selective subtle glassmorphism on calculation display, dialogs, floating panels, and bottom navigation — **never** on keypad buttons, operator keys, scientific keys, or dense financial/converter inputs.
- **Typography:** Bundled local **Inter** font family (no runtime font downloads).
- **App Icon:** Blue calculator body with crisp white geometric calculator symbol; Android adaptive icon + high-resolution Play Store listing icon.

---

## 3. Navigation & Screen Map (Implementation Planned: Phase 1)

Five bottom navigation destinations (or Navigation Rail on expanded/tablet screens):
1. **Calculate** (default landing screen) — Basic & expandable Scientific calculator
2. **Convert** — 13-category unit converter
3. **Tools** — Percentage tools & 5 financial calculators
4. **History** — Persistent Room-backed calculation log across all modules
5. **Settings** — Theme, precision, angle mode, haptics, separators, currency display, privacy & about

Switching tabs must preserve active calculations.

---

## 4. Functional Modules

### 4.1 Basic Calculator (Planned: Phase 2)
- Operations: `+`, `−`, `×`, `÷`, decimal `.`, `%`, sign toggle `±`, parentheses `( )`, `AC`, backspace, `=`
- Proper operator precedence (e.g., `25 + 35 × 2 = 95`, `(25 + 35) × 2 = 120`)
- Consistent percentage semantics (`100 + 10%`, `100 - 10%`, `100 × 10%`, `100 ÷ 10%`)
- Floating-point precision handling (`0.1 + 0.2 = 0.3`), large numbers, division-by-zero & invalid parentheses errors, live expression preview, result formatting, copy result

### 4.2 Scientific Calculator (Planned: Phase 3)
- Expandable scientific keypad preserving active expression
- Trigonometry: `sin`, `cos`, `tan`, `asin`, `acos`, `atan` with `DEG` (default) / `RAD` toggle
- Logarithms: `log` (base 10), `ln`
- Powers & roots: `x²`, `xʸ`, `√x`, `ⁿ√x`, `1/x`
- Other: `x!`, `|x|`, `π`, `e`, parentheses, scientific notation
- Safe deterministic expression parser separated from UI

### 4.3 Percentage & Financial Tools (Planned: Phase 4)
- **Percentage Tools:** X% of Y; X is what % of Y; Percentage increase; Percentage decrease
- **Financial Calculators** (Default currency: INR `₹`, Indian grouping, display-only currency formatting):
  - **Discount:** Original price, discount % → discount amount, final price
  - **Tip:** Bill amount, tip %, people count → tip amount, total bill, per-person share
  - **Profit / Loss:** Cost price, selling price → profit/loss amount, percentage over cost price
  - **Simple Interest:** Principal, annual rate, duration + unit → `SI = (P × R × T) / 100`, total amount
  - **EMI:** Loan amount, annual rate, tenure + unit → `EMI = P × r × (1+r)^n / ((1+r)^n - 1)`, with zero-interest fallback `P / n`, total repayment, total interest

### 4.4 Unit Converter — 13 Categories (Planned: Phase 5)
1. **Length:** mm, cm, m, km, inch, foot, mile
2. **Weight / Mass:** mg, g, kg, tonne, ounce, pound
3. **Temperature:** Celsius, Fahrenheit, Kelvin
4. **Area:** sq m, sq km, sq ft, acre, hectare
5. **Volume:** mL, L, cubic metre, US gallon
6. **Speed:** m/s, km/h, mph, knots
7. **Time:** second, minute, hour, day, week
8. **Data Storage:** bit, byte, KB/KiB, MB/MiB, GB/GiB, TB/TiB (explicit decimal SI vs binary IEC distinction)
9. **Energy:** joule, kilojoule, calorie (thermochemical 4.184 J documented), kWh
10. **Pressure:** pascal, kilopascal, bar, PSI, atmosphere
11. **Power:** watt, kilowatt, horsepower (mechanical 745.699872 W documented)
12. **Angle:** degree, radian, gradian
13. **Fuel Economy:** km/L, L/100 km, US MPG (reciprocal formulas)

Features: instant conversion, swap, unit search, precision, copy, clear.

### 4.5 History, Memory, Settings & Polish (Planned: Phases 6–7)
- **History (Room):** Persists all 5 calculation types across restarts; supports view, reuse, copy, delete single, clear all with confirmation, empty state, and schema migrations.
- **Memory:** `MC`, `MR`, `M+`, `M−`, `MS` with visual indicator, distinct from history, persisted cleanly.
- **Settings (DataStore):**
  - Appearance: Light (default), Dark, System
  - Precision: Automatic, 2 (default), 4, 6, 8, 10 decimal places (display rounding only; full internal precision preserved)
  - Haptic feedback: On (default) / Off
  - Default angle mode: DEG (default) / RAD
  - Thousands separators: On / Off
  - Currency display symbol: INR (₹) default
  - Clear history, App version, About, Privacy information
- **Copy/Share & Adaptive Layouts:** Native Android share sheet, landscape layout preserving active calculation, responsive tablet/foldable layouts.

---

## 5. V1 Exclusions

Explicitly out of scope for V1: Live currency/crypto rates, GST, compound interest, income tax, investment portfolio, graph plotting, equation solver, cloud sync, accounts, home-screen widget, AI assistant, ads, subscriptions, paywalls, online services.
