# Ludo Arena

A bilingual (English + বাংলা) Android-first tournament management app for external 1-vs-1 Ludo matches.

## Current status

Phase 1 UI prototype is being added. Firebase Authentication, Firestore, admin approval workflows, tournament operations, and Android packaging will be added in later phases.

## Product decisions
- Android APK target
- English and Bengali interface
- 1 vs 1 tournaments
- Admin approval for join requests
- Firebase backend, designed for the Firebase Spark (free) plan
- Free tournaments and virtual points only; no cash betting, deposits, or withdrawals

## Repository structure
- `web/` — responsive app UI prototype
- `android/` — Android WebView wrapper project (coming in a later phase)
- `firebase/` — Firebase rules and configuration templates (coming in a later phase)

## Important
Never commit Firebase service-account keys, private credentials, or user data to this repository.
