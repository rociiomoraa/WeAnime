package com.example.weanime.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.weanime.data.model.Elem
import com.example.weanime.ui.components.ElemCard
import com.example.weanime.ui.components.WeAnimeWideHeader
import com.example.weanime.ui.theme.TextSecondary
import com.example.weanime.R

@Composable
fun ElemListScreen(
    elemList: List<Elem>,
    onElemClick: (Elem) -> Unit,
    onToggleFavorite: (Elem) -> Unit,
    onInfoClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    /* ───────── ESTADO BÚSQUEDA ───────── */

    var searchText by remember { mutableStateOf("") }

    val filteredList = elemList.filter { elem ->
        stringResource(elem.titleRes).contains(searchText, ignoreCase = true) ||
                stringResource(elem.descriptionRes).contains(searchText, ignoreCase = true)
    }

    /* ───────── CONTENEDOR PRINCIPAL ───────── */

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

        /* ───────── LISTA ───────── */

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = 140.dp,
                start = 20.dp,
                end = 20.dp,
                bottom = 96.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredList) { elem ->
                ElemCard(
                    title = stringResource(elem.titleRes),
                    description = stringResource(elem.descriptionRes),
                    imageRes = elem.imageRes,
                    isFavorite = elem.isFavorite,
                    onCardClick = { onElemClick(elem) },
                    onFavoriteClick = { onToggleFavorite(elem) }
                )
            }
        }

        /* ───────── HEADER + SEARCH ───────── */

        val context = LocalContext.current

        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(horizontal = 20.dp)
                .padding(top = 12.dp)
        ) {

            WeAnimeWideHeader(
                title = stringResource(R.string.app_name),
                onInfoClick = {
                    context.startActivity(
                        Intent(context, AboutActivity::class.java)
                    )
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_anime),
                        color = TextSecondary
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = TextSecondary
                    )
                },
                singleLine = true,
                shape = MaterialTheme.shapes.large,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                    unfocusedIndicatorColor = MaterialTheme.colorScheme.surfaceVariant
                )
            )
        }
    }
}
