# CP-05 — Data Ownership & Persistence Foundation

Status: provider-neutral ownership and repository contracts added; no durable adapter or database is activated.

## Purpose

Establish enforceable boundaries for domain-owned data while preserving the modular-monolith Android foundation. Each domain owns its records and validates its own payload schema.

## Contracts added

- `DomainId`: stable bounded-context identifier.
- `RecordKey`: record identity includes its owning domain.
- `OwnedRecord`: opaque JSON payload envelope with schema version, record version and timestamps.
- `WriteCondition`: create-only and expected-version preconditions for safe writes.
- `DomainRecordRepository`: domain-scoped read, save and version-checked delete contract.

## Ownership rules

- A repository instance serves exactly one `ownerDomain`.
- Implementations must reject a record key owned by another domain.
- A domain must not read or mutate another domain's persistence directly.
- Cross-domain access goes through authorized application/API contracts.
- Domain code remains responsible for validating and evolving its payload schema.
- Optimistic concurrency is explicit; blind last-write-wins is not the default.

## Persistence and safety decisions

- No database engine, ORM, schema migration, hosted backend, network permission or paid service is introduced.
- No repository implementation is claimed to be durable at this checkpoint.
- Sensitive payload encryption, retention, backup, export, deletion and offline conflict policy require concrete adapter design before personal or sensitive data is stored.
- The existing namespaced key-value contract remains suitable only for small platform preferences, not as a substitute for domain repositories.

## Deferred

- Final database and ORM selection.
- Android local database adapter and backend persistence adapter.
- Migration strategy and concrete domain schemas.
- Synchronization, conflict resolution and backup/restore.
- Data retention, privacy export and deletion workflows.

## Validation

GitHub Actions must pass Android unit tests and debug APK assembly before CP-05 is build-verified. Contract tests validate value invariants only; they do not prove runtime persistence, cross-domain enforcement by a concrete adapter, or database behavior.
