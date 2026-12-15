package id.lyceum.ix.platform.audit

import id.lyceum.ix.platform.api.PlatformResult
import id.lyceum.ix.platform.identity.UserId

enum class AuditOutcome {
    ACCEPTED,
    REJECTED,
    FAILED,
}

data class AuditRecord(
    val actorId: UserId?,
    val action: String,
    val resourceType: String,
    val resourceId: String?,
    val outcome: AuditOutcome,
    val correlationId: String,
    val occurredAtEpochMillis: Long,
) {
    init {
        require(action.isNotBlank()) { "Audit action must not be blank." }
        require(resourceType.isNotBlank()) { "Resource type must not be blank." }
        require(correlationId.isNotBlank()) { "Correlation ID must not be blank." }
        require(occurredAtEpochMillis >= 0) { "Audit timestamp must be non-negative." }
    }
}

/** Persistence and retention are intentionally provided by a future adapter. */
fun interface AuditSink {
    fun append(record: AuditRecord): PlatformResult<Unit>
}
