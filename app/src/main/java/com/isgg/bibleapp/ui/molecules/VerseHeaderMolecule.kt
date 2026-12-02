package com.isgg.bibleapp.ui.molecules

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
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
 * Molecule : en-tête du verset.
 * Row [ Column(livre + traduction) prend weight(1f) | Spacer | badge référence ]
 * Le weight(1f) pousse le badge à droite et évite qu'un nom de livre long chevauche le badge.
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
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            VerseBookTitle(text = book)
            Spacer(modifier = Modifier.height(2.dp))
            VerseTranslationLabel(text = translation)
        }
        Spacer(modifier = Modifier.width(12.dp))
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
            translation = stringResource(R.string.translation_lsg)
        )
    }
}
