# Installation Guide

## From Play Store
1. Open Google Play Store
2. Search "Frzy Control"
3. Click Install
4. Launch app

## From APK (Sideload)
1. Enable "Unknown sources" in Settings
2. Download APK file
3. Open file manager
4. Tap APK to install
5. Grant permissions

## From Source
```bash
git clone <repo>
cd frzy-prod
./gradlew assembleDebug
adb install android/app/build/outputs/apk/debug/app-debug.apk
```
