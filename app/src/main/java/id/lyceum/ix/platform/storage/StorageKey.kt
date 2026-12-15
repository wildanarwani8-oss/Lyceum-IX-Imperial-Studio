package id.lyceum.ix.platform.storage

/** Creates stable names for keys stored through the local key-value contract. */
internal object StorageKey {
    private val allowed = Regex("[A-Za-z0-9][A-Za-z0-9._-]{0,63}")

    fun toPreferenceName(namespace: String, key: String): String {
        require(allowed.matches(namespace)) { "Invalid storage namespace" }
        require(allowed.matches(key)) { "Invalid storage key" }
        return "$namespace::$key"
    }
}
