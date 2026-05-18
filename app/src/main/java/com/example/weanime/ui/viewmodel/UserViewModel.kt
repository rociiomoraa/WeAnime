package com.example.weanime.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weanime.datastore.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel(
    private val userPreferences: UserPreferences
) : ViewModel() {

    val username: StateFlow<String> = userPreferences.username
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")

    val theme: StateFlow<String> = userPreferences.theme
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "system")

    fun saveUsername(name: String) {
        viewModelScope.launch {
            userPreferences.saveUsername(name)
        }
    }

    fun saveTheme(theme: String) {
        viewModelScope.launch {
            userPreferences.saveTheme(theme)
        }
    }

    fun logout() {
        viewModelScope.launch {
            userPreferences.clearUsername()
        }
    }
}