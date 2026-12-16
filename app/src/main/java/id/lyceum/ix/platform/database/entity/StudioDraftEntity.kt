package id.lyceum.ix.platform.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/** Text draft belonging to a Studio project; deleting its project deletes its drafts. */
@Entity(
    tableName = "studio_drafts",
    foreignKeys = [
        ForeignKey(
            entity = StudioProjectEntity::class,
            parentColumns = ["id"],
            childColumns = ["projectId"],
            onDelete = ForeignKey.CASCADE,
        )
    ],
    indices = [Index(value = ["projectId"])],
)
data class StudioDraftEntity(
    @PrimaryKey val id: String,
    val projectId: String,
    val title: String,
    val content: String,
    val createdAtEpochMillis: Long,
    val updatedAtEpochMillis: Long,
)
