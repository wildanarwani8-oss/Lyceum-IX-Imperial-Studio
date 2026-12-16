package id.lyceum.ix.platform.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** A learner's private, locally stored note. */
@Entity(tableName = "learning_notes")
data class LearningNoteEntity(
    @PrimaryKey val id: String,
    val materialId: String?,
    val title: String,
    val body: String,
    val createdAtEpochMillis: Long,
    val updatedAtEpochMillis: Long,
)
