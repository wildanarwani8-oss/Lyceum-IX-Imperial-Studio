package id.lyceum.ix.platform.storage

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class StorageKeyTest {
    @Test
    fun combinesNamespaceAndKey() {
        assertEquals("ui::dark_mode", StorageKey.toPreferenceName("ui", "dark_mode"))
    }

    @Test
    fun rejectsBlankNamespace() {
        assertThrows(IllegalArgumentException::class.java) {
            StorageKey.toPreferenceName(" ", "dark_mode")
        }
    }

    @Test
    fun rejectsBlankKey() {
        assertThrows(IllegalArgumentException::class.java) {
            StorageKey.toPreferenceName("ui", "")
        }
    }

    @Test
    fun rejectsUnsupportedCharacters() {
        assertThrows(IllegalArgumentException::class.java) {
            StorageKey.toPreferenceName("ui/settings", "dark_mode")
        }
    }

    @Test
    fun rejectsIdentifiersLongerThan64Characters() {
        assertThrows(IllegalArgumentException::class.java) {
            StorageKey.toPreferenceName("u".repeat(65), "dark_mode")
        }
    }
}
