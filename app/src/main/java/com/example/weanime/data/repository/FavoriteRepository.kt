package com.example.weanime.data.repository

import com.example.weanime.data.local.dao.CommentDao
import com.example.weanime.data.local.dao.FavoriteAnimeDao
import com.example.weanime.data.local.entity.Comment
import com.example.weanime.data.local.entity.FavoriteAnime
import kotlinx.coroutines.flow.Flow

class FavoriteRepository(
    private val favoriteAnimeDao: FavoriteAnimeDao,
    private val commentDao: CommentDao
) {

    fun getAllFavorites(): Flow<List<FavoriteAnime>> =
        favoriteAnimeDao.getAllFavorites()

    fun getAllFavoriteIds(): Flow<List<Int>> =
        favoriteAnimeDao.getAllFavoriteIds()

    suspend fun insert(anime: FavoriteAnime): Long =
        favoriteAnimeDao.insert(anime)

    suspend fun delete(anime: FavoriteAnime) =
        favoriteAnimeDao.delete(anime)

    suspend fun getById(id: Int): FavoriteAnime? =
        favoriteAnimeDao.getById(id)

    fun getCommentsByAnime(animeId: Int): Flow<List<Comment>> =
        commentDao.getCommentsByAnime(animeId)

    suspend fun insertComment(comment: Comment) =
        commentDao.insert(comment)
}