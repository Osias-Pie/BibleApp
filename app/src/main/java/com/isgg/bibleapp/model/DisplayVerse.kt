package com.isgg.bibleapp.model

data class DisplayVerse(
    val id: Int,
    val bookId: Int,
    val bookName: String,
    val chapter: Int,
    val verseNumber: Int,
    val text: String,
    val isFavorite: Boolean = false
)
