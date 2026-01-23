package com.example.weanime.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.weanime.R
import com.example.weanime.data.model.Elem
import com.example.weanime.ui.components.ElemCard
import com.example.weanime.ui.components.WeAnimeWideHeader
import com.example.weanime.ui.theme.TextSecondary

@Composable
fun FavListScreen(
    favoriteList: List<Elem>,
    onElemClick: (Elem) -> Unit,
    onRemoveFavorite: (Elem) -> Unit,
    modifier: Modifier = Modifier
) {

    /* ───────── ESTADO DIÁLOGO ───────── */

    var showRemoveDialog by remember { mutableStateOf(false) }
    var elemToRemove by remember { mutableStateOf<Elem?>(null) }
    val context = LocalContext.current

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

        /* ───────── CONTENIDO ───────── */

        if (favoriteList.isEmpty()) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 120.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.no_favorites),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.mark_favorites),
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
                        title = stringResource(elem.titleRes),
                        description = stringResource(elem.descriptionRes),
                        imageRes = elem.imageRes,
                        isFavorite = true,
                        onCardClick = { onElemClick(elem) },
                        onFavoriteClick = {
                            elemToRemove = elem
                            showRemoveDialog = true
                        }
                    )

                }
            }
        }

        /* ───────── HEADER ───────── */

        WeAnimeWideHeader(
            title = stringResource(R.string.title_favorites),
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

        /* ───────── ALERT DIALOG ───────── */

        if (showRemoveDialog && elemToRemove != null) {
            AlertDialog(
                onDismissRequest = {
                    showRemoveDialog = false
                    elemToRemove = null
                },
                shape = RoundedCornerShape(24.dp),
                containerColor = MaterialTheme.colorScheme.surface,
                title = {
                    Text(
                        text = stringResource(R.string.remove_favorite_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                text = {
                    Text(
                        text = stringResource(
                            R.string.remove_favorite_text,
                            stringResource(elemToRemove!!.titleRes)
                        )
                        ,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            onRemoveFavorite(elemToRemove!!)
                            showRemoveDialog = false
                            elemToRemove = null
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(stringResource(R.string.remove))
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showRemoveDialog = false
                            elemToRemove = null
                        }
                    ) {
                        Text(
                            text = stringResource(R.string.cancel),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }
    }
}
