# CP-06 — API & Inter-Module Contract Foundation

Status: provider-neutral request/response contracts added; no transport or remote service activated.

## Purpose

Provide a consistent boundary for communication between LYCEUM domains while preserving the modular-monolith architecture. A module calls another module through an application/API contract, never by reaching into its database or internal implementation.

## Contracts added

- `DomainApiRequest`: target domain, operation, contract version, correlation ID, JSON payload, caller principal, and optional idempotency key.
- `DomainApiResponse`: correlation-preserving result envelope using the shared `PlatformResult`.
- `DomainApiHandler`: receiving-domain boundary for handling a request.

## Required handler behavior

- Authenticate and authorize the caller using the shared identity/security foundation.
- Reject unknown operations and unsupported contract versions.
- Validate payload JSON and the receiving domain's own payload schema.
- Preserve correlation IDs in success and failure responses.
- Enforce idempotency for operations that receive an idempotency key.
- Return safe error codes/messages; never expose secrets or internal stack traces.
- Apply domain ownership rules from CP-05. No cross-domain direct database access.

## Scope and safety

- Contracts are transport-neutral and remain in-process in this milestone.
- No HTTP client/server, API gateway, network permission, credentials, backend, or paid provider is introduced.
- The string payload is an opaque JSON contract, not a substitute for domain validation.
- Authentication, authorization, schema validation, idempotency storage, retries, rate limits, and transport adapters must be implemented by the concrete application boundary before production use.

## Validation

GitHub Actions runs Android unit tests and assembles the debug APK. Contract tests cover required metadata and invalid inputs only; they do not claim to prove transport security or end-to-end inter-module execution.
