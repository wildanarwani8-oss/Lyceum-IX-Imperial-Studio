# FABER STUDIO — Project Workspace

Status: implementation baseline proposal for CEO review through the feature branch.
Scope: first vertical slice of FABER STUDIO inside the existing LYCEUM Android application.

## Product outcome

A user can create, browse, open, rename, and delete creative projects. Project metadata is stored locally and remains available after the app is closed. This is the first usable workspace, not the complete creative editor.

## Existing platform constraints

- Continue the existing native Android application.
- Kotlin 2.1.0, Jetpack Compose, Material 3, min SDK 26, Java 17.
- Room is the structured local-data technology; Preferences DataStore remains for small preferences only.
- Offline-first and FREE-FIRST. No backend, paid API, login, cloud sync, analytics, or runtime network dependency.
- Preserve the existing navigation shell and theme.
- Do not change application ID, package namespace, or database schema without an explicit migration plan.

## First vertical slice

1. Studio landing screen shows saved projects, empty state, and a clear create-project action.
2. Create project: required title; optional short description; default project type is 2D animation.
3. Project list: title, project type, last-updated timestamp.
4. Open project: enters a project workspace shell with project identity and future editor entry points.
5. Rename project.
6. Delete project only after a confirmation step.
7. Persist every change locally and observe updates through Flow.

## Proposed module boundaries

- studio/presentation: Compose screens, UI state, and user events.
- studio/domain: project model, repository contract, and use cases.
- studio/data: Room entity/DAO adapter and repository implementation.
- studio/navigation: Studio destinations and navigation arguments.
- platform/storage: reuse the existing Room database and migration chain.

Keep Compose out of domain and data layers. Keep Android file access behind a storage abstraction for later media assets.

## Initial project record

Proposed fields (final mapping must be reconciled with the existing Room entities before coding):
- stable ID (UUID string)
- title
- description (nullable)
- project type (e.g. 2D animation)
- created timestamp
- updated timestamp

Do not create a duplicate projects table if the existing Studio persistence model already supports these fields. Inspect the actual entity, DAO, database version, and migrations first.

## Acceptance criteria

- [ ] Create a project and see it in the list immediately.
- [ ] Project remains after app restart.
- [ ] Open and rename a project successfully.
- [ ] Delete requires confirmation and then removes the project.
- [ ] Empty, loading, and error states are readable on a phone.
- [ ] Unit tests cover project validation and repository behavior.
- [ ] Existing app navigation, theme, and Akademi data remain intact.
- [ ] GitHub Actions unit tests and debug APK build pass.
- [ ] Manual Redmi 13C verification is recorded separately; CI is not a substitute.

## Implementation guardrails

- First inspect the existing Studio entity, DAO, database registration, version, and migrations.
- If schema changes are needed, add an explicit Room migration and migration test; never use destructive fallback.
- Implement one vertical slice at a time. Character Library, script editor, storyboard, animation timeline, audio, and rendering are later increments.
- Keep media files out of Room blobs; store metadata in Room and files in app-private storage, with export integration considered later.
- No merge to main, release, publication, or deployment as part of this checkpoint.