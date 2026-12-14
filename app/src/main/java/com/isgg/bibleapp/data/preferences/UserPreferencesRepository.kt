package com.isgg.bibleapp.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class UserPreferencesRepository(private val context: Context) {

    private object PreferencesKeys {
        val LAST_BOOK_ID = intPreferencesKey("last_book_id")
        val LAST_CHAPTER = intPreferencesKey("last_chapter")
        val FONT_SIZE_SP = floatPreferencesKey("font_size_sp")
    }

    val lastBookId: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[PreferencesKeys.LAST_BOOK_ID] ?: 1
    }

    val lastChapter: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[PreferencesKeys.LAST_CHAPTER] ?: 1
    }

    val fontSizeSp: Flow<Float> = context.dataStore.data.map { preferences ->
        preferences[PreferencesKeys.FONT_SIZE_SP] ?: 16f
    }

    suspend fun saveLastPosition(bookId: Int, chapter: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.LAST_BOOK_ID] = bookId
            preferences[PreferencesKeys.LAST_CHAPTER] = chapter
        }
    }

    suspend fun saveFontSize(fontSizeSp: Float) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.FONT_SIZE_SP] = fontSizeSp
        }
    }
}
