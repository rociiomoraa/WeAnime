package com.example.weanime.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_anime")
data class FavoriteAnime(
    @PrimaryKey val id: Int,
    val title: String,
    val synopsis: String?,
    val score: Double?,
    val episodes: Int?,
    val status: String?,
    val imageUrl: String?,
    val genres: String?
)