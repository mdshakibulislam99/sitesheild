# SiteShield for Android

Open the repository root in Android Studio. The active Kotlin and Jetpack Compose app is in `app/`. It uses Room for rules and recent activity, and Android services for app and website blocking.

## Build

Use JDK 17 or 21 and Android SDK 36. Set `ANDROID_HOME` or create a local `local.properties` file with your SDK path. The included wrapper uses Gradle 8.11.1.

```sh
./gradlew :app:testDebugUnitTest :app:assemblePreview
```

The installable test build is at `app/build/outputs/apk/preview/app-preview.apk`. It uses release optimizations and the local Android debug certificate. It is intended for device testing. The release build accepts the three siteShieldRelease signing properties in app/build.gradle.kts. Keep signing files outside the project.

To run on an emulator with an existing installation, verify that the signing certificates match before updating. An in-place update keeps the application ID and migrates the version 3 Room database to version 4, recording which rules belong to each category.

```sh
adb install -r app/build/outputs/apk/preview/app-preview.apk
```

Use `./gradlew :app:assembleDebug` for an APK with debugging enabled.

## Project history

The original workspace contained a JADX export of SiteShield 1.1.1 in `recovered-android/`. The export has missing method bodies and remains a reference outside the build. The active project was restored from a local SiteShield 1.1.1 Kotlin project. Its earlier APK matched the supplied APK's resources and all DEX files except the UI bytecode in `classes5.dex`. The dashboard and visible countdown logic have been updated in this tree.

## Uninstall protection

Start Force Mode from the dashboard or choose Hard Block on a rule. Android asks the device owner to activate SiteShield as a device administrator. A new timer requires active administrator status. Cancelling the prompt leaves existing timers unchanged. Hard Block also requires device verification.

Android requires deactivation before uninstall. The owner can revoke this permission at any time in Android Settings under Device admin apps. Existing timers continue in SiteShield, and the dashboard offers to restore protection. SiteShield requests release when the last timer expires. If Android delays background work, reopen the app to trigger the expiry check. Browser Guard does not intercept system settings.

## Rules and timing

Turn Off pauses the group's domains, apps and URL filters and clears its AI selection. Active timed locks stay in place. With Protection Rules Guard enabled, Android must verify the owner before pausing rules. If verification is unavailable, use Open settings to configure an allowed verification method and retry.

An overnight schedule starts on the selected weekday and continues into the next morning. For example, Friday 22:30–07:00 includes Saturday through 07:00. Both the timeline and blocker include the end minute.

The first usage check on a new local date resets daily counters. The periodic worker checks the same date before resetting so a late run preserves today's usage. Website limits accumulate foreground time by rule while Browser Guard can read the address bar. Sub-minute remainders are held in memory.

## Offline page detection

In **Blocklist → Categories**, choose a category and select Websites, Apps or Both. Review the selection before saving. App suggestions match known installed package IDs. Add missing apps with **Choose other installed apps**. Blocking an app covers the entire app. Turning a category off preserves independent rules. The Websites, Apps and Keywords tabs manage individual rules.

URL keywords can be selected separately inside a category. Existing keywords from older versions remain independent because their origin was not recorded. Review them under **Keywords** after upgrading.

Open **Offline AI blocking** below the categories or switch on **Detect unlisted websites with AI** in a category and save. Adult AI needs fresh confirmation after upgrading from a version that could enable it automatically. This feature starts off and works independently of the domain packs. Existing URL keywords, including keywords installed by packs, can still block a single match. A configured domain that passes local rules stays open, including when paused or within a daily allowance.

For unlisted sites the browser guard checks visible English text inside a web document exposed by Android Accessibility. It requires a matching title or heading, a separate category detail, and an enabled clickable action. A quantized MiniLM encoder and a trained SiteShield classification head score the page locally. See the [model notes](ml/README.md) for training, evaluation and limitations. Unfamiliar titles need additional independent detail and a separate title score. Missing, conflicting or changing evidence leaves the page open. The page can appear during the check.

The app retains only a fingerprint and result for the last sample in memory for reuse within 30 seconds. It records blocked domains and categories in the existing activity history. Avoid relying on this feature for pages with little text, hidden address bars or browsers that don't expose the required controls.

### Browser smoke test

Use a local HTTP test page on an unlisted numeric host, with only **Shopping** selected and no matching URL keyword. Repeat in each browser with its address bar visible.

1. Use the title and heading “Online store”, the label “In stock” and a plain paragraph “Add to cart”. Expect the page to remain open.
2. Replace the paragraph with an enabled button with the same label. Expect a block after the page settles, if the browser exposes the controls.
3. Add “Prescription pharmacy” to the visible page before loading it. Expect the page to stay open.
4. Switch to a different tab during the check. Verify the new tab stays open and the prior result does not apply to another page on the same host.

## Performance checks

- Open the dashboard, start a focus session, leave the app and return. The countdown should show wall-clock time remaining. Changing tabs should preserve the position of each list.
- Open Blocklist, then Apps, then Choose apps. Package discovery runs only when this picker is opened. The website search hides category groups while filtering.
- With usage access and display-over-apps enabled, add a test app, open it and check the block screen. Turn the screen off and back on, then repeat. The dashboard should count one attempt per visit. The foreground monitor waits for the screen to wake and still checks for a pending lock expiry.
- The unit tests cover overlapping foreground events, retries, package switches, time changes, midnight and the daily allowance cutoff. The simulated minute measures usage-stat lookups. Device CPU and battery use require separate measurements.
