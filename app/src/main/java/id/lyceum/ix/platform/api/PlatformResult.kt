package id.lyceum.ix.platform.api

/**
 * Transport-neutral result shared by platform capabilities.
 * Failure messages must be safe for display and must not contain secrets.
 */
sealed interface PlatformResult<out T> {
    data class Success<T>(val value: T) : PlatformResult<T>

    data class Failure(
        val code: String,
        val message: String,
        val retryable: Boolean = false,
    ) : PlatformResult<Nothing>
}
