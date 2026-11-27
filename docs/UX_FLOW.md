# Wizhy Calculator — UX & Navigation Flow

**Status:** Implemented Shell (Phase 1 — 2026-11-27)

---

## 1. Five-Destination Navigation (`ui/navigation/`)
1. **Calculate (`calculate`)** — Default landing screen (Basic & expandable Scientific calculator).
2. **Convert (`convert`)** — 13-category offline unit converter.
3. **Tools (`tools`)** — Percentage utilities and 5 financial calculators.
4. **History (`history`)** — Persistent Room calculation history.
5. **Settings (`settings`)** — Appearance (Light/Dark/System), precision, angle mode, haptics, about/privacy.

## 2. Adaptive Layout Behaviour
- **Compact widths (`< 600dp`):** Bottom `NavigationBar` with subtle glass surface and single-line labels.
- **Expanded / Tablet / Wide Landscape (`>= 600dp`):** Left `NavigationRail` preserving full vertical workspace for calculator/converter content.
- **State Preservation:** Tab switching uses `saveState = true`, `restoreState = true`, and `launchSingleTop = true` so active work is not reset when switching destinations.
