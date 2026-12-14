package com.isgg.bibleapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val abbreviation: String,
    val testament: String, // "OT" ou "NT"
    val category: String, // "Pentateuque", "Livres historiques", "Livres sapientiaux", "Prophètes", "Évangiles", "Actes", "Épîtres", "Apocalypse"
    val chapterCount: Int,
    val displayOrder: Int
)
