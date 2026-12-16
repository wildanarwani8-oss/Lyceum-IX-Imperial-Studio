package id.lyceum.ix.platform.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import id.lyceum.ix.platform.database.entity.StudioDraftEntity
import id.lyceum.ix.platform.database.entity.StudioProjectEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StudioDao {
    @Query("SELECT * FROM studio_projects ORDER BY updatedAtEpochMillis DESC")
    fun observeProjects(): Flow<List<StudioProjectEntity>>

    @Query("SELECT * FROM studio_projects WHERE id = :projectId LIMIT 1")
    suspend fun getProject(projectId: String): StudioProjectEntity?

    @Upsert
    suspend fun saveProject(project: StudioProjectEntity)

    @Query("SELECT * FROM studio_drafts WHERE projectId = :projectId ORDER BY updatedAtEpochMillis DESC")
    fun observeDrafts(projectId: String): Flow<List<StudioDraftEntity>>

    @Upsert
    suspend fun saveDraft(draft: StudioDraftEntity)

    @Query("DELETE FROM studio_drafts WHERE id = :draftId")
    suspend fun deleteDraft(draftId: String)

    @Query("DELETE FROM studio_projects WHERE id = :projectId")
    suspend fun deleteProject(projectId: String)
}
