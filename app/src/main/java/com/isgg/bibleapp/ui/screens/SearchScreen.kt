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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.isgg.bibleapp.model.DisplayVerse
import com.isgg.bibleapp.ui.components.VerseCard
import com.isgg.bibleapp.ui.viewmodel.SearchUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    uiState: SearchUiState,
    onSearchQuery: (String) -> Unit,
    onBackClick: () -> Unit,
    onToggleFavorite: (DisplayVerse) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var textQuery by remember { mutableStateOf("") }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "Rechercher dans la Bible") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Retour"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            OutlinedTextField(
                value = textQuery,
                onValueChange = {
                    textQuery = it
                    onSearchQuery(it)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Tapez un mot ou une phrase (ex: lumière, berger)...") },
                singleLine = true
            )

            when (uiState) {
                is SearchUiState.Idle -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = "Entrez un mot-clé pour lancer la recherche.")
                    }
                }

                is SearchUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                is SearchUiState.Success -> {
                    if (uiState.results.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(text = "Aucun verset trouvé pour \"${uiState.query}\".")
                        }
                    } else {
                        Text(
                            text = "${uiState.results.size} verset(s) trouvé(s) :",
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                        )
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(items = uiState.results, key = { it.id }) { verse ->
                                VerseCard(
                                    verse = verse,
                                    onBookmarkClick = { onToggleFavorite(verse) },
                                    onShareClick = {
                                        shareVerse(context, verse)
                                    },
                                    onCopyClick = {
                                        copyVerse(context, verse)
                                    }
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
