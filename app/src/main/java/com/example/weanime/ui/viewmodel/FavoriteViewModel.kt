package com.example.weanime.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weanime.data.local.entity.Comment
import com.example.weanime.data.local.entity.FavoriteAnime
import com.example.weanime.data.repository.FavoriteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    val favorites: StateFlow<List<FavoriteAnime>> = favoriteRepository
        .getAllFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedFavorite = MutableStateFlow<FavoriteAnime?>(null)
    val selectedFavorite: StateFlow<FavoriteAnime?> = _selectedFavorite

    fun loadFavoriteById(id: Int) {
        viewModelScope.launch {
            _selectedFavorite.value = favoriteRepository.getById(id)
        }
    }

    fun deleteFavorite(anime: FavoriteAnime) {
        viewModelScope.launch {
            favoriteRepository.delete(anime)
        }
    }

    fun getCommentsByAnime(animeId: Int): StateFlow<List<Comment>> =
        favoriteRepository.getCommentsByAnime(animeId)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addComment(animeId: Int, author: String, message: String) {
        viewModelScope.launch {
            favoriteRepository.insertComment(
                Comment(
                    animeId   = animeId,
                    author    = author,
                    message   = message
                )
            )
        }
    }
}