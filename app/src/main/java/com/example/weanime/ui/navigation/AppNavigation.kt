package com.example.weanime.ui.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.weanime.ui.screens.*
import com.example.weanime.ui.viewmodel.AnimeViewModel
import com.example.weanime.ui.viewmodel.FavoriteViewModel
import com.example.weanime.ui.viewmodel.UserViewModel
import com.example.weanime.ui.viewmodel.ViewModelFactory

@Composable
fun AppNavigation(
    windowSizeClass: WindowSizeClass,
    factory: ViewModelFactory
) {
    val navController = rememberNavController()

    val animeViewModel: AnimeViewModel = viewModel(factory = factory)
    val favoriteViewModel: FavoriteViewModel = viewModel(factory = factory)
    val userViewModel: UserViewModel = viewModel(factory = factory)

    Scaffold(
        bottomBar = {
            BottomBar(navController = navController)
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = NavRoutes.ELEM_LIST,
            modifier = Modifier.padding(paddingValues)
        ) {

            composable(NavRoutes.ELEM_LIST) {
                ElemListScreen(
                    animeViewModel = animeViewModel,
                    onElemClick = { id ->
                        navController.navigate(NavRoutes.detailItem(id))
                    },
                    onInfoClick = {
                        navController.navigate(NavRoutes.ABOUT)
                    }
                )
            }

            composable(
                route = NavRoutes.DETAIL_ITEM,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                DetailItemScreen(
                    animeId = id,
                    animeViewModel = animeViewModel
                )
            }

            composable(NavRoutes.FAVORITES) {
                FavListScreen(
                    favoriteViewModel = favoriteViewModel,
                    onElemClick = { id ->
                        navController.navigate(NavRoutes.detailFav(id))
                    }
                )
            }

            composable(
                route = NavRoutes.DETAIL_FAV,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                DetailFavScreen(
                    animeId = id,
                    favoriteViewModel = favoriteViewModel,
                    userViewModel = userViewModel
                )
            }

            composable(NavRoutes.PROFILE) {
                ProfileScreen(
                    userViewModel = userViewModel
                )
            }

            composable(NavRoutes.ABOUT) {
                AboutScreen(
                    onEmailClick = {
                        val intent = Intent(
                            Intent.ACTION_SENDTO,
                            Uri.parse("mailto:weanime@support.com")
                        )
                        navController.context.startActivity(intent)
                    }
                )
            }
        }
    }
}