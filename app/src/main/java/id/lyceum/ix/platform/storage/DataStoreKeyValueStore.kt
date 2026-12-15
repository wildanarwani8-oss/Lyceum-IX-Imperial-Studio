package id.lyceum.ix.platform.storage

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import id.lyceum.ix.platform.api.PlatformResult
import kotlinx.coroutines.flow.first
import java.io.IOException

private val Context.lyceumPreferencesDataStore by preferencesDataStore(
    name = "lyceum_preferences"
)

/**
 * Lightweight, app-private Preferences DataStore adapter.
 *
 * This adapter is intended for non-sensitive local settings and small values.
 * It is not an encrypted vault or a replacement for a domain database.
 */
class DataStoreKeyValueStore(context: Context) : KeyValueStore {
    private val dataStore: DataStore<Preferences> =
        context.applicationContext.lyceumPreferencesDataStore

    override suspend fun read(namespace: String, key: String): PlatformResult<String?> {
        val preferenceKey = preferenceKey(namespace, key) ?: return invalidKeyResult()
        return try {
            PlatformResult.Success(dataStore.data.first()[preferenceKey])
        } catch (_: IOException) {
            PlatformResult.Failure("STORAGE_READ_FAILED", "Pengaturan lokal tidak dapat dibaca.", true)
        } catch (_: Exception) {
            PlatformResult.Failure("STORAGE_READ_FAILED", "Pengaturan lokal tidak dapat dibaca.", false)
        }
    }

    override suspend fun write(namespace: String, key: String, value: String): PlatformResult<Unit> {
        val preferenceKey = preferenceKey(namespace, key) ?: return invalidKeyResult()
        return try {
            dataStore.edit { preferences -> preferences[preferenceKey] = value }
            PlatformResult.Success(Unit)
        } catch (_: IOException) {
            PlatformResult.Failure("STORAGE_WRITE_FAILED", "Pengaturan lokal tidak dapat disimpan.", true)
        } catch (_: Exception) {
            PlatformResult.Failure("STORAGE_WRITE_FAILED", "Pengaturan lokal tidak dapat disimpan.", false)
        }
    }

    override suspend fun remove(namespace: String, key: String): PlatformResult<Unit> {
        val preferenceKey = preferenceKey(namespace, key) ?: return invalidKeyResult()
        return try {
            dataStore.edit { preferences -> preferences.remove(preferenceKey) }
            PlatformResult.Success(Unit)
        } catch (_: IOException) {
            PlatformResult.Failure("STORAGE_REMOVE_FAILED", "Pengaturan lokal tidak dapat dihapus.", true)
        } catch (_: Exception) {
            PlatformResult.Failure("STORAGE_REMOVE_FAILED", "Pengaturan lokal tidak dapat dihapus.", false)
        }
    }

    private fun preferenceKey(namespace: String, key: String) =
        runCatching { StorageKey.toPreferenceName(namespace, key) }
            .getOrNull()
            ?.let(::stringPreferencesKey)

    private fun invalidKeyResult() = PlatformResult.Failure(
        "INVALID_STORAGE_KEY",
        "Nama ruang dan kunci penyimpanan tidak valid.",
        false,
    )
}
