package com.example.weanime.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.weanime.R
import com.example.weanime.data.model.Comment
import com.example.weanime.data.model.Elem
import com.example.weanime.data.model.MockData
import com.example.weanime.ui.theme.TextSecondary

@Composable
fun DetailFavScreen(
    elem: Elem
) {
    var comments by remember {
        mutableStateOf(MockData.commentsByElem[elem.id] ?: emptyList())
    }

    var isWriting by remember { mutableStateOf(false) }
    var newCommentText by remember { mutableStateOf("") }
    val defaultAuthor = stringResource(R.string.comment_author)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFFF1F5),
                        Color.White
                    )
                )
            )
            .padding(16.dp)
    ) {

        /* ───────── CAPA PARA CERRAR INPUT ───────── */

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

        /* ───────── CONTENEDOR PRINCIPAL ───────── */

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 8.dp)
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                /* ───────── CARD ANIME ───────── */

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column {

                        Image(
                            painter = painterResource(id = elem.imageRes),
                            contentDescription = stringResource(elem.titleRes),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp),
                            contentScale = ContentScale.Crop
                        )

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = stringResource(elem.titleRes),
                                style = MaterialTheme.typography.titleLarge
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = stringResource(elem.descriptionRes),
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                /* ───────── SECCIÓN COMENTARIOS ───────── */

                Text(
                    text = stringResource(R.string.comments_title),
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(
                    contentPadding = PaddingValues(
                        top = 4.dp,
                        bottom = 16.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(comments) { comment ->
                        CommentItem(comment)
                    }
                }
            }
        }

        /* ───────── INPUT ANIMADO ───────── */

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
                .padding(end = 88.dp, bottom = 24.dp)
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
                    placeholder = {
                        Text(stringResource(R.string.comment_placeholder))
                    },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
            }
        }

        /* ───────── FAB ───────── */

        FloatingActionButton(
            onClick = {
                if (isWriting && newCommentText.isNotBlank()) {
                    comments = comments + Comment(
                        id = comments.size + 1,
                        author = defaultAuthor,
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
        ) {
            Icon(
                imageVector = if (isWriting) Icons.Default.Send else Icons.Default.Add,
                contentDescription = null
            )
        }
    }
}

/* ───────── COMENTARIO ───────── */

@Composable
fun CommentItem(comment: Comment) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFAFC)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {

            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = comment.author,
                    style = MaterialTheme.typography.labelLarge
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = comment.message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }
    }
}
