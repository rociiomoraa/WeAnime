package com.example.weanime.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weanime.data.model.Elem
import com.example.weanime.ui.components.ElemCard
import com.example.weanime.ui.components.WeAnimeWideHeader

@Composable
fun FavListScreen(
    favoriteList: List<Elem>,
    onElemClick: (Elem) -> Unit,
    onRemoveFavorite: (Elem) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
    ) {

        if (favoriteList.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay elementos en favoritos",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    top = 95.dp,
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 16.dp
                )
            ) {
                items(favoriteList) { elem ->
                    ElemCard(
                        title = elem.title,
                        description = elem.description,
                        imageRes = elem.imageRes,
                        isFavorite = true,
                        onCardClick = { onElemClick(elem) },
                        onFavoriteClick = { onRemoveFavorite(elem) }
                    )
                }
            }
        }

        // Header coherente con el resto de la app
        WeAnimeWideHeader(
            title = "Favoritos",
            onInfoClick = {},
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 24.dp
                )
        )
    }
}
