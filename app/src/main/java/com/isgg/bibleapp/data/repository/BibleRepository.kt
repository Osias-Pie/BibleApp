package com.isgg.bibleapp.data.repository

import com.isgg.bibleapp.data.local.dao.BookDao
import com.isgg.bibleapp.data.local.dao.FavoriteDao
import com.isgg.bibleapp.data.local.dao.VerseDao
import com.isgg.bibleapp.data.local.entity.BookEntity
import com.isgg.bibleapp.data.local.entity.FavoriteEntity
import com.isgg.bibleapp.data.local.entity.VerseEntity
import kotlinx.coroutines.flow.Flow

class BibleRepository(
    private val bookDao: BookDao,
    private val verseDao: VerseDao,
    private val favoriteDao: FavoriteDao
) {
    fun getAllBooks(): Flow<List<BookEntity>> = bookDao.getAllBooks()

    fun getBooksByTestament(testament: String): Flow<List<BookEntity>> = bookDao.getBooksByTestament(testament)

    suspend fun getBookById(id: Int): BookEntity? = bookDao.getBookById(id)

    fun getVersesForChapter(bookId: Int, chapter: Int): Flow<List<VerseEntity>> =
        verseDao.getVersesForChapter(bookId, chapter)

    fun searchVerses(query: String): Flow<List<VerseEntity>> = verseDao.searchVerses(query)

    fun getAllFavorites(): Flow<List<FavoriteEntity>> = favoriteDao.getAllFavorites()

    fun getAllFavoriteVerseIds(): Flow<List<Int>> = favoriteDao.getAllFavoriteVerseIds()

    suspend fun toggleFavorite(verse: VerseEntity, bookName: String, isCurrentlyFavorite: Boolean) {
        if (isCurrentlyFavorite) {
            favoriteDao.deleteFavoriteByVerseId(verse.id)
        } else {
            val favorite = FavoriteEntity(
                verseId = verse.id,
                bookId = verse.bookId,
                chapter = verse.chapter,
                verseNumber = verse.verseNumber,
                bookName = bookName,
                verseText = verse.text
            )
            favoriteDao.insertFavorite(favorite)
        }
    }

    suspend fun removeFavorite(verseId: Int) {
        favoriteDao.deleteFavoriteByVerseId(verseId)
    }
}
