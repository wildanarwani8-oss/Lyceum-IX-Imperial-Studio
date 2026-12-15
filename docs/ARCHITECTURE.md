# LIA — Initial Architecture

## Application shape

- Platform: native Android.
- Language: Kotlin.
- UI: Jetpack Compose + Material 3.
- Package: `id.lyceum.ix`.
- Minimum Android API: 26.
- Compile/target API: 35.
- Java target: 17.

## Layers in this first milestone

- Presentation: Compose screens and navigation state in `MainActivity.kt`.
- Platform entry: Android manifest and activity.
- No data/network layer is introduced yet.

This is intentionally a small single-module starting point. Extracting feature modules before the first working app would add unnecessary complexity.

## Offline and cost policy

- The app shell has no network permission and no runtime network dependency.
- No backend, hosted database, paid API, analytics SDK, or cloud deployment is configured.
- Theme and selected tab are in-memory state in this first iteration; persistent settings will be a later task.
- Build tools and Maven artifacts may need to be downloaded during the initial development build. That is a development-tool requirement, not a paid runtime service.

## Next technical checkpoints

1. Generate/confirm Gradle wrapper in a compatible Android build environment.
2. Run Gradle sync and assemble debug.
3. Resolve any dependency or compile errors.
4. Test layout on a phone-sized emulator and Redmi 13C.
5. Only then plan local data persistence and the offline/online sync boundary.
6. Keep any cloud provider optional and subject to a separate FREE-FIRST review.

## Safety boundaries

- Work on `feat/lia-android-foundation`.
- Do not push changes to `main` or merge without explicit CEO approval.
- Do not add credentials, API keys, or secrets to source control.
