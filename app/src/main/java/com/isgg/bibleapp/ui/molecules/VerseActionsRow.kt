package com.isgg.bibleapp.ui.molecules

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.isgg.bibleapp.R
import com.isgg.bibleapp.ui.atoms.ActionIconAtom
import com.isgg.bibleapp.ui.theme.BibleAppTheme

/**
 * Molecule : barre d'actions STATELESS.
 * State DOWN : isBookmarked. Events UP : onBookmarkClick, onShareClick, onCopyClick.
 * Deux variantes de boutons Material 3 : IconButton (via ActionIconAtom) et TextButton.
 */
@Composable
fun VerseActionsRow(
    isBookmarked: Boolean,
    onBookmarkClick: () -> Unit,
    onShareClick: () -> Unit,
    onCopyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ActionIconAtom(
            icon = if (isBookmarked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
            contentDescription = stringResource(
                if (isBookmarked) R.string.action_unbookmark else R.string.action_bookmark
            ),
            onClick = onBookmarkClick,
            tint = if (isBookmarked) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
        ActionIconAtom(
            icon = Icons.Filled.Share,
            contentDescription = stringResource(R.string.action_share),
            onClick = onShareClick
        )
        Spacer(modifier = Modifier.weight(1f))
        TextButton(onClick = onCopyClick) {
            Text(text = stringResource(R.string.action_copy))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun VerseActionsRowPreview() {
    BibleAppTheme {
        VerseActionsRow(isBookmarked = false, onBookmarkClick = {}, onShareClick = {}, onCopyClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun VerseActionsRowBookmarkedPreview() {
    BibleAppTheme {
        VerseActionsRow(isBookmarked = true, onBookmarkClick = {}, onShareClick = {}, onCopyClick = {})
    }
}
