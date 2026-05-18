package com.example.weanime.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AnimeListResponse(
    @SerializedName("data")       val data: List<AnimeDto>,
    @SerializedName("pagination") val pagination: Pagination?
)

data class AnimeDetailResponse(
    @SerializedName("data") val data: AnimeDto
)

data class Pagination(
    @SerializedName("has_next_page") val hasNextPage: Boolean,
    @SerializedName("current_page")  val currentPage: Int
)

data class AnimeDto(
    @SerializedName("mal_id")       val id: Int,
    @SerializedName("title")        val title: String,
    @SerializedName("synopsis")     val synopsis: String?,
    @SerializedName("score")        val score: Double?,
    @SerializedName("rank")         val rank: Int?,
    @SerializedName("popularity")   val popularity: Int?,
    @SerializedName("episodes")     val episodes: Int?,
    @SerializedName("status")       val status: String?,
    @SerializedName("aired")        val aired: Aired?,
    @SerializedName("genres")       val genres: List<Genre>?,
    @SerializedName("images")       val images: Images?
)

data class Aired(
    @SerializedName("string") val string: String?
)

data class Genre(
    @SerializedName("name") val name: String
)

data class Images(
    @SerializedName("jpg") val jpg: ImageUrls?
)

data class ImageUrls(
    @SerializedName("image_url")       val imageUrl: String?,
    @SerializedName("large_image_url") val largeImageUrl: String?
)