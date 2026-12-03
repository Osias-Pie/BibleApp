package com.isgg.bibleapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.isgg.bibleapp.model.Verse
import com.isgg.bibleapp.model.sampleVerses
import com.isgg.bibleapp.ui.atoms.VerseBodyText
import com.isgg.bibleapp.ui.molecules.VerseActionsRow
import com.isgg.bibleapp.ui.molecules.VerseHeaderMolecule
import com.isgg.bibleapp.ui.theme.BibleAppTheme

/**
 * Composant réutilisable : une carte Material 3 pour UN verset.
 * Stateless : reçoit le verset + isBookmarked, remonte les événements par lambdas.
 */
@Composable
fun VerseCard(
    verse: Verse,
    isBookmarked: Boolean,
    onBookmarkClick: () -> Unit,
    onShareClick: () -> Unit,
    onCopyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 8.dp, top = 16.dp, bottom = 4.dp)) {
            VerseHeaderMolecule(
                book = stringResource(verse.bookRes),
                reference = stringResource(verse.referenceRes),
                translation = stringResource(verse.translationRes),
                modifier = Modifier.padding(end = 8.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            VerseBodyText(
                text = stringResource(verse.textRes),
                modifier = Modifier.padding(end = 8.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(modifier = Modifier.padding(end = 8.dp))
            VerseActionsRow(
                isBookmarked = isBookmarked,
                onBookmarkClick = onBookmarkClick,
                onShareClick = onShareClick,
                onCopyClick = onCopyClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun VerseCardPreview() {
    BibleAppTheme {
        VerseCard(
            verse = sampleVerses.first(),
            isBookmarked = false,
            onBookmarkClick = {},
            onShareClick = {},
            onCopyClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun VerseCardBookmarkedPreview() {
    BibleAppTheme {
        VerseCard(
            verse = sampleVerses.first(),
            isBookmarked = true,
            onBookmarkClick = {},
            onShareClick = {},
            onCopyClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
