package id.lyceum.ix.platform.data

/**
 * Stable identifier for the bounded context that owns a record.
 * Ownership is assigned by architecture, never by the caller at runtime.
 */
@JvmInline
value class DomainId(val value: String) {
    init {
        require(value.isNotBlank()) { "DomainId must not be blank." }
    }
}

/** Logical identity of a record within its owning domain. */
data class RecordKey(
    val owner: DomainId,
    val recordType: String,
    val recordId: String,
) {
    init {
        require(recordType.isNotBlank()) { "Record type must not be blank." }
        require(recordId.isNotBlank()) { "Record id must not be blank." }
    }
}

/**
 * Provider-neutral record envelope. payloadJson remains opaque to the platform;
 * the owning domain validates its own payload schema.
 */
data class OwnedRecord(
    val key: RecordKey,
    val schemaVersion: Int,
    val version: Long,
    val createdAtEpochMs: Long,
    val updatedAtEpochMs: Long,
    val payloadJson: String,
) {
    init {
        require(schemaVersion > 0) { "Schema version must be positive." }
        require(version > 0) { "Record version must be positive." }
        require(createdAtEpochMs >= 0) { "Creation timestamp must not be negative." }
        require(updatedAtEpochMs >= createdAtEpochMs) {
            "Updated timestamp must not precede creation timestamp."
        }
        require(payloadJson.isNotBlank()) { "Record payload must not be blank." }
    }
}

/**
 * Explicit write precondition. CreateOnly prevents accidental overwrite;
 * MatchVersion supports optimistic concurrency without blind last-write-wins.
 */
sealed interface WriteCondition {
    data object CreateOnly : WriteCondition
    data class MatchVersion(val version: Long) : WriteCondition {
        init {
            require(version > 0) { "Expected version must be positive." }
        }
    }
}
