package com.example.weanime.data.local.dao

import androidx.room.*
import com.example.weanime.data.local.entity.FavoriteAnime
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteAnimeDao {

    @Query("SELECT * FROM favorite_anime")
    fun getAllFavorites(): Flow<List<FavoriteAnime>>

    @Query("SELECT id FROM favorite_anime")
    fun getAllFavoriteIds(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(anime: FavoriteAnime): Long

    @Delete
    suspend fun delete(anime: FavoriteAnime)

    @Query("SELECT * FROM favorite_anime WHERE id = :id")
    suspend fun getById(id: Int): FavoriteAnime?
}