package com.example.weanime.data.model

data class Elem(
    val id: Int,
    val title: String,
    val description: String,
    val imageRes: Int,
    val isFavorite: Boolean = false
)
