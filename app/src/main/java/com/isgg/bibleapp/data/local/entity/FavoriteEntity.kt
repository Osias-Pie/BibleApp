package com.isgg.bibleapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val verseId: Int,
    val bookId: Int,
    val chapter: Int,
    val verseNumber: Int,
    val bookName: String,
    val verseText: String,
    val createdAt: Long = System.currentTimeMillis()
)
