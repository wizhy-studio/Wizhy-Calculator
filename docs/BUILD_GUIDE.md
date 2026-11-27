# Wizhy Calculator — Build & Release Signing Guide

**Toolchain Requirements:**
- JDK 17+
- Android SDK Platform 36 (`compileSdk = 36`, `targetSdk = 36`), Build Tools 36.x
- Gradle 9.3.1 (or Android Studio Ladybug+ / Narwhal+)

---

## 1. Debug APK & Unit Tests
```bash
# Run pure JVM & Robolectric unit tests
gradle :app:testDebugUnitTest

# Assemble debug APK
gradle :app:assembleDebug
```

## 2. Release APK & Signed Android App Bundle (AAB)
`app/build.gradle.kts` reads signing credentials exclusively from environment variables so secrets are never committed to Git:

```powershell
# PowerShell (set for current session only — never commit)
$env:KEYSTORE_PATH="C:\secure\wizhy-upload-key.jks"
$env:STORE_PASSWORD="<your-store-password>"
$env:KEY_PASSWORD="<your-key-password>"

# Build release APK for testing
gradle :app:assembleRelease

# Build signed AAB for Google Play Store
gradle :app:bundleRelease
```

Outputs:
- Testing APK: `app/build/outputs/apk/release/app-release.apk`
- Play Store AAB: `app/build/outputs/bundle/release/app-release.aab`

## 3. Keystore Security & Play App Signing
- Enable **Google Play App Signing** in Play Console (recommended/required for new apps).
- Store your upload keystore (`wizhy-upload-key.jks`) and its passwords in an encrypted password manager and offline backup. Never commit `.jks` or `.keystore` files to GitHub.
