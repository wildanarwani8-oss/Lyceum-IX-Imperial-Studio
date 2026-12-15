package id.lyceum.ix.platform.events

import id.lyceum.ix.platform.api.PlatformResult

interface DomainEvent {
    val eventId: String
    val eventType: String
    val schemaVersion: Int
    val occurredAtEpochMillis: Long
    val correlationId: String
}

fun interface EventPublisher {
    fun publish(event: DomainEvent): PlatformResult<Unit>
}
