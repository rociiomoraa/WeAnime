package com.example.weanime.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.weanime.data.model.Comment
import com.example.weanime.data.model.Elem
import com.example.weanime.data.model.MockData

@Composable
fun DetailFavScreen(
    elem: Elem
) {
    var comments by remember {
        mutableStateOf(MockData.commentsByElem[elem.id] ?: emptyList())
    }

    var isWriting by remember { mutableStateOf(false) }
    var newCommentText by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {

        // CAPA PARA DETECTAR TOQUE FUERA
        if (isWriting) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) {
                        if (newCommentText.isBlank()) {
                            isWriting = false
                        }
                    }
            )
        }

        // CONTENIDO PRINCIPAL
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                text = elem.title,
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = elem.description,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Comentarios",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(comments) { comment ->
                    CommentItem(comment)
                }
            }
        }

        // TEXTFIELD ANIMADO (INDEPENDIENTE DEL FAB)
        AnimatedVisibility(
            visible = isWriting,
            enter = slideInHorizontally(
                initialOffsetX = { it / 2 },
                animationSpec = tween(250)
            ) + fadeIn(),
            exit = slideOutHorizontally(
                targetOffsetX = { it / 2 },
                animationSpec = tween(200)
            ) + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(
                    end = 88.dp, // espacio exacto para el FAB
                    bottom = 24.dp
                )
        ) {
            Row(
                modifier = Modifier
                    .height(52.dp)
                    .fillMaxWidth(0.95f)
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(26.dp)
                    )
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextField(
                    value = newCommentText,
                    onValueChange = { newCommentText = it },
                    placeholder = { Text("Escribe un comentario…") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
            }
        }

        FloatingActionButton(
            onClick = {
                if (isWriting && newCommentText.isNotBlank()) {
                    comments = comments + Comment(
                        id = comments.size + 1,
                        author = "Usuario",
                        message = newCommentText
                    )
                    newCommentText = ""
                    isWriting = false
                } else {
                    isWriting = true
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
                .size(56.dp)
        ) {
            Icon(
                imageVector = if (isWriting) Icons.Default.Send else Icons.Default.Add,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
private fun CommentItem(comment: Comment) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = comment.author,
                style = MaterialTheme.typography.labelLarge
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = comment.message,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
