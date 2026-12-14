package com.isgg.bibleapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.isgg.bibleapp.data.local.dao.BookDao
import com.isgg.bibleapp.data.local.dao.FavoriteDao
import com.isgg.bibleapp.data.local.dao.VerseDao
import com.isgg.bibleapp.data.local.entity.BookEntity
import com.isgg.bibleapp.data.local.entity.FavoriteEntity
import com.isgg.bibleapp.data.local.entity.VerseEntity

@Database(
    entities = [BookEntity::class, VerseEntity::class, FavoriteEntity::class],
    version = 2,
    exportSchema = false
)
abstract class BibleDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao
    abstract fun verseDao(): VerseDao
    abstract fun favoriteDao(): FavoriteDao

    companion object {
        @Volatile
        private var INSTANCE: BibleDatabase? = null

        fun getInstance(context: Context): BibleDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BibleDatabase::class.java,
                    "bible_database.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
