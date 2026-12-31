# SiteShield for Android

Open the repository root in Android Studio. The active Kotlin and Jetpack Compose app is in `app/`. It uses Room for rules and recent activity, and Android services for app and website blocking.

## Build

Use JDK 17 or 21 and Android SDK 35. Set `ANDROID_HOME` or create a local `local.properties` file with your SDK path. The included wrapper uses Gradle 8.11.1.

```sh
./gradlew :app:testDebugUnitTest :app:assemblePreview
```

The installable test build is at `app/build/outputs/apk/preview/app-preview.apk`. It uses release optimizations and the local Android debug certificate. It is intended for device testing. The separate release build has no publishing key configured.

To run on an emulator with an existing installation, verify that the signing certificates match before updating. An in-place update keeps the application ID, version 3 Room schema and preference keys from 1.1.1.

```sh
adb install -r app/build/outputs/apk/preview/app-preview.apk
```

Use `./gradlew :app:assembleDebug` for an APK with debugging enabled.

## Project history

The original workspace contained a JADX export of SiteShield 1.1.1 in `recovered-android/`. The export has missing method bodies and remains a reference outside the build. The active project was restored from a local SiteShield 1.1.1 Kotlin project. Its earlier APK matched the supplied APK's resources and all DEX files except the UI bytecode in `classes5.dex`. The dashboard and visible countdown logic have been updated in this tree.

## Uninstall protection

Start Force Mode from the dashboard or choose Hard Block on a rule. Android asks the device owner to activate SiteShield as a device administrator. A new timer requires active administrator status. Cancelling the prompt leaves existing timers unchanged. Hard Block also requires device verification.

Android requires deactivation before uninstall. The owner can revoke this permission at any time in Android Settings under Device admin apps. Existing timers continue in SiteShield, and the dashboard offers to restore protection. SiteShield requests release when the last timer expires. If Android delays background work, reopen the app to trigger the expiry check. Browser Guard does not intercept system settings.

## Performance checks

- Open the dashboard, start a focus session, leave the app and return. The countdown should show wall-clock time remaining. Changing tabs should preserve the position of each list.
- Open Blocklist, then Apps, then Choose apps. Package discovery runs only when this picker is opened. The website search hides category groups while filtering.
- With usage access and display-over-apps enabled, add a test app, open it and check the block screen. Turn the screen off and back on, then repeat. The dashboard should count one attempt per visit. The foreground monitor waits for the screen to wake and still checks for a pending lock expiry.
- The unit tests cover overlapping foreground events, retries, package switches, time changes, midnight and the daily allowance cutoff. The simulated minute measures usage-stat lookups. Device CPU and battery use require separate measurements.
