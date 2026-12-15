package id.lyceum.ix.platform.identity

@JvmInline
value class UserId(val value: String) {
    init {
        require(value.isNotBlank()) { "UserId must not be blank." }
    }
}

/**
 * Authenticated identity context supplied by a future identity adapter.
 * This model does not authenticate users or issue credentials.
 */
data class Principal(
    val userId: UserId,
    val roles: Set<String> = emptySet(),
)

@JvmInline
value class Permission(val value: String) {
    init {
        require(value.isNotBlank()) { "Permission must not be blank." }
    }
}
