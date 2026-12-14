package com.isgg.bibleapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.isgg.bibleapp.data.repository.BibleRepository
import com.isgg.bibleapp.model.DisplayVerse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

sealed interface SearchUiState {
    object Idle : SearchUiState
    object Loading : SearchUiState
    data class Success(val results: List<DisplayVerse>, val query: String) : SearchUiState
}

class SearchViewModel(private val repository: BibleRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    fun search(query: String) {
        if (query.trim().length < 2) {
            _uiState.value = SearchUiState.Idle
            return
        }

        _uiState.value = SearchUiState.Loading

        viewModelScope.launch {
            combine(
                repository.searchVerses(query),
                repository.getAllFavoriteVerseIds()
            ) { verses, favIds ->
                val favSet = favIds.toSet()
                verses.map { v ->
                    val book = repository.getBookById(v.bookId)
                    DisplayVerse(
                        id = v.id,
                        bookId = v.bookId,
                        bookName = book?.name ?: "",
                        chapter = v.chapter,
                        verseNumber = v.verseNumber,
                        text = v.text,
                        isFavorite = v.id in favSet
                    )
                }
            }.collect { results ->
                _uiState.value = SearchUiState.Success(results = results, query = query)
            }
        }
    }

    fun toggleFavorite(verse: DisplayVerse) {
        viewModelScope.launch {
            val verseEntity = com.isgg.bibleapp.data.local.entity.VerseEntity(
                id = verse.id,
                bookId = verse.bookId,
                chapter = verse.chapter,
                verseNumber = verse.verseNumber,
                text = verse.text
            )
            repository.toggleFavorite(verseEntity, verse.bookName, verse.isFavorite)
        }
    }

    class Factory(private val repository: BibleRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SearchViewModel(repository) as T
        }
    }
}
