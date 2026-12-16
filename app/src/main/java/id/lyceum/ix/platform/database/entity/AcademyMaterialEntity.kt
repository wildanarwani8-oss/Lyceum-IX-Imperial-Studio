package id.lyceum.ix.platform.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Offline-first learning material stored on this device. */
@Entity(tableName = "academy_materials")
data class AcademyMaterialEntity(
    @PrimaryKey val id: String,
    val title: String,
    val summary: String,
    val category: String,
    val content: String,
    val createdAtEpochMillis: Long,
    val updatedAtEpochMillis: Long,
)
