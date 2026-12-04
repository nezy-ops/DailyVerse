# Daily Verse

Home screen Bible verse widget for Android (light, no internet).

## Features
- One deterministic verse per day (Africa/Johannesburg) - 70 real verses embedded
- Home screen widget: date, verse (serif, large), reference, "Tap to open"
- Main screen: today verse, Copy button, Amen mark-read with count (SharedPreferences)
- Cream (#FFF8ED) / forest (#2F4A3A), no violet, light on Redmi A3 (32-bit safe)
- Refreshes daily via DATE_CHANGED, boot, updatePeriodMillis, and inexact midnight AlarmManager (battery-friendly, no exact-alarm permission)
- No heavy libraries - only AppCompat, same known-good setup as Rooted (Gradle 8.7, AGP 8.5.2, Kotlin 1.9.24, JDK 17)

## Install (Redmi A3)
1. Download DailyVerse-v1.0.apk from Releases, tap it, allow install if asked (debug-signed).
2. Open Daily Verse once (sets up midnight refresh).
3. Long-press your home screen empty space > **Widgets** > **Daily Verse**.
4. Drag it to your home screen, resize if needed. Tap widget to open full verse.

## Build
GitHub Actions builds debug APK on push to main and publishes Release v1.0.
Package: com.nezyops.dailyverse, minSdk 26, targetSdk 34.

Made by nezy-ops.
