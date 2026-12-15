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
- No data/network layer is introduced yet.

This is intentionally a small single-module starting point. Google AI Studio's Android workflow currently supports single-activity, single-module Kotlin/Compose projects; this shape keeps the first import aligned with that constraint.

## Offline and cost policy

- The app shell has no network permission and no runtime network dependency.
- No backend, hosted database, paid API, analytics SDK, or cloud deployment is configured.
- Theme and selected tab are in-memory state in this first iteration; persistent settings will be a later task.
- Build tools and Maven artifacts may need to be downloaded during the initial development build. That is a development-tool requirement, not a paid runtime service.
- Gradle parallel execution is disabled and worker count is capped to keep local build resource use modest.

## Build readiness

- Android Gradle Plugin 8.6.1, Gradle 8.7, Kotlin Gradle Plugin 2.1.0, and JDK 17 are selected to align Android API 35 support with the Kotlin/Gradle compatibility range.
- Gradle Wrapper scripts and JAR are not present yet.
- Gradle build/sync has not been executed in this environment.
- A compatible Android build environment must resolve dependencies and run `assembleDebug` before this project can be labelled build-verified.

## Next technical checkpoints

1. Import the branch into Google AI Studio using its GitHub import flow.
2. Confirm the project is recognized as Android/Kotlin/Jetpack Compose, not a web app.
3. Let the Android build environment resolve dependencies and run its build check.
4. Resolve any compile errors surfaced by the build.
5. Test layout on a phone-sized emulator and Redmi 13C.
6. Only then plan local data persistence and the offline/online sync boundary.
7. Keep any cloud provider optional and subject to a separate FREE-FIRST review.

## Safety boundaries

- Work on `feat/lia-android-foundation`.
- Do not push changes to `main` or merge without explicit CEO approval.
- Do not add credentials, API keys, or secrets to source control.
