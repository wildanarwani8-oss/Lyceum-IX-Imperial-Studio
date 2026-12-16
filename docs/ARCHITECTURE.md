# LYCEUM | IX — Initial Android Architecture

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
- Project shape: one Android application module and one launcher activity.

## Application layers
- Presentation: Compose screens and navigation state in `MainActivity.kt`.
- Platform entry: Android manifest and activity.
- Preferences: Preferences DataStore for small settings such as light/dark appearance.
- Structured local data: Room database `lyceum_local.db`.
- Akademi persistence: material, learning progress, and note entities with `AcademyDao`.
- Studio persistence: project and draft entities with `StudioDao`.
- Database access is exposed through suspend DAO operations and Kotlin Flow observation.

## Offline and cost policy
- The app has no network permission or runtime network dependency.
- No backend, hosted database, paid API, analytics SDK, authentication, or cloud deployment is configured.
- All Akademi and Studio records are stored locally on the device.
- Theme selection remains persisted through Preferences DataStore.
- No destructive Room migration fallback is configured. Add and test explicit migrations before changing the database schema.
- Build tools and Maven artifacts may need to be downloaded during development; this is a development-tool requirement, not a paid runtime service.

## Build configuration
- Android Gradle Plugin 8.6.1, Gradle 8.7, Kotlin Gradle Plugin 2.1.0, and JDK 17.
- Room 2.6.1 with KSP 2.1.0-1.0.29.
- Gradle parallel execution is disabled and worker count is capped to keep development resource use modest.

## CP-07A boundary
This checkpoint creates persistence foundations only. It does not yet implement Akademi or Studio user screens, content authoring flows, sample libraries, quizzes, project editing UI, AINUN integration, cloud sync, or living-world simulation.

## Safety boundaries
- Active work branch: `feat/android-native-foundation`.
- Do not change `main`, merge, or deploy without separate explicit CEO approval.
- Do not add credentials, API keys, or secrets to source control.
