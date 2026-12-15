# LYCEUM | IX FABER LUDENS Renaissance

**LIA — Main Interface** is the first Android application foundation for LYCEUM | IX FABER LUDENS Renaissance.

> Kami tidak sekadar menciptakan. Kami merancang karya yang bermakna.

## Current milestone

- Android-first native application using Kotlin and Jetpack Compose.
- Single-activity, single-module project shape.
- LIA dashboard shell with Beranda, Akademi, Studio, and Setelan sections.
- Light and dark appearance switch.
- FREE-FIRST: no paid API, no mandatory cloud, and no deployment configuration.
- Local UI theme preference is persisted with Android Preferences DataStore.
- No runtime network permission or network dependency in this milestone.

## Repository layout

- `app/` — Android application source.
- `docs/PRODUCT_OVERVIEW.md` — first product scope and experience.
- `docs/ARCHITECTURE.md` — technical foundation and current boundaries.
- `docs/GAIS_IMPORT_CHECKLIST.md` — preparation for Google AI Studio import.

## Build configuration

- Android Gradle Plugin: 8.6.1.
- Gradle: 8.7.
- Kotlin: 2.1.0.
- JDK: 17.
- Android SDK: compile/target 35; minimum 26.

Gradle 8.7 Wrapper scripts and JAR are included. GitHub Actions is configured to validate the wrapper, run unit tests, and assemble a debug APK; the result for this branch is pending.

## Current limitations

This is a first application shell, not the complete LYCEUM world simulation. It does not yet include account login, cloud sync, AI provider integration, character simulation, or persistent domain records. Preferences DataStore currently stores non-sensitive UI settings only; it is not an encrypted vault.

## Development status

- [x] Dedicated feature branch created.
- [x] Initial Android app source foundation.
- [x] Basic project hygiene and import notes.
- [x] Gradle 8.7 Wrapper scripts and JAR added.
- [x] Namespaced Preferences DataStore adapter and persistent theme preference added.
- [ ] GitHub Actions build verification.
- [ ] Redmi 13C device verification.
- [ ] CEO review before any merge to `main`.

All work for this milestone is isolated on `feat/android-native-foundation`.
