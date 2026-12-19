# PadCore

PadCore is a simple, landscape-only Android scorekeeper for padel matches.

It was designed to be used courtside with minimal interaction: tap `+` for the team that won the point, and PadCore handles the scoring, games, sets, and serving rotation automatically.

**Version:** 1.0  
**Package name:** `com.urasweb.padcore`  
**Domain:** urasweb.com  
**Platform:** Android  
**Orientation:** Landscape only

## Features

- Two-team scoreboard: Left Team vs. Right Team
- Large, easy-to-read point display: `0`, `15`, `30`, `40`, and `AD` (Advantage)
- Automatic game tracking
- Automatic set tracking
- Automatic serving rotation
- First-server selection at the start of every match
- One-tap point correction with the `-` button
- New Match / Reset button
- Custom launcher icon with a black padel racket, a yellow ball, and an orange circular background on a white background

## How It Works

### Starting a Match

When the app is opened, and every time a new match is started, PadCore asks:

> Who serves first?

The user selects either **Left Team** or **Right Team**. That selection only determines the first server. After that, the serving team changes automatically at the end of every game, according to padel rules.

### Scoring

PadCore follows standard padel scoring:

1. **Points:** `0 -> 15 -> 30 -> 40 -> Advantage`
2. **Games:** A team wins a game by winning a point at `40` against a lower score, or by winning a point while holding Advantage.
3. **Sets:** A team wins a set by reaching 6 games with a difference of at least 2 games. In version 1.0, if the score reaches 6-6, the team that reaches 7 games wins the set.
4. **Match:** Sets are tracked on screen. A standard match is usually played as the best of three sets.

If both teams reach `40`, the next point gives Advantage (`AD`) to the winning team. If the team without Advantage wins the next point, the score returns to `40-40`.

### Controls

Each team has two buttons:

- **`+` Button:** Awards one point to that team. PadCore automatically updates points, games, sets, and the serving indicator.
- **`-` Button:** Corrects a mistake by undoing the last point that was entered. This works even if the last point closed a game or a set. Both `-` buttons perform the same undo action.

### New Match

Tap **NEW MATCH** at any time to reset points, games, and sets to zero. PadCore will ask again which team serves first.

### Serving Indicator

The team that is currently serving is marked with:

`● SERVING`

The indicator moves automatically from one team to the other after every game.

## User Interface

The screen is divided into two halves:

- **Left side:** Left Team score, games, sets, serving indicator, and `+` / `-` buttons
- **Right side:** Right Team score, games, sets, serving indicator, and `+` / `-` buttons
- **Top bar:** App name and New Match button

The interface is intentionally minimal so it can be read from a distance and operated quickly between points.

## Tech Stack

- **Language:** Kotlin
- **UI:** Android XML layouts
- **IDE:** Android Studio
- **Minimum SDK:** API 24
- **Target SDK:** API 34
- **Compile SDK:** API 34
- **Version Code:** 1
- **Version Name:** 1.0

PadCore does not require AppCompat. The main activity extends Android's native `Activity` class and uses the native `android.app.AlertDialog` for the first-server selection dialog.

## Project Structure

```text
PadCore/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/
│           │   └── com/
│           │       └── urasweb/
│           │           └── padcore/
│           │               └── MainActivity.kt
│           └── res/
│               ├── layout/
│               │   └── activity_main.xml
│               ├── mipmap-*/
│               │   ├── ic_launcher.png
│               │   └── ic_launcher_round.png
│               └── values/
│                   ├── strings.xml
│                   └── themes.xml
└── README.md
```

## Building the App

1. Open the project in Android Studio.
2. Wait for Gradle sync to finish.
3. Connect an Android device or start an emulator.
4. Rotate the device or emulator to landscape orientation.
5. Click *Run*.

## Exporting an APK for Testing

To share a test build with other players:

1. In Android Studio, go to *Build > Generate App Bundles or APKs > Generate APKs*.
2. Wait for the build to finish.
3. Click *locate* in the success notification, or find the file at:
app/build/outputs/apk/debug/app-debug.apk
4. Rename the file if desired, for example:
PadCore-1.0.apk
5. Share the APK as a document, for example through WhatsApp.

Because this APK is not distributed through Google Play, Android may ask the user to allow installation from that source and may show a Play Protect warning. The user must confirm the installation manually.

## Android Manifest Notes

The main activity is locked to landscape orientation:
```xml
<activity
    android:name=".MainActivity"
    android:exported="true"
    android:screenOrientation="landscape"
    android:configChanges="orientation|screenSize">
    <intent-filter>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
    </intent-filter>
</activity>
```

## Current Limitations

Version 1.0 is intentionally simple and does not include:

- Editable team or player names
- Tie-break scoring at 6-6
- Golden point / deciding point rules
- Match history
- Statistics
- Sound or vibration feedback
- iOS support

## iOS Note

PadCore is a native Android application written in Kotlin. It cannot be compiled directly for iOS.

An iOS version would require a separate implementation in Swift with Xcode on a Mac, a cross-platform rewrite using a framework such as Flutter or React Native, or a web-based version that runs in the browser on both Android and iOS.

## Roadmap Ideas

- Editable team names
- Optional golden point mode
- Proper tie-break support
- Match winner announcement
- Keep screen awake during a match
- Larger buttons for outdoor use
- Sound feedback on point, game, and set
- Web version for Android and iPhone users

## License

Private project by urasweb.com. All rights reserved.
