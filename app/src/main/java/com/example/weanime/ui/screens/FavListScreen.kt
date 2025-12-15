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
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.weanime.ui.theme.TextSecondary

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
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF1F5),
                        Color.White
                    )
                )
            )
            .systemBarsPadding()
    ) {

        if (favoriteList.isEmpty()) {
            // Estado vacío más integrado
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 120.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "No hay favoritos todavía",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Marca animes con el corazón 💗",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    top = 88.dp,
                    start = 20.dp,
                    end = 20.dp,
                    bottom = 24.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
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

        // Header superior (misma posición que en la lista principal)
        WeAnimeWideHeader(
            title = "Favoritos",
            onInfoClick = {},
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(horizontal = 20.dp)
                .padding(top = 12.dp)
        )
    }
}

