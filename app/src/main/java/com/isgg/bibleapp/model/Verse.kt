package com.isgg.bibleapp.model

/**
 * Modèle de verset pour les aperçus et tests.
 */
data class Verse(
    val id: Int,
    val bookName: String,
    val reference: String,
    val text: String,
    val translation: String = "Bible Crampon 1923"
)

val sampleVerses: List<Verse> = listOf(
    Verse(1, "Jérémie", "7:7", "Et alors je vous laisserai habiter dans ce lieu, dans le pays que j'ai donné à vos pères, d'éternité en éternité."),
    Verse(2, "Jean", "3:16", "Car Dieu a tant aimé le monde qu'il a donné son Fils unique, afin que quiconque croit en lui ne périsse point, mais qu'il ait la vie éternelle."),
    Verse(3, "Psaumes", "23:1", "L'Éternel est mon berger : je ne manquerai de rien.")
)
