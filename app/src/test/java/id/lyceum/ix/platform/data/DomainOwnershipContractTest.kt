package id.lyceum.ix.platform.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class DomainOwnershipContractTest {
    @Test
    fun recordKeyRetainsItsOwningDomain() {
        val key = RecordKey(
            owner = DomainId("academy"),
            recordType = "course",
            recordId = "course-001",
        )

        assertEquals("academy", key.owner.value)
    }

    @Test
    fun recordEnvelopeRequiresPositiveSchemaAndRecordVersions() {
        val key = RecordKey(DomainId("skriptorium"), "manuscript", "doc-001")

        assertThrows(IllegalArgumentException::class.java) {
            OwnedRecord(
                key = key,
                schemaVersion = 0,
                version = 1,
                createdAtEpochMs = 1,
                updatedAtEpochMs = 1,
                payloadJson = """{"title":"Draft"}""",
            )
        }
        assertThrows(IllegalArgumentException::class.java) {
            OwnedRecord(
                key = key,
                schemaVersion = 1,
                version = 0,
                createdAtEpochMs = 1,
                updatedAtEpochMs = 1,
                payloadJson = """{"title":"Draft"}""",
            )
        }
    }

    @Test
    fun writeConditionRejectsInvalidExpectedVersion() {
        assertThrows(IllegalArgumentException::class.java) {
            WriteCondition.MatchVersion(0)
        }
    }
}
