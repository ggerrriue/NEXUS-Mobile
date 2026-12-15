# NEXUS Mobile

Standalone Android demo UI built with Kotlin + Jetpack Compose.

## Build APK with Android Studio
1. Install Android Studio and Android SDK Platform 35.
2. Open this folder in Android Studio.
3. Allow Gradle sync to finish.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. The debug APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

## Build APK without installing Android Studio (GitHub Actions)
1. Create a GitHub account if you don't already have one.
2. Create a new empty repository.
3. Upload the contents of this folder to the repository (including the hidden `.github` folder).
4. Open the repository's **Actions** tab and run **Build NEXUS APK**.
5. When the workflow finishes, open its run, scroll to **Artifacts**, and download `NEXUS-Mobile-debug-apk`.

Minimum Android version: Android 8.0 (API 26). Target SDK: 35.

This is a standalone visual demo. It does not connect to Standoff 2, inspect game memory or screen, control aiming, inject code, or bypass anti-cheat.
