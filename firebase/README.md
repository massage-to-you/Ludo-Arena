# Firebase setup

Firebase integration is planned for Phase 2 onward.

Planned services:
- Firebase Authentication
- Cloud Firestore
- Firebase Hosting is optional and not required for the Android APK

Target: Firebase Spark (free) plan. Avoid enabling paid-only products or upgrading billing. Before production, configure Authentication providers and Firestore rules with least-privilege access.

Never commit service-account JSON files, private keys, API secrets, or real user data. Firebase web configuration is not a server credential, but should still be configured intentionally and protected by strict Firestore Security Rules.
