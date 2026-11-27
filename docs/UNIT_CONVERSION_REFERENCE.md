# Wizhy Calculator — Unit Conversion Reference (13 Categories)

**Status:** Implemented (Phase 5 — 2026-11-27)  
**Engine:** `app/src/main/java/com/example/domain/converter/UnitConverterEngine.kt`

---

## 1. Categories & Documented Conventions
1. **Length:** mm, cm, m, km, inch (`0.0254 m`), foot (`0.3048 m`), mile (`1609.344 m`).
2. **Weight / Mass:** mg, g, kg, tonne (`1000 kg`), ounce (`0.028349523125 kg`), pound (`0.45359237 kg`).
3. **Temperature (Affine):**
   - `°F = °C × 9/5 + 32`
   - `K = °C + 273.15`
4. **Area:** m², km², ft² (`0.09290304 m²`), acre (`4046.8564224 m²`), hectare (`10,000 m²`).
5. **Volume:** mL, L, m³ (`1000 L`), US gallon (`3.785411784 L`).
6. **Speed:** m/s, km/h (`1/3.6 m/s`), mph (`0.44704 m/s`), knots (`1852/3600 m/s`).
7. **Time:** second, minute (`60 s`), hour (`3600 s`), day (`86400 s`), week (`604800 s`).
8. **Data Storage (Decimal SI vs Binary IEC):**
   - Bit (`0.125 B`), Byte (`1 B`).
   - **Decimal SI (base 1000):** KB (`10³ B`), MB (`10⁶ B`), GB (`10⁹ B`), TB (`10¹² B`).
   - **Binary IEC (base 1024):** KiB (`1024 B`), MiB (`1024² B`), GiB (`1024³ B`), TiB (`1024⁴ B`).
9. **Energy:** Joule (`1 J`), Kilojoule (`1000 J`), **Calorie (thermochemical = `4.184 J`)**, Kilowatt-hour (`3,600,000 J`).
10. **Pressure:** Pascal (`1 Pa`), Kilopascal (`1000 Pa`), Bar (`100,000 Pa`), PSI (`6894.757293168361 Pa`), Atmosphere (`101,325 Pa`).
11. **Power:** Watt (`1 W`), Kilowatt (`1000 W`), **Horsepower (mechanical = `745.6998715822702 W`)**.
12. **Angle:** Degree (`1°`), Radian (`180/π °`), Gradian (`0.9°`).
13. **Fuel Economy (Reciprocal + US MPG):**
    - `km/L`, `L/100 km` (`100 / (km/L)`), **US MPG** (`1 MPG_US = 0.425143707430272 km/L`).
    - Values `≤ 0` return a controlled validation error for reciprocal conversions.
