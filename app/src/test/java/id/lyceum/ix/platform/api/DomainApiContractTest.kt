package id.lyceum.ix.platform.api

import id.lyceum.ix.platform.data.DomainId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class DomainApiContractTest {
    @Test
    fun request_retains_target_and_correlation_metadata() {
        val request = DomainApiRequest(
            DomainId("academy"), "course.read", 1, "corr-123",
            """{"courseId":"course-1"}""", "user-1", "request-123",
        )
        assertEquals("academy", request.targetDomain.value)
        assertEquals("corr-123", request.correlationId)
        assertEquals("request-123", request.idempotencyKey)
    }

    @Test
    fun request_rejects_nonpositive_contract_version() {
        assertThrows(IllegalArgumentException::class.java) {
            DomainApiRequest(DomainId("academy"), "course.read", 0, "corr-1", "{}", "user-1")
        }
    }

    @Test
    fun request_rejects_blank_operation_and_principal() {
        assertThrows(IllegalArgumentException::class.java) {
            DomainApiRequest(DomainId("academy"), " ", 1, "corr-1", "{}", "user-1")
        }
        assertThrows(IllegalArgumentException::class.java) {
            DomainApiRequest(DomainId("academy"), "course.read", 1, "corr-1", "{}", " ")
        }
    }

    @Test
    fun optional_idempotency_key_cannot_be_blank() {
        assertThrows(IllegalArgumentException::class.java) {
            DomainApiRequest(DomainId("academy"), "course.create", 1, "corr-1", "{}", "user-1", " ")
        }
    }

    @Test
    fun response_requires_correlation_id() {
        assertThrows(IllegalArgumentException::class.java) {
            DomainApiResponse("", PlatformResult.Success("{}"))
        }
    }
}
