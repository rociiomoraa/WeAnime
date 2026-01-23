package com.example.weanime.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.weanime.R

sealed class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    @StringRes val labelRes: Int
) {
    object Home : BottomNavItem(
        route = NavRoutes.ELEM_LIST,
        icon = Icons.Filled.Home,
        labelRes = R.string.nav_home
    )

    object Favorites : BottomNavItem(
        route = NavRoutes.FAVORITES,
        icon = Icons.Filled.Favorite,
        labelRes = R.string.nav_favorites
    )

    object Profile : BottomNavItem(
        route = NavRoutes.PROFILE,
        icon = Icons.Filled.Person,
        labelRes = R.string.nav_profile
    )
}
