package com.isgg.bibleapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.isgg.bibleapp.data.local.BibleDatabase
import com.isgg.bibleapp.data.local.entity.BookEntity
import com.isgg.bibleapp.data.preferences.UserPreferencesRepository
import com.isgg.bibleapp.data.repository.BibleRepository
import com.isgg.bibleapp.ui.screens.BibleReadingScreen
import com.isgg.bibleapp.ui.screens.BookListScreen
import com.isgg.bibleapp.ui.screens.ChapterGridScreen
import com.isgg.bibleapp.ui.screens.FavoritesScreen
import com.isgg.bibleapp.ui.screens.SearchScreen
import com.isgg.bibleapp.ui.viewmodel.BookListViewModel
import com.isgg.bibleapp.ui.viewmodel.FavoritesViewModel
import com.isgg.bibleapp.ui.viewmodel.ReaderViewModel
import com.isgg.bibleapp.ui.viewmodel.SearchViewModel

object NavRoutes {
    const val BOOK_LIST = "book_list"
    const val CHAPTER_GRID = "chapter_grid/{bookId}"
    const val READER = "reader/{bookId}/{chapter}"
    const val SEARCH = "search"
    const val FAVORITES = "favorites"

    fun chapterGrid(bookId: Int) = "chapter_grid/$bookId"
    fun reader(bookId: Int, chapter: Int) = "reader/$bookId/$chapter"
}

@Composable
fun AppNavigation() {
    val context = LocalContext.current
    val database = remember { BibleDatabase.getInstance(context) }
    val repository = remember { BibleRepository(database.bookDao(), database.verseDao(), database.favoriteDao()) }
    val preferencesRepository = remember { UserPreferencesRepository(context) }

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.BOOK_LIST
    ) {
        composable(NavRoutes.BOOK_LIST) {
            val viewModel: BookListViewModel = viewModel(factory = BookListViewModel.Factory(repository))
            val uiState by viewModel.uiState.collectAsState()

            BookListScreen(
                uiState = uiState,
                onTestamentSelected = { viewModel.selectTestament(it) },
                onSearchQueryChange = { viewModel.onSearchQueryChange(it) },
                onBookClick = { book ->
                    navController.navigate(NavRoutes.chapterGrid(book.id))
                },
                onSearchClick = {
                    navController.navigate(NavRoutes.SEARCH)
                },
                onFavoritesClick = {
                    navController.navigate(NavRoutes.FAVORITES)
                }
            )
        }

        composable(
            route = NavRoutes.CHAPTER_GRID,
            arguments = listOf(navArgument("bookId") { type = NavType.IntType })
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getInt("bookId") ?: 1
            var selectedBook by remember { mutableStateOf<BookEntity?>(null) }

            LaunchedEffect(bookId) {
                selectedBook = repository.getBookById(bookId)
            }

            ChapterGridScreen(
                book = selectedBook,
                onBackClick = { navController.popBackStack() },
                onChapterClick = { chapter ->
                    navController.navigate(NavRoutes.reader(bookId, chapter))
                }
            )
        }

        composable(
            route = NavRoutes.READER,
            arguments = listOf(
                navArgument("bookId") { type = NavType.IntType },
                navArgument("chapter") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getInt("bookId") ?: 1
            val chapter = backStackEntry.arguments?.getInt("chapter") ?: 1

            val viewModel: ReaderViewModel = viewModel(
                key = "reader_${bookId}_$chapter",
                factory = ReaderViewModel.Factory(repository, preferencesRepository, bookId, chapter)
            )
            val uiState by viewModel.uiState.collectAsState()

            BibleReadingScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() },
                onNextChapter = { viewModel.nextChapter() },
                onPreviousChapter = { viewModel.previousChapter() },
                onIncreaseFontSize = { viewModel.increaseFontSize() },
                onDecreaseFontSize = { viewModel.decreaseFontSize() },
                onToggleFavorite = { viewModel.toggleFavorite(it) }
            )
        }

        composable(NavRoutes.SEARCH) {
            val viewModel: SearchViewModel = viewModel(factory = SearchViewModel.Factory(repository))
            val uiState by viewModel.uiState.collectAsState()

            SearchScreen(
                uiState = uiState,
                onSearchQuery = { viewModel.search(it) },
                onBackClick = { navController.popBackStack() },
                onToggleFavorite = { viewModel.toggleFavorite(it) }
            )
        }

        composable(NavRoutes.FAVORITES) {
            val viewModel: FavoritesViewModel = viewModel(factory = FavoritesViewModel.Factory(repository))
            val uiState by viewModel.uiState.collectAsState()

            FavoritesScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() },
                onRemoveFavorite = { viewModel.removeFavorite(it) }
            )
        }
    }
}
