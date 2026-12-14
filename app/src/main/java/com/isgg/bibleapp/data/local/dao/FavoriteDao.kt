package com.isgg.bibleapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.isgg.bibleapp.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorites ORDER BY createdAt DESC")
    fun getAllFavorites(): Flow<List<FavoriteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE verseId = :verseId)")
    fun isFavorite(verseId: Int): Flow<Boolean>

    @Query("SELECT verseId FROM favorites")
    fun getAllFavoriteVerseIds(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE verseId = :verseId")
    suspend fun deleteFavoriteByVerseId(verseId: Int)

    @Delete
    suspend fun deleteFavorite(favorite: FavoriteEntity)
}
