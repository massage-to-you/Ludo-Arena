# Android build notes

The Android project is at the repository root. Open the repository folder in Android Studio.

## Requirements

- Android Studio with Android Gradle Plugin 8.7.3 support
- JDK 17
- Android SDK Platform 35

## Build a debug APK

1. Open the repository root folder in Android Studio.
2. Wait for Gradle sync to finish and install any requested Android SDK components.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Android Studio creates the debug APK at `app/build/outputs/apk/debug/app-debug.apk`.

The app uses AndroidX WebKit's WebViewAssetLoader to load the bundled `app/src/main/assets/index.html` without enabling general file access.

## Current limitations

- This is a project scaffold; it has not yet been compiled or tested on a physical Android device.
- Firebase Authentication and Firestore are not connected.
- Tournament join requests currently remain local preview data and do not reach an admin account.
- A release APK requires device testing, app icon/splash assets, and a properly configured signing key. Never commit signing keys to GitHub.
