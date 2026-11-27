# Wizhy Calculator — Project Rules

**Project:** Wizhy Calculator (Native Android)  
**Brand:** Wizhy Studio  
**Target Repository:** `wizhy-calculator-android`  
**Status:** Active (Established in Phase 0 — 2026-11-27)

---

## 1. Sequential Phase Execution Protocol

All V1 development and Play Store preparation follows a strict 11-phase roadmap:

`Phase 0 → Phase 1 → Phase 2 → Phase 3 → Phase 4 → Phase 5 → Phase 6 → Phase 7 → Phase 8 → Phase 9 → Phase 10`

- **One Command = One Phase:** `NEXT` and `PROCEED` advance by exactly one pending phase.
- **No Skipping / No Auto-Advance:** Never skip a phase or automatically start the next phase.
- **Feedback Between Phases:** User feedback is addressed against the affected files, backed up, tested, and documented without automatically advancing to the next phase.
- **Blocker Rule:** Never mark a phase `COMPLETED` if critical defects or mandatory gates are blocked. Document blockers clearly and preserve working code.

---

## 2. Backup & Code Preservation Rules

- **Mandatory Backup Before Code Modifications:** Create a timestamped snapshot under `backups/` using the format `backup_DD_Month_YYYY_HH-MM_b4_short_reason` before modifying source or configuration files. Never overwrite previous backups.
- **Code Preservation:** Preserve working code, avoid unnecessary rewrites or refactoring, reuse shared components, and never leave non-functional buttons or placeholder dead-ends.
- **Scope Discipline:** Never modify approved requirements, design tokens, or V1 scope without explicit user approval.

---

## 3. Architecture & Engineering Standards

- **Language & UI:** 100% Kotlin + Jetpack Compose + Material 3 with custom Wizhy design tokens.
- **Architecture:** MVVM with Repository pattern and clean separation of pure-Kotlin calculation, conversion, and financial engines from UI composables.
- **Zero Unsafe Evaluation:** Never use JavaScript engines, reflection tricks, or arbitrary code execution to evaluate mathematical expressions. Implement a deterministic, independently testable parser.
- **Persistence:** Room for durable calculation history; Jetpack DataStore (Preferences) for settings and memory state.
- **Package / Build Integrity:** Keep `namespace = "com.example"` unchanged (preserving generated `R` class and directory layout) while using `applicationId = "in.wizhy.calculator"`. Never modify `debug.keystore`, `debug.keystore.base64`, or `signingConfigs` in `app/build.gradle.kts`.

---

## 4. Offline-First, Privacy & Security Rules

- **Strictly Offline-First (V1):** Every V1 feature must operate 100% offline.
- **Zero Tracking / Zero Ads (V1):** No advertising SDKs, analytics SDKs, telemetry, login, accounts, cloud sync, or online APIs.
- **Zero Unnecessary Permissions:** Do not declare `INTERNET` or any runtime/sensitive permission unless verified and explicitly approved.
- **Secrets Protection:** Never commit keystores, passwords, API keys, private tokens, or signing credentials.

---

## 5. V1 Explicit Exclusions

Do **not** implement any of the following in V1:
- Live currency exchange or cryptocurrency conversion
- GST calculator, compound interest, income tax, or investment portfolio tools
- Graph plotting or equation solver
- Cloud synchronization or user accounts
- Home-screen widgets or AI assistants
- Advertisements, subscriptions, paywalls, or online services

---

## 6. Documentation, Changelog & GitHub Synchronization Rules

- **Persistent State:** Update `docs/EXECUTION_STATE.md` at the end of every phase using statuses `NOT STARTED`, `IN PROGRESS`, `COMPLETED`, `BLOCKED`, or `NEEDS REVIEW`.
- **Chronological Changelog:** Record every phase in `CHANGELOG.md` with date, phase, summary, additions/changes/fixes, affected files, test evidence, build status, limitations, and commit reference.
- **Factual Reporting:** Distinguish clearly between `Planned`, `Implemented`, `Tested`, `Verified`, `Incomplete`, `Known issues`, and `Deferred`.
- **GitHub Synchronization:** Never fabricate a commit SHA or claim a push succeeded when Git/GitHub access is unavailable. When push access is unavailable, mark GitHub synchronization `BLOCKED` and list all unsynchronized files.
