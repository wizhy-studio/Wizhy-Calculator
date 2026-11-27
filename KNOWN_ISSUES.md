# Wizhy Calculator — Known Issues & Blockers

**Last Updated:** 2026-11-27 (Phase 0)

---

## Active Blockers

### 1. GitHub Repository Synchronization Unavailable in Cloud Container (`BLOCKED`)
- **Severity:** Blocker (for automated GitHub push requirement in Section 12.30)
- **Observation:** Workspace root (`/`) contains no `.git` directory and no authenticated GitHub remote for `wizhy-calculator-android`.
- **Impact:** The agent cannot execute automated `git commit` or `git push` commands from inside the Google AI Studio Build sandbox.
- **Resolution Required:** Use Google AI Studio's built-in **GitHub Sync / Push to GitHub** menu (or export ZIP and push locally) to connect and synchronize `wizhy-calculator-android`. All local files, docs, changelog, and execution tracker updates are preserved cleanly in the workspace.

---

## Known Limitations / Pending Implementation (Expected at Phase 0)

1. **Application UI is still the starter template:** `MainActivity.kt` currently displays the baseline placeholder Compose screen (`Greeting("Android")`). The Wizhy blue design system, Inter font, custom adaptive icon, and 5-tab navigation shell are scheduled for **Phase 1**.
2. **Core Engines Not Yet Implemented:** Basic calculator (Phase 2), Scientific calculator (Phase 3), Percentage & Financial calculators (Phase 4), 13-category Unit Converter (Phase 5), and Room History / Memory / DataStore Settings (Phase 6) are not yet built.
3. **Provisional Application ID:** `applicationId` has been set to `in.wizhy.calculator` per Section 1.1; confirm before final Play Store release in Phase 9.
4. **Google Services Gradle Plugin Present:** `alias(libs.plugins.google.services)` remains declared in Gradle with `googleServices.missing.passthrough=true` as part of the host template, while all Firebase runtime dependencies have been commented out. Full plugin/release audit will be finalized in Phase 9.
5. **Robolectric Runtime Artifact Fetch (HTTP 429):** During `gradle :app:testDebugUnitTest`, `ExampleRobolectricTest` failed to download `org.robolectric:android-all-instrumented:16-robolectric-13921718-i7.jar` from Maven Central due to an external HTTP `429 Too Many Requests` response. Pure JVM JUnit tests (`ExampleUnitTest`) execute and pass offline.

