package com.isgg.bibleapp.ui.molecules

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.isgg.bibleapp.R
import com.isgg.bibleapp.ui.atoms.VerseBookTitle
import com.isgg.bibleapp.ui.atoms.VerseReferenceBadge
import com.isgg.bibleapp.ui.atoms.VerseTranslationLabel
import com.isgg.bibleapp.ui.theme.BibleAppTheme

/**
 * Molécule : en-tête d'un verset.
 * Colonne (livre + traduction) avec weight(1f), badge de référence à droite.
 */
@Composable
fun VerseHeaderMolecule(
    book: String,
    reference: String,
    translation: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            VerseBookTitle(text = book)
            VerseTranslationLabel(
                text = translation,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
        VerseReferenceBadge(text = reference)
    }
}

@Preview(showBackground = true)
@Composable
private fun VerseHeaderMoleculePreview() {
    BibleAppTheme {
        VerseHeaderMolecule(
            book = stringResource(R.string.verse_jer_7_7_book),
            reference = stringResource(R.string.verse_jer_7_7_ref),
            translation = stringResource(R.string.translation_lsg),
            modifier = Modifier.padding(16.dp)
        )
    }
}