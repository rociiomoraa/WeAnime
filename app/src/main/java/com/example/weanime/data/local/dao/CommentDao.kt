package com.example.weanime.data.local.dao

import androidx.room.*
import com.example.weanime.data.local.entity.Comment
import kotlinx.coroutines.flow.Flow

@Dao
interface CommentDao {

    @Query("SELECT * FROM comments WHERE animeId = :animeId ORDER BY timestamp ASC")
    fun getCommentsByAnime(animeId: Int): Flow<List<Comment>>

    @Insert
    suspend fun insert(comment: Comment)
}