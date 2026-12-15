package id.lyceum.ix.platform.security

import id.lyceum.ix.platform.identity.Permission
import id.lyceum.ix.platform.identity.Principal
import id.lyceum.ix.platform.identity.UserId
import org.junit.Assert.assertFalse
import org.junit.Assert.assertEquals
import org.junit.Test

class DenyByDefaultAccessPolicyTest {
    private val policy = DenyByDefaultAccessPolicy()
    private val permission = Permission("workspace.read")

    @Test
    fun unauthenticatedPrincipalIsDenied() {
        val decision = policy.evaluate(null, permission)

        assertFalse(decision.allowed)
        assertEquals("AUTHENTICATION_REQUIRED", decision.reasonCode)
    }

    @Test
    fun authenticatedPrincipalIsDeniedUntilPolicyIsConfigured() {
        val principal = Principal(UserId("user-1"), setOf("member"))

        val decision = policy.evaluate(principal, permission)

        assertFalse(decision.allowed)
        assertEquals("POLICY_NOT_CONFIGURED", decision.reasonCode)
    }
}
