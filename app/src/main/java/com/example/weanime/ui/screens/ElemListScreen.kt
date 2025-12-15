package com.example.weanime.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.weanime.data.model.Elem
import com.example.weanime.ui.components.ElemCard
import com.example.weanime.ui.components.WeAnimeWideHeader

@Composable
fun ElemListScreen(
    elemList: List<Elem>,
    onElemClick: (Elem) -> Unit,
    onToggleFavorite: (Elem) -> Unit,
    onInfoClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF1F5), // rosa MUY claro
                        Color.White
                    )
                )
            )
            .systemBarsPadding()
    ) {

        // Lista principal
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = 88.dp,   // más aire arriba
                start = 20.dp,
                end = 20.dp,
                bottom = 96.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp) // separación entre cards
        ) {
            items(elemList) { elem ->
                ElemCard(
                    title = elem.title,
                    description = elem.description,
                    imageRes = elem.imageRes,
                    isFavorite = elem.isFavorite,
                    onCardClick = { onElemClick(elem) },
                    onFavoriteClick = { onToggleFavorite(elem) }
                )
            }
        }

        // Header flotante
        val context = LocalContext.current

        WeAnimeWideHeader(
            title = "WeAnime",
            onInfoClick = {
                context.startActivity(
                    Intent(context, AboutActivity::class.java)
                )
            },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(horizontal = 20.dp)
                .padding(top = 12.dp)
        )
    }
}
