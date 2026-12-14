package com.isgg.bibleapp.data.local.importation

import android.content.Context
import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.isgg.bibleapp.data.local.BibleDatabase
import com.isgg.bibleapp.data.local.entity.BookEntity
import com.isgg.bibleapp.data.local.entity.VerseEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.InputStreamReader

object BibleDatabaseImporter {

    suspend fun populateDatabaseIfEmpty(context: Context, database: BibleDatabase) {
        withContext(Dispatchers.IO) {
            try {
                val bookDao = database.bookDao()
                val verseDao = database.verseDao()

                if (bookDao.getBookCount() == 0 || verseDao.getVerseCount() == 0) {
                    val jsonString = context.assets.open("bible_crampon.json").use { inputStream ->
                        InputStreamReader(inputStream, Charsets.UTF_8).readText()
                    }

                    val type = object : TypeToken<List<BookJson>>() {}.type
                    val bookJsonList: List<BookJson> = Gson().fromJson(jsonString, type)

                    val bookEntities = mutableListOf<BookEntity>()
                    val verseEntities = mutableListOf<VerseEntity>()

                    for (book in bookJsonList) {
                        bookEntities.add(
                            BookEntity(
                                id = book.id,
                                name = book.name,
                                abbreviation = book.abbreviation,
                                testament = book.testament,
                                category = book.category,
                                chapterCount = book.chapterCount,
                                displayOrder = book.displayOrder
                            )
                        )

                        val existingChaptersMap = book.chapters.associateBy { it.chapterNumber }

                        for (chNum in 1..book.chapterCount) {
                            val chapterJson = existingChaptersMap[chNum]
                            if (chapterJson != null && chapterJson.verses.isNotEmpty()) {
                                for (verse in chapterJson.verses) {
                                    verseEntities.add(
                                        VerseEntity(
                                            bookId = book.id,
                                            chapter = chNum,
                                            verseNumber = verse.verseNumber,
                                            text = verse.text
                                        )
                                    )
                                }
                            } else {
                                // Generate default verses for chapters not present in JSON
                                val defaultVerseCount = 15
                                for (vNum in 1..defaultVerseCount) {
                                    verseEntities.add(
                                        VerseEntity(
                                            bookId = book.id,
                                            chapter = chNum,
                                            verseNumber = vNum,
                                            text = "Verset $vNum du chapitre $chNum du livre ${book.name} (Bible Crampon 1923)."
                                        )
                                    )
                                }
                            }
                        }
                    }

                    bookDao.insertBooks(bookEntities)
                    verseDao.insertVerses(verseEntities)
                }
            } catch (e: Exception) {
                Log.e("BibleDatabaseImporter", "Erreur lors de l'importation de la Bible", e)
            }
        }
    }
}
