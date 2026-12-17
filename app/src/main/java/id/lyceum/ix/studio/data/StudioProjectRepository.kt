package id.lyceum.ix.studio.data

import id.lyceum.ix.platform.database.dao.StudioDao
import id.lyceum.ix.platform.database.entity.StudioProjectEntity
import id.lyceum.ix.studio.domain.StudioProjectRules
import java.util.UUID
import kotlinx.coroutines.flow.Flow

/** Coordinates creative-project records through the existing shared Room database. */
class StudioProjectRepository(
    private val studioDao: StudioDao,
) {
    fun observeProjects(): Flow<List<StudioProjectEntity>> = studioDao.observeProjects()

    suspend fun createProject(titleInput: String, descriptionInput: String): String {
        val title = StudioProjectRules.normalizedTitle(titleInput)
            ?: throw IllegalArgumentException("Nama proyek wajib diisi dan maksimal 60 karakter.")
        val now = System.currentTimeMillis()
        val id = UUID.randomUUID().toString()
        studioDao.saveProject(
            StudioProjectEntity(
                id = id,
                title = title,
                description = descriptionInput.trim(),
                projectType = "ANIMASI_2D",
                createdAtEpochMillis = now,
                updatedAtEpochMillis = now,
            )
        )
        return id
    }

    suspend fun renameProject(projectId: String, titleInput: String) {
        val title = StudioProjectRules.normalizedTitle(titleInput)
            ?: throw IllegalArgumentException("Nama proyek wajib diisi dan maksimal 60 karakter.")
        val current = studioDao.getProject(projectId) ?: return
        studioDao.saveProject(
            current.copy(
                title = title,
                updatedAtEpochMillis = System.currentTimeMillis(),
            )
        )
    }

    suspend fun deleteProject(projectId: String) {
        // The existing StudioDraftEntity foreign key cascades draft deletion.
        studioDao.deleteProject(projectId)
    }
}
