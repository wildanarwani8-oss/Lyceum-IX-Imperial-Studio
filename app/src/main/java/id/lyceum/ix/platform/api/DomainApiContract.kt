package id.lyceum.ix.platform.api

import id.lyceum.ix.platform.data.DomainId

/** Versioned, transport-neutral request exchanged across domain boundaries. */
data class DomainApiRequest(
    val targetDomain: DomainId,
    val operation: String,
    val contractVersion: Int,
    val correlationId: String,
    val payloadJson: String,
    val principalId: String,
    val idempotencyKey: String? = null,
) {
    init {
        require(operation.isNotBlank()) { "operation must not be blank" }
        require(contractVersion > 0) { "contractVersion must be positive" }
        require(correlationId.isNotBlank()) { "correlationId must not be blank" }
        require(payloadJson.isNotBlank()) { "payloadJson must not be blank" }
        require(principalId.isNotBlank()) { "principalId must not be blank" }
        require(idempotencyKey == null || idempotencyKey.isNotBlank()) {
            "idempotencyKey must not be blank when provided"
        }
    }
}

/** Result envelope preserves correlation across module boundaries. */
data class DomainApiResponse(
    val correlationId: String,
    val result: PlatformResult<String>,
) {
    init {
        require(correlationId.isNotBlank()) { "correlationId must not be blank" }
    }
}

/**
 * Receiving-domain boundary. Implementations must authorize the principal,
 * validate operation/version/payload, and enforce idempotency when supplied.
 */
fun interface DomainApiHandler {
    fun handle(request: DomainApiRequest): DomainApiResponse
}
