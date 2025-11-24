package tech.fathur.room.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import tech.fathur.room.data.local.dao.NoteDao
import tech.fathur.room.data.local.entity.Note

@Database(entities = [Note::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun getDatabase(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            val inst = Room.databaseBuilder(
                context = context.applicationContext,
                klass = AppDatabase::class.java,
                name = "app_database"
            ).build()
            INSTANCE = inst
            inst
        }
    }
}