# CP-04 — Shared Platform Foundation

Status: implementation foundation added; runtime adapters and end-to-end verification remain open.

## Scope

CP-04 establishes stable, provider-neutral contracts inside the existing Android application module. It deliberately preserves the single-module Kotlin/Compose foundation while domain boundaries mature.

## Contracts added

- `platform.api`: transport-neutral success/failure result.
- `platform.identity`: user identity, principal and permission value objects.
- `platform.security`: authorization boundary with deny-by-default baseline.
- `platform.audit`: audit record and append contract.
- `platform.events`: versioned domain-event envelope contract.
- `platform.storage`: namespaced key-value persistence contract.
- `platform.notifications`: notification message and delivery contract.
- `platform.config`: non-secret runtime environment configuration.

## Security and cost decisions

- No network permission, remote provider, hosted database, analytics SDK, credential, or paid service is introduced.
- Authorization denies access until a concrete policy is configured.
- Interfaces do not pretend to authenticate, persist, publish, or deliver anything.
- Sensitive data storage requires a separately reviewed encryption, retention, backup and deletion design.
- Provider activation and production credentials remain outside this checkpoint.

## Explicitly deferred

- Concrete authentication and account lifecycle.
- Role/permission administration and CEO approval workflow integration.
- Database implementation, migrations and cloud synchronization.
- API client, API gateway and event broker.
- Durable audit storage and notification delivery.
- Secret management and production environment wiring.

## Validation

A GitHub Actions Android CI workflow is added to generate the Gradle wrapper in CI, run unit tests and assemble the debug APK. The workflow result must be checked before this checkpoint is marked build-verified.
