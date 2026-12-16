package id.lyceum.ix.platform.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** One progress record per learning material. */
@Entity(tableName = "learning_progress")
data class LearningProgressEntity(
    @PrimaryKey val materialId: String,
    val isCompleted: Boolean = false,
    val lastOpenedAtEpochMillis: Long? = null,
    val completedAtEpochMillis: Long? = null,
)
