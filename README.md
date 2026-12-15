# LYCEUM | IX FABER LUDENS Renaissance

**LIA — Main Interface** is the first Android application foundation for LYCEUM | IX FABER LUDENS Renaissance.

> Kami tidak sekadar menciptakan. Kami merancang karya yang bermakna.

## Current milestone

- Android-first native application using Kotlin and Jetpack Compose.
- LIA dashboard shell with Dashboard, Akademi, Studio, and Pengaturan sections.
- Light and dark appearance switch.
- FREE-FIRST: no paid API, no mandatory cloud, and no deployment configuration.
- Offline-capable UI foundation; no network dependency is introduced in this milestone.

## Repository layout

- `app/` — Android application source.
- `docs/PRODUCT_OVERVIEW.md` — first product scope and experience.
- `docs/ARCHITECTURE.md` — technical foundation and current boundaries.

## Build prerequisites

- Android Studio with Android SDK Platform 35.
- JDK 17.
- Gradle 8.9 or compatible wrapper.
- Internet may be needed once to resolve the Android Gradle Plugin and Maven dependencies.

Open this repository as a Gradle project in Android Studio. The Gradle wrapper is intentionally not committed in this first source-only foundation; it should be generated/validated in the Android build environment before a device build is declared successful.

## Current limitations

This is a first application shell, not the complete LYCEUM world simulation. It does not yet include account login, cloud sync, AI provider integration, character simulation, or persistent user data. Those capabilities require separate design and approval.

## Development status

- [x] Dedicated feature branch created.
- [x] Initial Android app source foundation.
- [ ] Gradle build and emulator/device verification.
- [ ] CEO review before any merge to `main`.

All work for this milestone is isolated on `feat/lia-android-foundation`.
