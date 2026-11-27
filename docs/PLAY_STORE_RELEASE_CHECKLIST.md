# Wizhy Calculator — Google Play Store Release Checklist

**Last Updated:** 2026-11-27  
**Overall Status:** Development & Store Materials Prepared; Runtime Build, Real-App Screenshots & Play Console Submission Pending User Actions

---

## 1. Pre-Submission Checklist

| Item | Status | Notes |
|---|---|---|
| Store listing complete (`docs/PLAY_STORE_LISTING.md`) | **READY** | Title (16 chars), short desc (76 chars), full desc (1,626 chars) |
| Metadata checked | **READY** | Complies with Google Play metadata policy |
| ASO research reviewed (`docs/PLAY_STORE_ASO_RESEARCH.md`) | **READY** | Keyword strategy & intent documented |
| Play Store icon (`512×512` RGB PNG) | **READY** | `play-store-assets/wizhy_play_icon_512.png` |
| Feature graphic (`1024×500` RGB PNG) | **READY** | `play-store-assets/wizhy_feature_graphic_1024x500.png` |
| Phone & tablet screenshots | **NOT READY** | Capture 7 real screenshots from device/emulator after APK build |
| Privacy policy hosted (HTTPS) | **NEEDS USER INPUT** | Host draft from `docs/PRIVACY_AND_DATA_SAFETY.md` on HTTPS |
| Support email & website URL | **NEEDS USER INPUT** | Provide in `docs/PLAY_STORE_LISTING.md` & Play Console |
| Data Safety reviewed | **READY** | Zero data collected or shared |
| Ads declaration completed | **READY** | No ads in V1 |
| Content rating (IARC) completed | **NEEDS USER INPUT** | Complete questionnaire in Play Console |
| Target audience completed | **NEEDS USER INPUT** | Confirm 13+ / General audience in Play Console |
| Permissions reviewed | **READY** | Zero permissions declared in `AndroidManifest.xml` |
| Target API verified (`targetSdk = 36`) | **READY** | Compliant with post-Aug 31, 2026 Android 16 (API 36) policy |
| AAB generated & signed (`:app:bundleRelease`) | **NOT READY** | Build in Android Studio / SDK 36 with upload keystore (`docs/BUILD_GUIDE.md`) |
| Unit tests executed (`:app:testDebugUnitTest`) | **UNVERIFIED** | Run locally/CI with Android SDK 36 & Gradle 9.3.1 |
| Testing track (Internal / Closed 12 testers × 14 days if personal account created ≥ Nov 13, 2023) | **NEEDS USER INPUT** | Check account type in Play Console |
| Pre-launch report reviewed | **NOT READY** | Available after uploading AAB to Internal/Closed track |
| Release notes prepared | **READY** | See Section 2 below |
| Play Console submission completed by user | **NOT READY** | User retains final submission & publishing control |
| Production approval status | **NOT STARTED** | — |

---

## 2. Suggested V1.0 Release Notes (`en-US`)
```text
Initial release of Wizhy Calculator (V1.0):
• Basic & expandable Scientific calculator (DEG/RAD, trig, logs, powers, roots, factorial)
• Percentage tools & 5 Financial calculators (Discount, Tip, Profit/Loss, Simple Interest, EMI)
• 13-category offline Unit Converter with unit search & swap
• Persistent calculation history, memory (MC/MR/M+/M−/MS), Light/Dark/System themes
• 100% offline-first: no ads, no login, no tracking
```

---

## 3. Step-by-Step User Submission Guide
1. **Build & Test Locally:** Install Android Studio / SDK 36 + Gradle 9.3.1, run `gradle :app:testDebugUnitTest`, and build `app-release.apk` + signed `app-release.aab` per `docs/BUILD_GUIDE.md`.
2. **Capture Real Screenshots:** Install `app-release.apk` on a phone/emulator and capture the 7 required screenshots (Basic, Scientific, Converter, Percentage, Financial, History, Dark Theme).
3. **Host Privacy Policy:** Publish the privacy policy from `docs/PRIVACY_AND_DATA_SAFETY.md` to a public HTTPS URL.
4. **Create App in Play Console:** Set name `Wizhy Calculator`, default language `en-US`, App type `App`, Free, and complete App Content declarations (`docs/PLAY_CONSOLE_DECLARATIONS.md`).
5. **Upload Store Listing & Assets:** Paste copy from `docs/PLAY_STORE_LISTING.md` and upload icon, feature graphic, and real screenshots.
6. **Run Testing Track:** Upload `app-release.aab` to Internal testing, review Pre-Launch Report, and (if using a personal account created on or after Nov 13, 2023) complete the mandatory 12-tester / 14-day continuous closed test before applying for Production access.
