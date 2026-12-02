package com.isgg.bibleapp.model

import androidx.annotation.StringRes
import com.isgg.bibleapp.R

/**
 * Modèle simple d'un verset.
 * Les champs sont des identifiants de ressources (R.string.*) :
 * aucun texte n'est codé en dur, la résolution se fait dans l'UI via stringResource().
 */
data class Verse(
    val id: Int,
    @StringRes val bookRes: Int,
    @StringRes val referenceRes: Int,
    @StringRes val textRes: Int,
    @StringRes val translationRes: Int
)

/** Liste des versets affichés par l'écran. Ajouter un Verse ici suffit à l'afficher. */
val sampleVerses: List<Verse> = listOf(
    Verse(1, R.string.verse_jer_7_7_book, R.string.verse_jer_7_7_ref, R.string.verse_jer_7_7_text, R.string.translation_lsg),
    Verse(2, R.string.verse_jn_3_16_book, R.string.verse_jn_3_16_ref, R.string.verse_jn_3_16_text, R.string.translation_lsg),
    Verse(3, R.string.verse_ps_23_1_book, R.string.verse_ps_23_1_ref, R.string.verse_ps_23_1_text, R.string.translation_lsg),
    Verse(4, R.string.verse_ph_4_13_book, R.string.verse_ph_4_13_ref, R.string.verse_ph_4_13_text, R.string.translation_lsg),
    Verse(5, R.string.verse_jer_29_11_book, R.string.verse_jer_29_11_ref, R.string.verse_jer_29_11_text, R.string.translation_lsg),
    Verse(6, R.string.verse_pr_3_5_book, R.string.verse_pr_3_5_ref, R.string.verse_pr_3_5_text, R.string.translation_lsg)
)
