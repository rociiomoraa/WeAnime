package com.example.weanime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weanime.data.local.AppDatabase
import com.example.weanime.data.repository.AnimeRepository
import com.example.weanime.data.repository.FavoriteRepository
import com.example.weanime.datastore.UserPreferences
import com.example.weanime.ui.navigation.AppNavigation
import com.example.weanime.ui.theme.WeAnimeTheme
import com.example.weanime.ui.viewmodel.UserViewModel
import com.example.weanime.ui.viewmodel.ViewModelFactory
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.getInstance(this)
        val favoriteRepository = FavoriteRepository(
            db.favoriteAnimeDao(),
            db.commentDao()
        )
        val animeRepository = AnimeRepository()
        val userPreferences = UserPreferences(this)
        val factory = ViewModelFactory(animeRepository, favoriteRepository, userPreferences)

        setContent {
            val userViewModel: UserViewModel = viewModel(factory = factory)
            val theme by userViewModel.theme.collectAsStateWithLifecycle()

            val darkTheme = when (theme) {
                "dark"  -> true
                "light" -> false
                else    -> null
            }

            WeAnimeTheme(useDarkTheme = darkTheme ?: false) {
                val windowSizeClass = calculateWindowSizeClass(this)
                AppNavigation(
                    windowSizeClass = windowSizeClass,
                    factory = factory
                )
            }
        }
    }
}