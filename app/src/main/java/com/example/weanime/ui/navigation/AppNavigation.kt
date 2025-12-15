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
                            selectedElem = elem
                            navController.navigate(NavRoutes.DETAIL_ITEM)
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
                        }
                    )
                }
            }

            /* ───────────────────── DETALLE ITEM ───────────────────── */

            composable(NavRoutes.DETAIL_ITEM) {
                selectedElem?.let { elem ->
                    DetailItemScreen(
                        elem = elem,
                        onFavoriteChange = { isFav ->
                            elemList = elemList.map {
                                if (it.id == elem.id)
                                    it.copy(isFavorite = isFav)
                                else it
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
                        selectedElem = elem
                        navController.navigate(NavRoutes.DETAIL_FAV)
                    },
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

            composable(NavRoutes.DETAIL_FAV) {
                selectedElem?.let { elem ->
                    DetailFavScreen(elem = elem)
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
                        val intent = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("mailto:")
                            putExtra(Intent.EXTRA_EMAIL, arrayOf("weanime@support.com"))
                            putExtra(
                                Intent.EXTRA_SUBJECT,
                                "Información sobre la aplicación WeAnime"
                            )
                        }
                        navController.context.startActivity(intent)
                    }
                )
            }

        }
    }
}
