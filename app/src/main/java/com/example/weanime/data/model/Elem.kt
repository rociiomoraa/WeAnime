package com.example.weanime.data.model

import androidx.annotation.StringRes

data class Elem(
    val id: Int,
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int,
    val imageRes: Int,
    val isFavorite: Boolean = false
)
