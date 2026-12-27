# OpenMusic

A free, open-source Android music player: YouTube Music and the music on your phone, in one app.

**Download:** [OpenMusic-1.1.0.apk](https://github.com/Freeman-repo/OpenMusic/raw/main/apk/OpenMusic-1.1.0.apk) (Android 7 or newer)

SHA-256: `dd5a7b8e0dd886ba96d6f37bbcd8d3d60483ea7d10ba37d390016a6239989946`

OpenMusic is a renamed and changed version of **[InterTune](https://github.com/ItzSkyeYT/InterTune)** 0.13.7,
which is based on [OuterTune](https://github.com/OuterTune/OuterTune) and [InnerTune](https://github.com/z-huang/InnerTune).
Nearly all of the code is their work. They do not maintain or support OpenMusic, so please don't report its problems to them.

## What is different from InterTune

Changed in December 2026:

- New name, icon, colors and app ID (`app.openmusic.player`).
- InterTune's own online services are cut for good: update check, news and polls, usage count, problem reports,
  share page, donation and community links. Its keys and addresses were removed from `services.properties`.
- Swipe to change song is on by default, and works on the mini player too (it was only on the full player's cover).
  Settings > Look and feel turns it off.
- Like and Dislike are the two extra buttons on the lock screen and in the notification (1.1.0). InterTune has shuffle
  and repeat there, and keeps Dislike back as unfinished. Settings > Look and feel > Media control buttons changes them.

There is no automatic update. Fixes from InterTune have to be merged in by hand.

## Build it

You need Java 21 and the Android SDK, both of which come with [Android Studio](https://developer.android.com/studio).

```
./gradlew assembleCoreRelease        (on Windows: gradlew.bat assembleCoreRelease)
```

The APK is then in `app/build/outputs/apk/core/release/`. Without a `keystore.properties` it is signed with your computer's
debug key. Keep building on the same computer, or make a key of your own, or a new version will not install over the old one.

On GitHub, the "Build OpenMusic" action does the same and keeps the APK with the run.

## Licence

GPL-3.0, see [LICENSE](LICENSE). Every copyright notice in the code is kept. If you share an APK, share this source with it.
