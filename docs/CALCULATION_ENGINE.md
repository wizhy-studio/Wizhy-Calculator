# Wizhy Calculator — Mathematical Expression Engine

**Status:** Basic Engine Implemented (Phase 2 — 2026-11-27)  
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

## 3. Planned Phase 3 Extensions
- Scientific functions (`sin`, `cos`, `tan`, `asin`, `acos`, `atan`, `log`, `ln`, `√`, `ⁿ√`, `1/x`, `x!`, `|x|`, `x^y`), constants (`π`, `e`), and `DEG`/`RAD` angle mode.
