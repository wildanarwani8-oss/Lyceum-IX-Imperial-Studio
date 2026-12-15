package id.lyceum.ix.platform.config

enum class AppEnvironment {
    DEVELOPMENT,
    TEST,
    PRODUCTION,
}

/**
 * Non-secret runtime configuration. Secrets must be supplied by a secure
 * platform mechanism and must never be added to source control.
 */
data class PlatformConfig(
    val environment: AppEnvironment = AppEnvironment.DEVELOPMENT,
    val networkEnabled: Boolean = false,
    val externalProvidersEnabled: Boolean = false,
)
