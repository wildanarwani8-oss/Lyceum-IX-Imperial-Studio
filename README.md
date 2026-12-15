# LYCEUM | IX FABER LUDENS Renaissance

**LIA — Main Interface** is the first Android application foundation for LYCEUM | IX FABER LUDENS Renaissance.

> Kami tidak sekadar menciptakan. Kami merancang karya yang bermakna.

## Current milestone

- Android-first native application using Kotlin and Jetpack Compose.
- Single-activity, single-module project shape.
- LIA dashboard shell with Beranda, Akademi, Studio, and Setelan sections.
- Light and dark appearance switch.
- FREE-FIRST: no paid API, no mandatory cloud, and no deployment configuration.
- No runtime network permission or network dependency in this milestone.

## Repository layout

- `app/` — Android application source.
- `docs/PRODUCT_OVERVIEW.md` — first product scope and experience.
- `docs/ARCHITECTURE.md` — technical foundation and current boundaries.
- `docs/GAIS_IMPORT_CHECKLIST.md` — preparation for Google AI Studio import.

## Build configuration

- Android Gradle Plugin: 8.7.3.
- Gradle: 8.9.
- Kotlin: 2.0.21.
- JDK: 17.
- Android SDK: compile/target 35; minimum 26.

The Gradle Wrapper scripts and wrapper JAR are not included yet. Use Google AI Studio's Android Build import workflow or generate the wrapper in a compatible Android development environment before running a command-line build. A successful Gradle build has not yet been recorded.

## Current limitations

This is a first application shell, not the complete LYCEUM world simulation. It does not yet include account login, cloud sync, AI provider integration, character simulation, or persistent user data. Those capabilities require separate design and approval.

## Development status

- [x] Dedicated feature branch created.
- [x] Initial Android app source foundation.
- [x] Basic project hygiene and import notes.
- [ ] Gradle build and emulator/device verification.
- [ ] CEO review before any merge to `main`.

All work for this milestone is isolated on `feat/lia-android-foundation`.
