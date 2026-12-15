# LIA — Initial Architecture

## Application shape

- Platform: native Android.
- Language: Kotlin 2.1.0.
- UI: Jetpack Compose + Material 3.
- Package: `id.lyceum.ix`.
- Android Gradle Plugin: 8.6.1.
- Gradle: 8.7.
- Minimum Android API: 26.
- Compile/target API: 35.
- Java target: 17.
- Project shape: one application module and one launcher activity.

## Layers in this first milestone

- Presentation: Compose screens and navigation state in `MainActivity.kt`.
- Platform entry: Android manifest and activity.
- Local settings persistence: Android Preferences DataStore behind the `KeyValueStore` contract.

This is intentionally a small single-module starting point. Google AI Studio's Android workflow currently supports single-activity, single-module Kotlin/Compose projects; this shape keeps the first import aligned with that constraint.

## Offline and cost policy

- The app shell has no network permission and no runtime network dependency.
- No backend, hosted database, paid API, analytics SDK, or cloud deployment is configured.
- Theme selection is restored and saved through Preferences DataStore. Selected navigation tab remains in-memory.
- Build tools and Maven artifacts may need to be downloaded during the initial development build. That is a development-tool requirement, not a paid runtime service.
- Gradle parallel execution is disabled and worker count is capped to keep local build resource use modest.

## Build readiness

- Android Gradle Plugin 8.6.1, Gradle 8.7, Kotlin Gradle Plugin 2.1.0, and JDK 17 are selected to align Android API 35 support with the Kotlin/Gradle compatibility range.
- Gradle Wrapper scripts and JAR are committed at the repository root.
- GitHub Actions validates the wrapper, unit tests, and debug APK build; local/device verification remains separate.
- A compatible Android build environment must resolve dependencies and run `assembleDebug` before this project can be labelled build-verified.

## Next technical checkpoints

1. Confirm GitHub Actions passes using the committed Gradle Wrapper.
2. Import the feature branch into Google AI Studio only after CI verification.
3. Confirm the project is recognized as Android/Kotlin/Jetpack Compose, not a web app.
4. Resolve any compile errors surfaced by CI or the Android preview.
5. Test layout and persisted theme on a phone-sized emulator and Redmi 13C.
6. Only then plan local data persistence and the offline/online sync boundary.
7. Keep any cloud provider optional and subject to a separate FREE-FIRST review.

## Safety boundaries

- Work on `feat/lia-android-foundation`.
- Do not push changes to `main` or merge without explicit CEO approval.
- Do not add credentials, API keys, or secrets to source control.
