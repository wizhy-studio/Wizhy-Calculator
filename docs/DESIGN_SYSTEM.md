# Wizhy Calculator — Design System

**Status:** Implemented (Phase 1 — 2026-11-27)  
**Theme Default:** Light Theme (`ThemeMode.LIGHT`)  
**Supported Modes:** Light, Dark, System (without Android dynamic color overriding Wizhy blue)

---

## 1. Colour Tokens (`ui/theme/Color.kt`, `ui/theme/WizhyTokens.kt`)

| Token | Light Theme | Dark Theme |
|---|---|---|
| Primary | `#08127E` | `#93A6FD` |
| Secondary | `#93A6FD` | `#B4C0F6` |
| Background | `#F6F8FE` | `#111522` |
| Surface | `#FFFFFF` | `#1C2438` |
| Soft / Elevated Surface | `#EEF1FF` | `#252F49` |
| Border | `#E0E5F5` | `#303D62` |
| Main Text | `#171C35` | `#F4F6FF` |
| Secondary Text | `#68708A` | `#A8B1CA` |
| Operator Key | `#DCE4FF` | `#303D62` |
| Equals Key | `#08127E` | `#93A6FD` |
| Error | `#C62828` | `#FF7777` |
| Success | `#247A54` | `#52C792` |

## 2. Selective Glassmorphism & Solid Keys
- **Glassmorphism (`WizhyGlassCard` & Navigation Chrome):** Subtle translucent surface (`glassSurface` + `glassBorder`) used only for calculation displays, informational cards, dialogs, and navigation bars.
- **Solid Interactive Keys (`CalculatorKeyButton`):** Zero glassmorphism; high-contrast solid fills (`numberKey`, `operatorKey`, `equalsKey`, `softSurface`) with minimum `48dp` touch target (`56dp` default key height).

## 3. Bundled Inter Typography (`ui/theme/Type.kt`)
- Local static TTF fonts bundled in `app/src/main/res/font/`:
  - `inter_regular.ttf` (400)
  - `inter_medium.ttf` (500)
  - `inter_semibold.ttf` (600)
  - `inter_bold.ttf` (700)
- `displayLarge` and `displayMedium` enable `fontFeatureSettings = "tnum"` for tabular numeral alignment.

## 4. Adaptive Launcher Icon
- `ic_launcher_background.xml`: Wizhy blue gradient (`#08127E` → `#192BA8`).
- `ic_launcher_foreground.xml`: Geometric white calculator body with Wizhy blue display cutout and keypad dots/equals pill.
