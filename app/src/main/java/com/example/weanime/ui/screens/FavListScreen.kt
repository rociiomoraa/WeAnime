package com.example.weanime.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.weanime.data.local.entity.FavoriteAnime
import com.example.weanime.ui.components.FavoriteAnimeCard
import com.example.weanime.ui.viewmodel.FavoriteViewModel
import com.example.weanime.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavListScreen(
    favoriteViewModel: FavoriteViewModel,
    onElemClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val favorites by favoriteViewModel.favorites.collectAsStateWithLifecycle()

    var showDialog by remember { mutableStateOf(false) }
    var animeToDelete by remember { mutableStateOf<FavoriteAnime?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Mis Favoritos",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->

        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "💗",
                        style = MaterialTheme.typography.displayMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No hay favoritos todavía",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Marca animes con el corazón para guardarlos",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(
                    horizontal = 16.dp,
                    vertical = 8.dp
                ),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(favorites) { anime ->
                    FavoriteAnimeCard(
                        anime = anime,
                        onCardClick = { onElemClick(anime.id) },
                        onDeleteClick = {
                            animeToDelete = anime
                            showDialog = true
                        }
                    )
                }
            }
        }
    }

    if (showDialog && animeToDelete != null) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
                animeToDelete = null
            },
            shape = RoundedCornerShape(24.dp),
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
                Text(
                    text = "Quitar de favoritos",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            },
            text = {
                Text(
                    text = "¿Quieres quitar \"${animeToDelete!!.title}\" de tus favoritos?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        favoriteViewModel.deleteFavorite(animeToDelete!!)
                        showDialog = false
                        animeToDelete = null
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Quitar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        animeToDelete = null
                    }
                ) {
                    Text(
                        text = "Cancelar",
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        )
    }
}