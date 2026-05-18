package com.example.weanime.data.repository

import com.example.weanime.data.remote.RetrofitInstance
import com.example.weanime.data.remote.dto.AnimeDto

data class AnimePageResult(
    val data: List<AnimeDto>,
    val hasNextPage: Boolean
)

class AnimeRepository {

    private val api = RetrofitInstance.api

    suspend fun getTopAnime(page: Int = 1): AnimePageResult {
        val response = api.getTopAnime(page = page, limit = 25)
        return AnimePageResult(
            data = response.data,
            hasNextPage = response.pagination?.hasNextPage ?: false
        )
    }

    suspend fun getAnimeById(id: Int): AnimeDto {
        return api.getAnimeById(id).data
    }

    suspend fun searchAnime(query: String, page: Int = 1): AnimePageResult {
        val response = api.searchAnime(query = query, page = page, limit = 25)
        return AnimePageResult(
            data = response.data,
            hasNextPage = response.pagination?.hasNextPage ?: false
        )
    }
}