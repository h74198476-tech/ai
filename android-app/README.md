# Tap Kit — Android app

A small, fully working multi-tool Android app built from scratch in this repo (no Gradle, no
androidx, no external libraries). Three tools in one app with a bottom navigation bar:

| Tab | What it does |
|-----|--------------|
| **Counter** | −1 / +1 / +5 buttons, Reset. Value persists across restarts. Long-press the number to reset. |
| **Stopwatch** | Start / Pause, lap recording (Reset becomes **Lap** while running), centisecond precision. |
| **Notes** | Add and delete notes; notes persist across restarts. |

## Ready-to-install APK

`../tap-counter.apk` (signed debug build)

- Package: `com.example.tapcounter`
- Version: **2.0** (versionCode 2) — installs **over** v1.0 as an upgrade
- minSdk 21 (Android 5.0) · targetSdk 34 (Android 14)
- Signed with v1 + v2 + v3 schemes → installs on Android 5 through 14+
- Same debug signing key as v1.0, so `adb install -r` upgrades in place

### Install on a phone

1. Copy `tap-counter.apk` to the device.
2. Allow "Install unknown apps" for your file manager / browser.
3. Open the APK and install (or `adb install -r tap-counter.apk`).

## Project layout

```
android-app/
├── build.sh                     # aapt2 → javac → d8 → zipalign → apksigner
├── debug.keystore               # debug signing key (password: android)
├── tap-counter.apk              # build output
└── app/src/main/
    ├── AndroidManifest.xml
    ├── java/com/example/tapcounter/
    │   ├── MainActivity.java        # bottom-nav host
    │   ├── Screen.java              # screen contract
    │   ├── CounterScreen.java
    │   ├── StopwatchScreen.java
    │   └── NotesScreen.java
    └── res/
        ├── layout/  (activity_main + screen_counter / screen_stopwatch / screen_notes)
        ├── drawable/  (gradient bg, cards, buttons, adaptive icon foreground)
        ├── mipmap-*/  (PNG launcher icons mdpi..xxxhdpi)
        ├── mipmap-anydpi-v26/ic_launcher.xml (adaptive icon)
        └── values/  (strings, colors, theme)
```

## Rebuild

Requires JDK 17 and Android SDK build-tools 34 + platform android-34.

```bash
export JAVA_HOME=/path/to/jdk-17
export ANDROID_HOME=/path/to/android-sdk
./build.sh
```

The script prints signature + badging verification at the end.

## Notes

- Debug-signed only. For Play Store distribution sign with your own release keystore
  (`apksigner sign --ks release.keystore ...`).
- Pure framework UI (`Theme.Material.NoActionBar`), so there are no androidx dependencies.
- Persistence uses `SharedPreferences` (notes stored as JSON).
