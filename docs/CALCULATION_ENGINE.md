# Wizhy Calculator — Mathematical Expression Engine

**Status:** Basic & Scientific Engine Implemented (Phase 3 — 2026-11-27)  
**Module:** `app/src/main/java/com/example/domain/math/`

---

## 1. Architecture
- **Deterministic Recursive-Descent Parser (`MathEngine.kt`):** Tokenizes expressions and builds a typed AST (`Expr.Literal`, `Expr.UnaryMinus`, `Expr.Percent`, `Expr.Binary`). Never uses `eval`, JavaScript engines, or reflection.
- **Precision (`BigDecimal` + `MathContext.DECIMAL128`):** 34-digit decimal arithmetic eliminates IEEE-754 binary floating-point drift (e.g., `0.1 + 0.2 = 0.3`).
- **Controlled Error Model (`EvalResult.kt`):** Returns `EvalResult.Success(value, formatted)` or `EvalResult.Error(message)` for division by zero, unbalanced/empty parentheses, invalid numbers, or overflow.
- **Formatting (`NumberFormatter.kt`):** Strips trailing zeros, normalizes `-0` to `0`, and switches to scientific notation when integer digits exceed 12 or magnitude is below `1e-8`.

## 2. Percentage Semantics (Phase 2)
- `A + B%` → `A + (A × B / 100)` (e.g., `100 + 10% = 110`)
- `A − B%` → `A − (A × B / 100)` (e.g., `100 − 10% = 90`)
- `A × B%` → `A × (B / 100)` (e.g., `100 × 10% = 10`)
- `A ÷ B%` → `A ÷ (B / 100)` (e.g., `100 ÷ 10% = 1000`)
- Standalone `B%` → `B / 100` (e.g., `50% = 0.5`)

## 3. Scientific Functions & Angle Modes (Phase 3)
- **Angle Modes (`AngleMode.kt`):** `DEG` (default) and `RAD`.
- **Trigonometry:** `sin`, `cos`, `tan`, `asin`, `acos`, `atan` with near-zero snapping (`1e-12`), domain validation (`|x| > 1` for `asin`/`acos`), and asymptote error (`tan(90°)` → `Undefined`).
- **Logarithms:** `log` (base 10) and `ln` (natural log) with `x <= 0` domain validation.
- **Powers, Roots & Other:** `x²`, right-associative `xʸ` (`^`), `sqrt` / `√`, `root(n, x)` (`ⁿ√x`), `1/x`, postfix factorial `x!` (non-negative integers up to 500), `abs` (`|x|`), constants `π` and `e`, and scientific notation (`E`).
