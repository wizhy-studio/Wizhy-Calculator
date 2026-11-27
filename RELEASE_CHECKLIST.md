# Wizhy Calculator — Release Readiness Checklist (Phase 9)

**Application Name:** Wizhy Calculator  
**Brand:** Wizhy Studio  
**Application ID:** `in.wizhy.calculator` (confirm final ID before Play Console creation)  
**Version:** `1.0` (`versionCode = 1`)  
**Target / Compile SDK:** Android 16 (API 36)  
**Min SDK:** API 24 (Android 7.0)

---

## 1. Security, Privacy & Permissions Audit
- [x] `AndroidManifest.xml` declares **zero** permissions (no `INTERNET`, storage, location, camera, or contacts).
- [x] Zero advertising, analytics, tracking, Firebase, or networking (`Retrofit`/`OkHttp`) runtime dependencies.
- [x] Unused `google-services` and `secrets` template plugins removed from `build.gradle.kts` and `app/build.gradle.kts`.
- [x] `.gitignore` excludes `*.jks`, `*.keystore`, `.env`, `local.properties`, `backups/`, and `Archive/`.
- [x] No signing passwords, private keys, or API secrets committed to Git.

## 2. Build & Optimization Audit
- [x] `compileSdk = 36`, `targetSdk = 36` (compliant with post-31 August 2026 Google Play target API 36+ policy).
- [x] `isMinifyEnabled = true` and `isShrinkResources = true` enabled for `release` buildType with Room/stack-trace ProGuard rules.
- [x] Adaptive launcher icon (`ic_launcher_background.xml`, `ic_launcher_foreground.xml`) and `Inter` font bundled locally.
- [ ] **Execute local/CI `:app:testDebugUnitTest`** (blocked locally by missing Android SDK 36 & Gradle 9.3.1).
- [ ] **Generate & verify testing APK (`:app:assembleRelease`)** (requires Android SDK 36 + upload keystore).
- [ ] **Generate & verify signed Google Play AAB (`:app:bundleRelease`)** (requires Android SDK 36 + upload keystore).
