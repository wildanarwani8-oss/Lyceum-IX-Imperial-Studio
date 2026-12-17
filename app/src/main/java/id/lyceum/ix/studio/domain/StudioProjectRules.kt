package id.lyceum.ix.studio.domain

/** Pure validation rules for Studio project metadata. */
object StudioProjectRules {
    const val MAX_TITLE_LENGTH = 60

    fun normalizedTitle(input: String): String? {
        val title = input.trim()
        return title.takeIf { it.isNotEmpty() && it.length <= MAX_TITLE_LENGTH }
    }
}
