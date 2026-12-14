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
import androidx.compose.ui.unit.dp
import com.isgg.bibleapp.model.DisplayVerse
import com.isgg.bibleapp.ui.atoms.VerseBodyText
import com.isgg.bibleapp.ui.molecules.VerseActionsRow
import com.isgg.bibleapp.ui.molecules.VerseHeaderMolecule

/**
 * Composant réutilisable pour UN verset dynamique de la Bible.
 */
@Composable
fun VerseCard(
    verse: DisplayVerse,
    onBookmarkClick: () -> Unit,
    onShareClick: () -> Unit,
    onCopyClick: () -> Unit,
    modifier: Modifier = Modifier,
    fontSizeSp: Float = 16f,
    translationLabel: String = "Bible Crampon 1923"
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 8.dp, top = 16.dp, bottom = 4.dp)) {
            VerseHeaderMolecule(
                book = verse.bookName,
                reference = "${verse.chapter}:${verse.verseNumber}",
                translation = translationLabel,
                modifier = Modifier.padding(end = 8.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            VerseBodyText(
                text = verse.text,
                fontSizeSp = fontSizeSp,
                modifier = Modifier.padding(end = 8.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(modifier = Modifier.padding(end = 8.dp))
            VerseActionsRow(
                isBookmarked = verse.isFavorite,
                onBookmarkClick = onBookmarkClick,
                onShareClick = onShareClick,
                onCopyClick = onCopyClick
            )
        }
    }
}
