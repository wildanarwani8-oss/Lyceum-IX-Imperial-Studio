package id.lyceum.ix.platform.storage

import id.lyceum.ix.platform.api.PlatformResult

/**
 * Minimal namespaced storage contract.
 * Implementations must define encryption, backup, lifecycle and deletion policy
 * before storing personal or sensitive information.
 */
interface KeyValueStore {
    fun read(namespace: String, key: String): PlatformResult<String?>

    fun write(namespace: String, key: String, value: String): PlatformResult<Unit>

    fun remove(namespace: String, key: String): PlatformResult<Unit>
}
