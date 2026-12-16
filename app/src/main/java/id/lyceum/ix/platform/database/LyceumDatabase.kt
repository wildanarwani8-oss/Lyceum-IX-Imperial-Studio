package id.lyceum.ix.platform.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import id.lyceum.ix.platform.database.dao.AcademyDao
import id.lyceum.ix.platform.database.dao.StudioDao
import id.lyceum.ix.platform.database.entity.AcademyMaterialEntity
import id.lyceum.ix.platform.database.entity.LearningNoteEntity
import id.lyceum.ix.platform.database.entity.LearningProgressEntity
import id.lyceum.ix.platform.database.entity.StudioDraftEntity
import id.lyceum.ix.platform.database.entity.StudioProjectEntity

@Database(
    entities = [
        AcademyMaterialEntity::class,
        LearningProgressEntity::class,
        LearningNoteEntity::class,
        StudioProjectEntity::class,
        StudioDraftEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class LyceumDatabase : RoomDatabase() {
    abstract fun academyDao(): AcademyDao
    abstract fun studioDao(): StudioDao

    companion object {
        @Volatile
        private var instance: LyceumDatabase? = null

        fun getInstance(context: Context): LyceumDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    LyceumDatabase::class.java,
                    "lyceum_local.db",
                ).build().also { instance = it }
            }
    }
}
