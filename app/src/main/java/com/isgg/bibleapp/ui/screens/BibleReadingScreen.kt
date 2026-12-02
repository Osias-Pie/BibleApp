package com.isgg.bibleapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.isgg.bibleapp.R
import com.isgg.bibleapp.model.Verse
import com.isgg.bibleapp.model.sampleVerses
import com.isgg.bibleapp.ui.components.VerseCard
import com.isgg.bibleapp.ui.theme.BibleAppTheme

/**
 * Écran complet : UI = f(State).
 * Reçoit la liste de versets et l'ensemble des favoris, génère une VerseCard par verset.
 * Ajouter un Verse à la liste suffit à l'afficher, sans toucher au code UI.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BibleReadingScreen(
    verses: List<Verse>,
    bookmarkedIds: Set<Int>,
    onBookmarkClick: (Verse) -> Unit,
    onShareClick: (Verse) -> Unit,
    onCopyClick: (Verse) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.screen_title)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items = verses, key = { it.id }) { verse ->
                VerseCard(
                    verse = verse,
                    isBookmarked = verse.id in bookmarkedIds,
                    onBookmarkClick = { onBookmarkClick(verse) },
                    onShareClick = { onShareClick(verse) },
                    onCopyClick = { onCopyClick(verse) }
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun BibleReadingScreenPreview() {
    BibleAppTheme {
        BibleReadingScreen(
            verses = sampleVerses,
            bookmarkedIds = setOf(1),
            onBookmarkClick = {},
            onShareClick = {},
            onCopyClick = {}
        )
    }
}
