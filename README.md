# Ludo Arena

A bilingual (English + বাংলা) Android-first tournament management app for external 1-vs-1 Ludo matches.

## Current status

- Phase 1: Responsive bilingual UI prototype.
- Android: Native Android WebView project scaffold added. It loads the bundled UI locally and routes external web links to the device browser.
- Firebase: Not connected yet. Authentication, Firestore, and admin approval are planned for the next development phase.
- APK: Not built or device-tested yet.

## Product decisions

- Android APK target
- English and Bengali interface
- 1 vs 1 tournaments
- Admin approval for join requests
- Firebase backend designed for the Spark (free) plan
- Free tournaments and virtual points only; no cash betting, deposits, or withdrawals

## Repository structure

- `web/` — responsive web UI prototype
- `app/` — Android application module
- `app/src/main/assets/index.html` — bundled UI loaded by the Android app
- `firebase/` — Firebase setup notes and future configuration
- `android/` — Android setup notes

## Build requirements

Open this repository as a Gradle project in Android Studio with JDK 17 installed. Allow Gradle sync to complete, then select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

The generated debug APK is normally located at `app/build/outputs/apk/debug/app-debug.apk`.

## Security

Never commit Firebase service-account keys, private credentials, signing keys, or real user data. Firebase access must be protected by least-privilege Firestore Security Rules before production use.
