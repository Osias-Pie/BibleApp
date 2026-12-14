package com.isgg.bibleapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.isgg.bibleapp.data.local.entity.BookEntity
import com.isgg.bibleapp.data.preferences.UserPreferencesRepository
import com.isgg.bibleapp.data.repository.BibleRepository
import com.isgg.bibleapp.model.DisplayVerse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

sealed interface ReaderUiState {
    object Loading : ReaderUiState
    data class Success(
        val currentBook: BookEntity,
        val currentChapter: Int,
        val totalChapters: Int,
        val verses: List<DisplayVerse>,
        val fontSizeSp: Float = 16f
    ) : ReaderUiState
}

class ReaderViewModel(
    private val repository: BibleRepository,
    private val preferencesRepository: UserPreferencesRepository,
    initialBookId: Int,
    initialChapter: Int
) : ViewModel() {

    private val _uiState = MutableStateFlow<ReaderUiState>(ReaderUiState.Loading)
    val uiState: StateFlow<ReaderUiState> = _uiState.asStateFlow()

    private var currentBookId: Int = initialBookId
    private var currentChapter: Int = initialChapter
    private var fontSizeSp: Float = 16f

    init {
        viewModelScope.launch {
            preferencesRepository.fontSizeSp.collect { size ->
                fontSizeSp = size
                loadCurrentChapter()
            }
        }
        loadCurrentChapter()
    }

    fun loadChapter(bookId: Int, chapter: Int) {
        currentBookId = bookId
        currentChapter = chapter
        loadCurrentChapter()
        viewModelScope.launch {
            preferencesRepository.saveLastPosition(bookId, chapter)
        }
    }

    fun nextChapter() {
        viewModelScope.launch {
            val book = repository.getBookById(currentBookId) ?: return@launch
            if (currentChapter < book.chapterCount) {
                loadChapter(currentBookId, currentChapter + 1)
            } else {
                val nextBookId = currentBookId + 1
                val nextBook = repository.getBookById(nextBookId)
                if (nextBook != null) {
                    loadChapter(nextBookId, 1)
                }
            }
        }
    }

    fun previousChapter() {
        viewModelScope.launch {
            if (currentChapter > 1) {
                loadChapter(currentBookId, currentChapter - 1)
            } else {
                val prevBookId = currentBookId - 1
                val prevBook = repository.getBookById(prevBookId)
                if (prevBook != null) {
                    loadChapter(prevBookId, prevBook.chapterCount)
                }
            }
        }
    }

    fun increaseFontSize() {
        val newSize = (fontSizeSp + 2f).coerceAtMost(32f)
        fontSizeSp = newSize
        viewModelScope.launch {
            preferencesRepository.saveFontSize(newSize)
        }
    }

    fun decreaseFontSize() {
        val newSize = (fontSizeSp - 2f).coerceAtLeast(12f)
        fontSizeSp = newSize
        viewModelScope.launch {
            preferencesRepository.saveFontSize(newSize)
        }
    }

    fun toggleFavorite(verse: DisplayVerse) {
        viewModelScope.launch {
            val book = repository.getBookById(verse.bookId) ?: return@launch
            val verseEntity = com.isgg.bibleapp.data.local.entity.VerseEntity(
                id = verse.id,
                bookId = verse.bookId,
                chapter = verse.chapter,
                verseNumber = verse.verseNumber,
                text = verse.text
            )
            repository.toggleFavorite(verseEntity, book.name, verse.isFavorite)
        }
    }

    private fun loadCurrentChapter() {
        viewModelScope.launch {
            val book = repository.getBookById(currentBookId) ?: return@launch

            combine(
                repository.getVersesForChapter(currentBookId, currentChapter),
                repository.getAllFavoriteVerseIds()
            ) { verses, favIds ->
                val favSet = favIds.toSet()
                verses.map { v ->
                    DisplayVerse(
                        id = v.id,
                        bookId = v.bookId,
                        bookName = book.name,
                        chapter = v.chapter,
                        verseNumber = v.verseNumber,
                        text = v.text,
                        isFavorite = v.id in favSet
                    )
                }
            }.collect { displayVerses ->
                _uiState.value = ReaderUiState.Success(
                    currentBook = book,
                    currentChapter = currentChapter,
                    totalChapters = book.chapterCount,
                    verses = displayVerses,
                    fontSizeSp = fontSizeSp
                )
            }
        }
    }

    class Factory(
        private val repository: BibleRepository,
        private val preferencesRepository: UserPreferencesRepository,
        private val initialBookId: Int,
        private val initialChapter: Int
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ReaderViewModel(repository, preferencesRepository, initialBookId, initialChapter) as T
        }
    }
}
