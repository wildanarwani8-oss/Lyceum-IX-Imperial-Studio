package id.lyceum.ix.platform.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import id.lyceum.ix.platform.database.entity.AcademyMaterialEntity
import id.lyceum.ix.platform.database.entity.LearningNoteEntity
import id.lyceum.ix.platform.database.entity.LearningProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AcademyDao {
    @Query("SELECT * FROM academy_materials ORDER BY category COLLATE NOCASE, title COLLATE NOCASE")
    fun observeMaterials(): Flow<List<AcademyMaterialEntity>>

    @Query("SELECT * FROM academy_materials WHERE id = :materialId LIMIT 1")
    suspend fun getMaterial(materialId: String): AcademyMaterialEntity?

    @Upsert
    suspend fun saveMaterial(material: AcademyMaterialEntity)

    @Query("SELECT * FROM learning_progress ORDER BY lastOpenedAtEpochMillis DESC")
    fun observeProgress(): Flow<List<LearningProgressEntity>>

    @Upsert
    suspend fun saveProgress(progress: LearningProgressEntity)

    @Query("SELECT * FROM learning_notes ORDER BY updatedAtEpochMillis DESC")
    fun observeNotes(): Flow<List<LearningNoteEntity>>

    @Upsert
    suspend fun saveNote(note: LearningNoteEntity)

    @Query("DELETE FROM learning_notes WHERE id = :noteId")
    suspend fun deleteNote(noteId: String)
}
