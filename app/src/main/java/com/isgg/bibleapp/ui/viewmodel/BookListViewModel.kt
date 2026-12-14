package com.isgg.bibleapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.isgg.bibleapp.data.local.entity.BookEntity
import com.isgg.bibleapp.data.repository.BibleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

sealed interface BooksUiState {
    object Loading : BooksUiState
    data class Success(
        val books: List<BookEntity>,
        val selectedTestament: String = "ALL", // "ALL", "OT", "NT"
        val searchQuery: String = ""
    ) : BooksUiState
}

class BookListViewModel(private val repository: BibleRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<BooksUiState>(BooksUiState.Loading)
    val uiState: StateFlow<BooksUiState> = _uiState.asStateFlow()

    private var allBooksList: List<BookEntity> = emptyList()
    private var currentTestament: String = "ALL"
    private var currentSearchQuery: String = ""

    init {
        loadBooks()
    }

    private fun loadBooks() {
        viewModelScope.launch {
            repository.getAllBooks().collectLatest { books ->
                allBooksList = books
                updateUiState()
            }
        }
    }

    fun selectTestament(testament: String) {
        currentTestament = testament
        updateUiState()
    }

    fun onSearchQueryChange(query: String) {
        currentSearchQuery = query
        updateUiState()
    }

    private fun updateUiState() {
        val filtered = allBooksList.filter { book ->
            val matchesTestament = when (currentTestament) {
                "OT" -> book.testament == "OT"
                "NT" -> book.testament == "NT"
                else -> true
            }
            val matchesQuery = currentSearchQuery.isBlank() ||
                    book.name.contains(currentSearchQuery, ignoreCase = true) ||
                    book.abbreviation.contains(currentSearchQuery, ignoreCase = true) ||
                    book.category.contains(currentSearchQuery, ignoreCase = true)

            matchesTestament && matchesQuery
        }

        _uiState.value = BooksUiState.Success(
            books = filtered,
            selectedTestament = currentTestament,
            searchQuery = currentSearchQuery
        )
    }

    class Factory(private val repository: BibleRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return BookListViewModel(repository) as T
        }
    }
}
