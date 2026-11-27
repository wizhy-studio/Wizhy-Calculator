# Wizhy Calculator — Percentage & Financial Formulas

**Status:** Implemented (Phase 4 — 2026-11-27)  
**Default Currency:** INR (`₹`) with Indian number grouping (`#,##,##0.00`, display-only in V1)

---

## 1. Percentage Tools (`domain/percentage/PercentageEngine.kt`)
1. **X% of Y:** `(X / 100) × Y`
2. **X is what % of Y:** `(X / Y) × 100` (validates `Y ≠ 0`)
3. **Percentage Increase:** `Y × (1 + X / 100)`
4. **Percentage Decrease:** `Y × (1 − X / 100)`

## 2. Financial Calculators (`domain/financial/FinancialEngine.kt`)
- **Discount:**
  - `Discount Amount = Original Price × (Discount % / 100)`
  - `Final Price = Original Price − Discount Amount`
- **Tip & Bill Split:**
  - `Tip Amount = Bill × (Tip % / 100)`
  - `Total Bill = Bill + Tip Amount`
  - `Per Person = Total Bill / People Count` (`People Count ≥ 1`)
- **Profit / Loss:**
  - `Diff = Selling Price − Cost Price` (`Cost Price > 0`)
  - `Percentage = (|Diff| / Cost Price) × 100`
- **Simple Interest:**
  - `T_years = Duration` (if Years) or `Duration / 12` (if Months)
  - `SI = (P × R × T_years) / 100`
  - `Total = P + SI`
- **EMI (Reducing Balance):**
  - `n = Tenure in months`, `r = Annual Rate / 12 / 100`
  - If `Annual Rate == 0`: `EMI = P / n`, `Total Interest = 0`
  - Else: `EMI = P × r × (1 + r)^n / ((1 + r)^n − 1)`, `Total Repayment = EMI × n`, `Total Interest = Total Repayment − P`
