package id.lyceum.ix.platform.security

import id.lyceum.ix.platform.identity.Permission
import id.lyceum.ix.platform.identity.Principal

data class AccessDecision(
    val allowed: Boolean,
    val reasonCode: String,
) {
    companion object {
        fun deny(reasonCode: String = "ACCESS_DENIED") =
            AccessDecision(allowed = false, reasonCode = reasonCode)
    }
}

/**
 * Authorization boundary. Concrete policy and identity providers are injected
 * by a later, separately reviewed implementation.
 *
 * This is a regular interface because Kotlin SAM interfaces cannot declare
 * default values on their abstract method parameters.
 */
interface AccessPolicy {
    fun evaluate(
        principal: Principal?,
        permission: Permission,
        resourceId: String? = null,
    ): AccessDecision
}

/** Safe baseline: unauthenticated or unconfigured access is always denied. */
class DenyByDefaultAccessPolicy : AccessPolicy {
    override fun evaluate(
        principal: Principal?,
        permission: Permission,
        resourceId: String?,
    ): AccessDecision = AccessDecision.deny(
        if (principal == null) "AUTHENTICATION_REQUIRED" else "POLICY_NOT_CONFIGURED",
    )
}
