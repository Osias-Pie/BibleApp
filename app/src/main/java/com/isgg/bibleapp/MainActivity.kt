package com.isgg.bibleapp

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.isgg.bibleapp.model.Verse
import com.isgg.bibleapp.model.sampleVerses
import com.isgg.bibleapp.ui.screens.BibleReadingScreen
import com.isgg.bibleapp.ui.theme.BibleAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BibleAppTheme {
                // L'état vit ici (en haut) : il DESCEND vers l'écran, les événements REMONTENT ici (UDF).
                var bookmarkedIds by remember { mutableStateOf(setOf<Int>()) }

                BibleReadingScreen(
                    verses = sampleVerses,
                    bookmarkedIds = bookmarkedIds,
                    onBookmarkClick = { verse ->
                        val wasBookmarked = verse.id in bookmarkedIds
                        bookmarkedIds = if (wasBookmarked) bookmarkedIds - verse.id else bookmarkedIds + verse.id
                        toast(if (wasBookmarked) R.string.toast_unbookmarked else R.string.toast_bookmarked)
                    },
                    onShareClick = { verse -> shareVerse(verse) },
                    onCopyClick = { verse -> copyVerse(verse) }
                )
            }
        }
    }

    private fun formatVerse(verse: Verse): String =
        "${getString(verse.textRes)}\n${getString(verse.bookRes)} ${getString(verse.referenceRes)} (${getString(verse.translationRes)})"

    private fun shareVerse(verse: Verse) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, formatVerse(verse))
        }
        startActivity(Intent.createChooser(intent, getString(R.string.share_chooser_title)))
    }

    private fun copyVerse(verse: Verse) {
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(getString(R.string.clipboard_label), formatVerse(verse)))
        toast(R.string.toast_copied)
    }

    private fun toast(resId: Int) {
        Toast.makeText(this, getString(resId), Toast.LENGTH_SHORT).show()
    }
}
