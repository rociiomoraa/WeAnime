package com.example.weanime.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.weanime.data.repository.AnimeRepository
import com.example.weanime.data.repository.FavoriteRepository
import com.example.weanime.datastore.UserPreferences

class ViewModelFactory(
    private val animeRepository: AnimeRepository,
    private val favoriteRepository: FavoriteRepository,
    private val userPreferences: UserPreferences
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AnimeViewModel::class.java) ->
                AnimeViewModel(animeRepository, favoriteRepository) as T
            modelClass.isAssignableFrom(FavoriteViewModel::class.java) ->
                FavoriteViewModel(favoriteRepository) as T
            modelClass.isAssignableFrom(UserViewModel::class.java) ->
                UserViewModel(userPreferences) as T
            else -> throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
        }
    }
}