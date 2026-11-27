# Wizhy Calculator — Privacy Policy & Google Play Data Safety

**Audit Date:** 2026-11-27  
**Code & Dependency Audit Result:**
- `AndroidManifest.xml`: **0 permissions** declared (no `INTERNET`, storage, location, camera, or contacts).
- `app/build.gradle.kts`: **0 analytics, advertising, tracking, Firebase, or networking SDKs** included.
- Local storage: Room (`wizhy_calculator.db`) and Jetpack DataStore (`wizhy_settings`) store all calculation history, memory, and preferences **strictly on-device**.

---

## 1. Data Collection & Sharing Inventory
- **Personal Data Collected:** None.
- **Data Shared with Third Parties:** None.
- **External Network Requests:** None (100% offline-first V1).

---

## 2. Google Play Data Safety Declaration Summary
- **Does your app collect or share any of the required user data types?** → **No**
- **Is all of the user data collected by your app encrypted in transit?** → **Not applicable** (no data leaves the device)
- **Do you provide a way for users to request that their data is deleted?** → Users can clear all local history directly in Settings/History or uninstall the app.

---

## 3. App-Specific Privacy Policy Draft (Host on HTTPS Before Submission)

> **Privacy Policy for Wizhy Calculator**  
> **Effective Date:** November 27, 2026  
> **Developer:** Wizhy Studio  
>
> Wizhy Calculator is a 100% offline-first Android application. We respect your privacy and do not collect, store on external servers, sell, or share any personal or usage data.
>
> **1. Information We Do Not Collect**  
> Wizhy Calculator does not require an account, login, or internet connection. The app does not request the `INTERNET` permission and contains no advertising SDKs, analytics SDKs, or third-party trackers.
>
> **2. Local Device Storage**  
> Your calculation history, memory register, and app preferences (theme, precision, angle mode, currency display, and haptic settings) are stored locally on your device using Android Room and Jetpack DataStore. This data never leaves your device unless you explicitly choose to share a calculation result using Android's system share sheet. You can delete individual history entries or clear all history at any time in the app.
>
> **3. Contact**  
> For privacy questions, contact Wizhy Studio at: `<YOUR_SUPPORT_EMAIL>`.

*(Action Required: Host this policy on a valid, publicly accessible **HTTPS** URL and link it in Play Console.)*
