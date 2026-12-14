package com.isgg.bibleapp.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.isgg.bibleapp.model.DisplayVerse
import com.isgg.bibleapp.ui.components.VerseCard
import com.isgg.bibleapp.ui.viewmodel.ReaderUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BibleReadingScreen(
    uiState: ReaderUiState,
    onBackClick: () -> Unit,
    onNextChapter: () -> Unit,
    onPreviousChapter: () -> Unit,
    onIncreaseFontSize: () -> Unit,
    onDecreaseFontSize: () -> Unit,
    onToggleFavorite: (DisplayVerse) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    if (uiState is ReaderUiState.Success) {
                        Text(text = "${uiState.currentBook.name} ${uiState.currentChapter}")
                    } else {
                        Text(text = "Lecture")
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Retour"
                        )
                    }
                },
                actions = {
                    TextButton(onClick = onDecreaseFontSize) {
                        Text(text = "A-", color = MaterialTheme.colorScheme.onPrimary)
                    }
                    TextButton(onClick = onIncreaseFontSize) {
                        Text(text = "A+", color = MaterialTheme.colorScheme.onPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            if (uiState is ReaderUiState.Success) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onPreviousChapter) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Chapitre précédent"
                        )
                    }
                    Text(
                        text = "Chapitre ${uiState.currentChapter} sur ${uiState.totalChapters}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    IconButton(onClick = onNextChapter) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Chapitre suivant"
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (uiState) {
                is ReaderUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                is ReaderUiState.Success -> {
                    if (uiState.verses.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(text = "Chapitre en cours de chargement...")
                        }
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(items = uiState.verses, key = { it.id }) { verse ->
                                VerseCard(
                                    verse = verse,
                                    fontSizeSp = uiState.fontSizeSp,
                                    onBookmarkClick = { onToggleFavorite(verse) },
                                    onShareClick = { shareVerse(context, verse) },
                                    onCopyClick = { copyVerse(context, verse) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatVerse(verse: DisplayVerse): String =
    "${verse.text}\n${verse.bookName} ${verse.chapter}:${verse.verseNumber} (Bible Crampon 1923)"

private fun shareVerse(context: Context, verse: DisplayVerse) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, formatVerse(verse))
    }
    context.startActivity(Intent.createChooser(intent, "Partager le verset"))
}

private fun copyVerse(context: Context, verse: DisplayVerse) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText("Verset Biblique", formatVerse(verse)))
    Toast.makeText(context, "Verset copié !", Toast.LENGTH_SHORT).show()
}
