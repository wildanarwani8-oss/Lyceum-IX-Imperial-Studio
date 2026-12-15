package id.lyceum.ix.platform.storage

import id.lyceum.ix.platform.api.PlatformResult

/**
 * Namespaced local key-value storage contract.
 *
 * Operations are suspending because Android persistence may involve disk I/O.
 * Implementations must define encryption, backup, lifecycle and deletion policy
 * before storing personal or sensitive information.
 */
interface KeyValueStore {
    suspend fun read(namespace: String, key: String): PlatformResult<String?>

    suspend fun write(namespace: String, key: String, value: String): PlatformResult<Unit>

    suspend fun remove(namespace: String, key: String): PlatformResult<Unit>
}
