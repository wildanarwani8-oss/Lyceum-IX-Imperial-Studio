# FABER STUDIO — Project Workspace

Status: first implementation slice committed on a dedicated feature branch.
Scope: project management and local workspace shell inside the existing LYCEUM Android application.

## Product outcome

A user can create, browse, open, rename, and delete creative projects. Project metadata is stored locally and observed through Room Flow. This is the first usable workspace, not the complete creative editor.

## Existing platform constraints

- Continue the existing native Android application.
- Kotlin 2.1.0, Jetpack Compose, Material 3, min SDK 26, Java 17.
- Reuse the existing Room database `lyceum_local.db`; Preferences DataStore remains for small preferences only.
- Offline-first and FREE-FIRST. No backend, paid API, login, cloud sync, analytics, or runtime network dependency.
- Preserve the existing navigation shell and theme.
- No database schema change was needed for this slice.

## Existing persistence reused

- `StudioProjectEntity` already stores ID, title, description, project type, status, and timestamps.
- `StudioDao` already provides project observation, lookup, upsert, and delete.
- `StudioDraftEntity` has a foreign key to the project with cascade delete.
- `LyceumDatabase` already registers both Studio entities and exposes the existing DAO.

No duplicate project table or second database was introduced.

## Implemented first vertical slice

- Studio tab now opens the FABER STUDIO project workspace.
- Create project with required title, optional description, and default 2D Animation type.
- Observe and display saved projects ordered by most recently updated.
- Open a project workspace shell.
- Rename projects.
- Delete projects only after confirmation; existing Room foreign-key cascade removes linked drafts.
- Project metadata persists through the existing Room database.
- Added pure title validation rules and unit tests.

## Source files

- `app/src/main/java/id/lyceum/ix/studio/data/StudioProjectRepository.kt`
- `app/src/main/java/id/lyceum/ix/studio/domain/StudioProjectRules.kt`
- `app/src/main/java/id/lyceum/ix/studio/presentation/StudioWorkspaceScreen.kt`
- `app/src/test/java/id/lyceum/ix/studio/domain/StudioProjectRulesTest.kt`
- `app/src/main/java/id/lyceum/ix/MainActivity.kt`

## Acceptance and verification

- [x] Reuse existing Studio Room entity, DAO, and database; no duplicate schema.
- [x] Add project create/list/open/rename/delete UI flow.
- [x] Require confirmation before delete.
- [x] Add title validation unit tests.
- [ ] GitHub Actions unit tests and debug APK build pass for the implementation commit.
- [ ] Manual Redmi 13C verification is recorded separately; CI is not a substitute.

## Next increment

Character Library linked to a project, followed by Story & Script and Scene / Storyboard. Keep media files out of Room blobs; store metadata in Room and media files in app-private storage.

## Guardrails

- Add explicit Room migrations and migration tests if a future feature changes the schema; never use destructive fallback.
- No merge to `main`, release, publication, or deployment as part of this checkpoint.
