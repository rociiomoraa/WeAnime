package com.example.weanime.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.weanime.data.model.Elem
import com.example.weanime.data.model.MockData
import com.example.weanime.ui.components.ElemCard
import com.example.weanime.ui.components.WeAnimeWideHeader
import androidx.compose.ui.platform.LocalContext
import com.example.weanime.ui.screens.AboutActivity


@Composable
fun ElemListScreen(
    elemList: List<Elem>,
    onElemClick: (Elem) -> Unit,
    onToggleFavorite: (Elem) -> Unit,
    onInfoClick: () -> Unit,
    modifier: Modifier = Modifier
)


 {

    Box(
        modifier = modifier.fillMaxSize()
    ) {

        // Lista principal
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = 95.dp,
                start = 16.dp,
                end = 16.dp,
                bottom = 16.dp
            )
        ) {
            items(elemList) { elem ->
                ElemCard(
                    title = elem.title,
                    description = elem.description,
                    imageRes = elem.imageRes,
                    isFavorite = elem.isFavorite,
                    onCardClick = { onElemClick(elem) },
                    onFavoriteClick = {
                        onToggleFavorite(elem)
                    }
                )
            }
        }

        // Header flotante ancho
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
                .padding(horizontal = 16.dp)
                .padding(top = 24.dp)
        )

    }
}
