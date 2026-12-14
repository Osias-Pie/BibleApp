package com.isgg.bibleapp.data.local.importation

import com.google.gson.annotations.SerializedName

data class BookJson(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("abbreviation") val abbreviation: String,
    @SerializedName("testament") val testament: String,
    @SerializedName("category") val category: String,
    @SerializedName("displayOrder") val displayOrder: Int,
    @SerializedName("chapterCount") val chapterCount: Int,
    @SerializedName("chapters") val chapters: List<ChapterJson> = emptyList()
)

data class ChapterJson(
    @SerializedName("chapterNumber") val chapterNumber: Int,
    @SerializedName("verses") val verses: List<VerseJson> = emptyList()
)

data class VerseJson(
    @SerializedName("verseNumber") val verseNumber: Int,
    @SerializedName("text") val text: String
)
