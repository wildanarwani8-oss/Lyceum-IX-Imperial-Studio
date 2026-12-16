package id.lyceum.ix.platform.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** A locally owned creative or planning project. */
@Entity(tableName = "studio_projects")
data class StudioProjectEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val projectType: String,
    val status: String = "DRAFT",
    val createdAtEpochMillis: Long,
    val updatedAtEpochMillis: Long,
)
