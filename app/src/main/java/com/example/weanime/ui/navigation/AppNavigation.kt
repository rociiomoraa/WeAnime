package com.example.weanime.ui.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.example.weanime.data.model.Elem
import com.example.weanime.data.model.MockData
import com.example.weanime.ui.screens.*
import androidx.navigation.NavType
import androidx.navigation.navArgument


@Composable
fun AppNavigation(
    windowSizeClass: WindowSizeClass
) {

    val navController = rememberNavController()

    val isExpanded =
        windowSizeClass.widthSizeClass != WindowWidthSizeClass.Compact

    var elemList by remember { mutableStateOf(MockData.elemList) }
    var selectedElem by remember { mutableStateOf<Elem?>(null) }
    var isLoggedIn by remember { mutableStateOf(false) }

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

            /* ───────────────────── LISTA DE ELEMENTOS ───────────────────── */

            composable(NavRoutes.ELEM_LIST) {

                if (isExpanded) {
                    // TABLET / EXPANDED
                    Row(modifier = Modifier.fillMaxSize()) {

                        ElemListScreen(
                            elemList = elemList,
                            onElemClick = { elem ->
                                selectedElem = elem
                            },
                            onToggleFavorite = { elem ->
                                elemList = elemList.map {
                                    if (it.id == elem.id)
                                        it.copy(isFavorite = !it.isFavorite)
                                    else it
                                }
                            },
                            onInfoClick = {
                                navController.navigate(NavRoutes.ABOUT)
                            },
                            modifier = Modifier.weight(1f)
                        )

                        if (selectedElem != null) {
                            DetailItemScreen(
                                elem = selectedElem!!,
                                onFavoriteChange = { isFav ->
                                    elemList = elemList.map {
                                        if (it.id == selectedElem!!.id)
                                            it.copy(isFavorite = isFav)
                                        else it
                                    }
                                },
                                modifier = Modifier.weight(1f)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Selecciona un anime")
                            }
                        }
                    }

                } else {
                    // MÓVIL / COMPACT
                    ElemListScreen(
                        elemList = elemList,
                        onElemClick = { elem ->
                            navController.navigate("detail_item/${elem.title}")
                        }
                        ,
                        onToggleFavorite = { elem ->
                            elemList = elemList.map {
                                if (it.id == elem.id)
                                    it.copy(isFavorite = !it.isFavorite)
                                else it
                            }
                        },
                        onInfoClick = {
                            navController.navigate(NavRoutes.ABOUT)
                        }
                    )
                }
            }

            /* ───────────────────── DETALLE ITEM ───────────────────── */

            composable(
                route = NavRoutes.DETAIL_ITEM,
                arguments = listOf(navArgument("name") { type = NavType.StringType })
            ) { backStackEntry ->

                val name = backStackEntry.arguments?.getString("name")

                val elem = MockData.elemList.find {
                    it.title == name
                }

                elem?.let {
                    DetailItemScreen(
                        elem = it,
                        onFavoriteChange = { isFav ->
                            elemList = elemList.map { e ->
                                if (e.id == it.id)
                                    e.copy(isFavorite = isFav)
                                else e
                            }
                        }
                    )
                }
            }

            /* ───────────────────── FAVORITOS ───────────────────── */

            composable(NavRoutes.FAVORITES) {
                FavListScreen(
                    favoriteList = elemList.filter { it.isFavorite },
                    onElemClick = { elem ->
                        navController.navigate("detail_fav/${elem.title}")
                    }
                    ,
                    onRemoveFavorite = { elem ->
                        elemList = elemList.map {
                            if (it.id == elem.id)
                                it.copy(isFavorite = false)
                            else it
                        }
                    }
                )
            }

            /* ───────────────────── DETALLE FAVORITO ───────────────────── */

            composable(
                route = NavRoutes.DETAIL_FAV,
                arguments = listOf(navArgument("name") { type = NavType.StringType })
            ) { backStackEntry ->

                val name = backStackEntry.arguments?.getString("name")

                val elem = MockData.elemList.find {
                    it.title == name
                }

                elem?.let {
                    DetailFavScreen(elem = it)
                }
            }

            /* ───────────────────── PERFIL ───────────────────── */

            composable(NavRoutes.PROFILE) {
                ProfileScreen(
                    isLoggedIn = isLoggedIn,
                    onLoginToggle = {
                        isLoggedIn = !isLoggedIn
                    }
                )
            }

            /* ───────────────────── ABOUT ───────────────────── */

            composable(NavRoutes.ABOUT) {
                AboutScreen(
                    onEmailClick = {
                        val intent = Intent(
                            Intent.ACTION_SENDTO,
                            Uri.parse("mailto:weanime@support.com")
                        )
                        intent.putExtra(
                            Intent.EXTRA_SUBJECT,
                            "Información sobre la aplicación WeAnime"
                        )
                        navController.context.startActivity(intent)
                    }
                )
            }

        }
    }
}
