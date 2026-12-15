package id.lyceum.ix.platform.notifications

import id.lyceum.ix.platform.api.PlatformResult
import id.lyceum.ix.platform.identity.UserId

data class NotificationMessage(
    val recipientId: UserId,
    val title: String,
    val body: String,
    val category: String,
    val correlationId: String,
) {
    init {
        require(title.isNotBlank()) { "Notification title must not be blank." }
        require(body.isNotBlank()) { "Notification body must not be blank." }
        require(category.isNotBlank()) { "Notification category must not be blank." }
        require(correlationId.isNotBlank()) { "Correlation ID must not be blank." }
    }
}

/** Delivery provider is optional and must be configured outside this contract. */
fun interface NotificationGateway {
    fun deliver(message: NotificationMessage): PlatformResult<Unit>
}
