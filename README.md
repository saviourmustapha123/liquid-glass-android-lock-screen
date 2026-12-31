# Liquid Glass Android Lock Screen

Native Android project built with Kotlin and Jetpack Compose. This repository is separate from the APA/SMC trading project.

## Current milestone: interactive preview foundation

- Live clock and date.
- User-selected wallpaper.
- User-selected foreground subject image (transparent PNG gives the cleanest layered effect).
- Liquid-glass style panels.
- Customisation Studio with visibility toggles and live clock/panel sliders.
- Camera and flashlight shortcut surfaces (device-level actions are not yet implemented).
- GitHub Actions debug APK build.

## Full product scope — retained roadmap

- Fine clock controls: size/height, width, spacing, font, weight, colour and position.
- Automatic foreground subject detection/cutout and layered depth effect, with manual transparent-image fallback.
- Notification access with show/hide, app filtering, and full-content / hidden-message / count-only privacy modes.
- Real battery and weather widgets.
- MediaSession playback controls.
- Functional flashlight and camera shortcuts.
- Persisted settings and wallpaper/layout choices.
- Android lock-screen integration evaluated against secure Keyguard and TECNO/HiOS behaviour.

## Platform boundary

This app does not bypass Android PIN, pattern, password, biometrics, or secure Keyguard. The current app is a preview activity, not a replacement system lock screen. Lock-screen integration is a later engineering milestone and will be tested on real hardware before being described as supported.

## Build

GitHub Actions builds a debug APK on pushes to the default branch and on manual workflow dispatch. Open the repository Actions tab, select Android build, open the latest successful run, and download LiquidGlass-debug-apk.

For local builds, use JDK 17 and Gradle 8.11.1, then run:

```bash
gradle assembleDebug
```

Output: app/build/outputs/apk/debug/app-debug.apk
