package id.lyceum.ix.platform.data

import id.lyceum.ix.platform.api.PlatformResult

/**
 * Persistence boundary scoped to exactly one owning domain.
 *
 * An implementation must reject keys whose owner differs from ownerDomain.
 * Cross-domain reads and writes must use an authorized application/API contract,
 * not another domain's repository or direct database access.
 *
 * This is a contract only. It does not provide durable storage by itself.
 */
interface DomainRecordRepository {
    val ownerDomain: DomainId

    fun find(key: RecordKey): PlatformResult<OwnedRecord?>

    /**
     * Stores a record only when the supplied precondition is satisfied.
     * CreateOnly means the key must not exist; MatchVersion means the current
     * record must have exactly that version.
     */
    fun save(
        record: OwnedRecord,
        condition: WriteCondition,
    ): PlatformResult<OwnedRecord>

    /** Deletes only when the current record version matches expectedVersion. */
    fun delete(
        key: RecordKey,
        expectedVersion: Long,
    ): PlatformResult<Unit>
}
