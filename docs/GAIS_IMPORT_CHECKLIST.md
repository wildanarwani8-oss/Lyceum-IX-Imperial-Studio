# Google AI Studio — Import Checklist

## Target

Import the existing Android source project from the GitHub branch:

`feat/android-native-foundation`

Repository: `wildanarwani8-oss/Lyceum-IX-Imperial-Studio`

## Before import

- Confirm the GitHub account authorized in AI Studio can access this private repository.
- Select the repository and the feature branch, not `main`, if the import UI offers a branch selector.
- Choose the Android platform/build flow, not the default web app flow.
- Keep this as a private prototype. Do not publish, deploy, or enable paid cloud services.

## Expected project shape

- Kotlin + Jetpack Compose + Material 3.
- One Android application module: `:app`.
- One launcher activity: `id.lyceum.ix.MainActivity`.
- Gradle Kotlin DSL files at repository root and in `app/`.
- Android manifest under `app/src/main/`.

## First import verification

1. Confirm AI Studio recognizes the project as a native Android app.
2. Confirm the dashboard opens in the Android emulator preview.
3. Check navigation: Beranda, Akademi, Studio, Setelan.
4. Switch light/dark mode.
5. Check build output for dependency, Gradle, or Kotlin errors.
6. Do not sync AI Studio changes back to GitHub until reviewing the file diff and confirming the target is still `feat/android-native-foundation`.

## Important platform notes

Google's current Android guide documents a single-activity, single-module Kotlin/Compose project model. It also documents Android emulator preview and physical-device installation. The Android guide currently lists ZIP download for Android projects; GitHub import is documented in the general Build Mode guide. Therefore, verify the import option and Android project recognition in the actual account UI before assuming the complete round-trip sync workflow is available for Android.

## Cost and safety

- Do not enable Firebase, Gemini API, Cloud Run, or Play Console publishing for this first import.
- Do not add API keys, credentials, or signing files to the repository.
- Keep `main` unchanged.
- Do not merge or deploy without separate CEO approval.

## Current status

Prepared for an import attempt. Not yet imported or build-verified in AI Studio.
