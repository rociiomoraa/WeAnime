package com.example.weanime.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.weanime.data.model.Elem
import com.example.weanime.ui.components.FavoriteButton

@Composable
fun DetailItemScreen(
    elem: Elem,
    onFavoriteChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var isFavorite by remember { mutableStateOf(elem.isFavorite) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Imagen principal
        Image(
            painter = painterResource(id = elem.imageRes),
            contentDescription = elem.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Título + favorito
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = elem.title,
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.weight(1f)
            )

            FavoriteButton(
                isFavorite = isFavorite,
                onClick = {
                    isFavorite = !isFavorite
                    onFavoriteChange(isFavorite)
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Descripción
        Text(
            text = elem.description,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
