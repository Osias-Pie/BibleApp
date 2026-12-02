package com.isgg.bibleapp.ui.atoms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.isgg.bibleapp.R
import com.isgg.bibleapp.ui.theme.BibleAppTheme

/** Atom 1 : badge de référence (ex. "7:7"). Ordre des Modifier : clip -> background -> padding. */
@Composable
fun VerseReferenceBadge(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

/** Atom 2 : nom du livre (ex. "Jérémie"). */
@Composable
fun VerseBookTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )
}

/** Atom 3 : libellé de la traduction (ex. "Louis Segond 1910"). */
@Composable
fun VerseTranslationLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

/** Atom 4 : corps du verset (typographie bodyLarge). */
@Composable
fun VerseBodyText(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface
    )
}

/** Atom 5 : icône d'action cliquable, avec contentDescription pour l'accessibilité. */
@Composable
fun ActionIconAtom(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Icon(imageVector = icon, contentDescription = contentDescription, tint = tint)
    }
}

// ---------- Previews ----------

@Preview(showBackground = true)
@Composable
private fun VerseReferenceBadgePreview() {
    BibleAppTheme { VerseReferenceBadge(text = stringResource(R.string.verse_jer_7_7_ref)) }
}

@Preview(showBackground = true)
@Composable
private fun VerseBookTitlePreview() {
    BibleAppTheme { VerseBookTitle(text = stringResource(R.string.verse_jer_7_7_book)) }
}

@Preview(showBackground = true)
@Composable
private fun VerseTranslationLabelPreview() {
    BibleAppTheme { VerseTranslationLabel(text = stringResource(R.string.translation_lsg)) }
}

@Preview(showBackground = true)
@Composable
private fun VerseBodyTextPreview() {
    BibleAppTheme { VerseBodyText(text = stringResource(R.string.verse_jer_7_7_text)) }
}

@Preview(showBackground = true)
@Composable
private fun ActionIconAtomPreview() {
    BibleAppTheme {
        ActionIconAtom(
            icon = Icons.Filled.Share,
            contentDescription = stringResource(R.string.action_share),
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ActionIconAtomBookmarkedPreview() {
    BibleAppTheme {
        ActionIconAtom(
            icon = Icons.Filled.Favorite,
            contentDescription = stringResource(R.string.action_unbookmark),
            onClick = {},
            tint = MaterialTheme.colorScheme.primary
        )
    }
}
