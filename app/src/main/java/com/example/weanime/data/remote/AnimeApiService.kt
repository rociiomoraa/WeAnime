package com.example.weanime.data.remote

import com.example.weanime.data.remote.dto.AnimeDetailResponse
import com.example.weanime.data.remote.dto.AnimeListResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AnimeApiService {

    @GET("top/anime")
    suspend fun getTopAnime(
        @Query("page")  page: Int  = 1,
        @Query("limit") limit: Int = 25
    ): AnimeListResponse

    @GET("anime/{id}")
    suspend fun getAnimeById(
        @Path("id") id: Int
    ): AnimeDetailResponse

    @GET("anime")
    suspend fun searchAnime(
        @Query("q")     query: String,
        @Query("page")  page: Int  = 1,
        @Query("limit") limit: Int = 25
    ): AnimeListResponse
}
