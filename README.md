# MyApp

A small, polished Android counter app built with Kotlin, Jetpack Compose, and Material 3.

## Features

- Responsive Compose counter screen with animated count updates.
- Increment, decrement (stops at zero), and reset controls.
- Counter state survives activity recreation.
- Minimum Android version: Android 7.0 (API 24).

## Requirements

- Android Studio (a current stable release with Android SDK 36 support).
- JDK 11 or newer (Android Studio's bundled JDK is recommended).
- Android SDK Platform 36 and Build Tools installed through SDK Manager.

## Open and run

1. Clone this repository and open its root directory in Android Studio.
2. Allow Gradle to sync and download the required dependencies.
3. Choose an emulator or connect an Android device running API 24 or newer.
4. Select the `app` run configuration and press **Run**.

From a terminal, build a debug APK with:

```bash
./gradlew assembleDebug
```

On Windows, run:

```bat
gradlew.bat assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Project configuration

- Android Gradle Plugin: 8.13.2
- Kotlin: 2.2.21
- Gradle: 8.13
- Compile/target SDK: 36
- Min SDK: 24
- Application ID: `com.example.myapp`

Gradle is bootstrapped by `gradlew` / `gradlew.bat` from the distribution URL in `gradle/wrapper/gradle-wrapper.properties`. The scripts cache the downloaded Gradle distribution in the standard Gradle user home.
