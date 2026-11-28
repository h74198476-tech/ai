# Tap Counter — Android app

A minimal, fully working Android app built from scratch in this repo (no Gradle, no external
libraries). Tap the big button to increment a counter; the value persists across app restarts.
Reset returns it to zero.

## Ready-to-install APK

`../tap-counter.apk` (signed debug build)

- Package: `com.example.tapcounter`
- Version: 1.0 (versionCode 1)
- minSdk 21 (Android 5.0) · targetSdk 34 (Android 14)
- Signed with v1 + v2 + v3 schemes → installs on Android 5 through 14+

### Install on a phone

1. Copy `tap-counter.apk` to the device.
2. Allow "Install unknown apps" for your file manager / browser.
3. Open the APK and install.

Or with adb (USB debugging enabled):

```bash
adb install -r tap-counter.apk
```

## Project layout

```
android-app/
├── build.sh                     # full build: aapt2 → javac → d8 → zipalign → apksigner
├── debug.keystore               # debug signing key (password: android)
├── tap-counter.apk              # build output
└── app/src/main/
    ├── AndroidManifest.xml
    ├── java/com/example/tapcounter/MainActivity.java
    └── res/
        ├── layout/activity_main.xml
        ├── drawable/  (gradient bg, buttons, adaptive icon foreground)
        ├── mipmap-*/  (PNG launcher icons mdpi..xxxhdpi)
        ├── mipmap-anydpi-v26/ic_launcher.xml (adaptive icon)
        └── values/  (strings, colors, theme)
```

## Rebuild

Requires a JDK 17 and Android SDK build-tools 34 + platform android-34.

```bash
export JAVA_HOME=/path/to/jdk-17
export ANDROID_HOME=/path/to/android-sdk
./build.sh
```

The script is self-contained and prints signature + badging verification at the end.

## Notes

- Debug-signed only. For Play Store distribution, sign with your own release keystore
  (`apksigner sign --ks release.keystore ...`).
- UI uses the framework `Theme.Material.NoActionBar` (API 21+), so there are no androidx
  dependencies to resolve.
