package com.example.weanime.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
) {
    object Home : BottomNavItem(
        route = NavRoutes.ELEM_LIST,
        icon = Icons.Filled.Home,
        label = "Inicio"
    )

    object Favorites : BottomNavItem(
        route = NavRoutes.FAVORITES,
        icon = Icons.Filled.Favorite,
        label = "Favoritos"
    )

    object Profile : BottomNavItem(
        route = NavRoutes.PROFILE,
        icon = Icons.Filled.Person,
        label = "Perfil"
    )
}
