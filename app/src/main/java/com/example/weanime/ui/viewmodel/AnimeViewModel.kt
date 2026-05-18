package com.example.weanime.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weanime.data.remote.dto.AnimeDto
import com.example.weanime.data.repository.AnimeRepository
import com.example.weanime.data.repository.FavoriteRepository
import com.example.weanime.data.local.entity.FavoriteAnime
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class AnimeViewModel(
    private val animeRepository: AnimeRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    private val _animeList = MutableStateFlow<List<AnimeDto>>(emptyList())
    val animeList: StateFlow<List<AnimeDto>> = _animeList

    private val _selectedAnime = MutableStateFlow<AnimeDto?>(null)
    val selectedAnime: StateFlow<AnimeDto?> = _selectedAnime

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _isLoadingMore = MutableStateFlow(false)
    val isLoadingMore: StateFlow<Boolean> = _isLoadingMore

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching

    private var currentPage = 1
    private var hasNextPage = true
    private var currentSearchPage = 1
    private var hasNextSearchPage = true

    val favoriteIds: StateFlow<List<Int>> = favoriteRepository
        .getAllFavoriteIds()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadTopAnime()
        observeSearchQuery()
    }

    private fun observeSearchQuery() {
        viewModelScope.launch {
            _searchQuery
                .debounce(600)
                .distinctUntilChanged()
                .collect { query ->
                    if (query.isBlank()) {
                        _isSearching.value = false
                        loadTopAnime()
                    } else {
                        _isSearching.value = true
                        searchAnime(query)
                    }
                }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    private fun searchAnime(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            currentSearchPage = 1
            hasNextSearchPage = true
            try {
                val result = animeRepository.searchAnime(query = query, page = 1)
                _animeList.value = result.data
                hasNextSearchPage = result.hasNextPage
            } catch (e: Exception) {
                _errorMessage.value = "Error al buscar"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadMoreAnime() {
        if (_isLoadingMore.value) return
        if (_isSearching.value) {
            if (!hasNextSearchPage) return
            viewModelScope.launch {
                _isLoadingMore.value = true
                try {
                    currentSearchPage++
                    val result = animeRepository.searchAnime(
                        query = _searchQuery.value,
                        page = currentSearchPage
                    )
                    _animeList.value = _animeList.value + result.data
                    hasNextSearchPage = result.hasNextPage
                } catch (e: Exception) {
                    currentSearchPage--
                } finally {
                    _isLoadingMore.value = false
                }
            }
        } else {
            if (!hasNextPage) return
            viewModelScope.launch {
                _isLoadingMore.value = true
                try {
                    currentPage++
                    val result = animeRepository.getTopAnime(page = currentPage)
                    _animeList.value = _animeList.value + result.data
                    hasNextPage = result.hasNextPage
                } catch (e: Exception) {
                    currentPage--
                } finally {
                    _isLoadingMore.value = false
                }
            }
        }
    }

    fun loadTopAnime() {
        if (_isLoading.value) return
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            currentPage = 1
            hasNextPage = true
            try {
                val result = animeRepository.getTopAnime(page = 1)
                _animeList.value = result.data
                hasNextPage = result.hasNextPage
            } catch (e: Exception) {
                _errorMessage.value = "Error al cargar los datos"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadAnimeById(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _selectedAnime.value = animeRepository.getAnimeById(id)
            } catch (e: Exception) {
                _errorMessage.value = "Error al cargar el detalle"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun saveFavorite(anime: AnimeDto, onAlreadySaved: () -> Unit) {
        viewModelScope.launch {
            val entity = FavoriteAnime(
                id       = anime.id,
                title    = anime.title,
                synopsis = anime.synopsis,
                score    = anime.score,
                episodes = anime.episodes,
                status   = anime.status,
                imageUrl = anime.images?.jpg?.imageUrl,
                genres   = anime.genres?.joinToString(", ") { it.name }
            )
            val result = favoriteRepository.insert(entity)
            if (result == -1L) {
                onAlreadySaved()
            }
        }
    }
}