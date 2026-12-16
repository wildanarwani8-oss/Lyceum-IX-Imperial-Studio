# CP-07A — Akademi & Studio Data Foundation

Status: implementation started on `feat/android-native-foundation`.

## Scope
- Add a local Room database for structured Akademi and Studio records.
- Keep Preferences DataStore for small app settings such as the selected appearance.
- Keep all application data on-device; no network permission, backend, account, cloud sync, paid API, or provider activation is introduced.
- Do not change the existing dashboard, navigation, theme behavior, or launcher flow.

## Local data model
- Akademi: learning materials, learning progress, and private learning notes.
- Studio: projects and text drafts.
- Studio drafts reference their parent project and are removed when that project is deleted.
- Data is observed through Kotlin Flow and written through suspend DAO methods.

## Database policy
- Database name: `lyceum_local.db`.
- Initial schema version: 1.
- No destructive migration fallback is configured.
- Before a future schema change ships, add and test an explicit Room migration.
- This initial foundation stores ordinary app content only. Do not store credentials, payment data, or sensitive personal information here.

## Verification
- Required: Gradle unit tests and debug APK build in the free Colab workflow.
- Required next device check: existing app still opens, theme preference still persists, and database initialization does not disrupt the dashboard.
- GitHub Actions remains outside this checkpoint because its budget is intentionally kept at zero.
