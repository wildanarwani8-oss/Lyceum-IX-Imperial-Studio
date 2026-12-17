package id.lyceum.ix.studio.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class StudioProjectRulesTest {
    @Test
    fun trimsSurroundingWhitespace() {
        assertEquals("Film Pendek", StudioProjectRules.normalizedTitle("  Film Pendek  "))
    }

    @Test
    fun rejectsBlankTitle() {
        assertNull(StudioProjectRules.normalizedTitle("   "))
    }

    @Test
    fun rejectsTitleLongerThanSixtyCharacters() {
        assertNull(StudioProjectRules.normalizedTitle("A".repeat(61)))
    }

    @Test
    fun acceptsTitleAtMaximumLength() {
        val title = "A".repeat(StudioProjectRules.MAX_TITLE_LENGTH)
        assertEquals(title, StudioProjectRules.normalizedTitle(title))
    }
}
