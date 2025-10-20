package com.example.videogamesapp.ui.theme.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.videogamesapp.ViewModels.VideogamesViewModel
import com.example.videogamesapp.ddl.models.DTOs.PlatformDTO
import com.example.videogamesapp.ddl.models.DTOs.VideogameDetailsDTO

@Composable
fun VideogameDetailsScreen(
    id: String,
    viewModel: VideogamesViewModel,
    navController: NavController
) {
    LaunchedEffect(id) {
        viewModel.loadVideogameById(id)
    }

    val isLoading: Boolean by viewModel.isLoading.collectAsStateWithLifecycle()
    val videogame: VideogameDetailsDTO? by viewModel.selectedGame.collectAsStateWithLifecycle()

    VideogameDetails(videogame, isLoading, navController)
}

@Composable
fun VideogameDetails(
    videogame: VideogameDetailsDTO?,
    isLoading: Boolean,
    navController: NavController
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        if (isLoading) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        } else {
            if (videogame != null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    Button(
                        onClick = { navController.navigate("home") },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary,
                            contentColor = MaterialTheme.colorScheme.onSecondary
                        )
                    ) {
                        Text(text = "Volver al inicio")
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Imagen principal
                    Image(
                        painter = rememberAsyncImagePainter(videogame.backgroundImage ?: ""),
                        contentDescription = "Imagen de ${videogame.name}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Nombre
                    Text(
                        text = videogame.name ?: "Nombre no disponible",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Info general
                    InfoRow(label = "Lanzamiento", value = videogame.released ?: "N/A")
                    InfoRow(label = "Rating", value = "${videogame.rating ?: "N/A"} ⭐")
                    InfoRow(label = "Metacritic", value = videogame.metacritic?.toString() ?: "N/A")
                    InfoRow(label = "ESRB", value = videogame.esrbRating ?: "N/A")
                    InfoRow(label = "Tiempo de juego", value = "${videogame.playtime ?: 0}h")

                    Spacer(modifier = Modifier.height(16.dp))

                    // Plataformas
                    Text(
                        text = "Plataformas",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    PlatformRow(videogame.platforms)

                    Spacer(modifier = Modifier.height(16.dp))

                    // Descripción
                    Text(
                        text = videogame.description?.replace(Regex("<.*?>"), "") ?: "Sin descripción",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Justify
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Website
                    videogame.website?.let { url ->
                        Button(
                            onClick = { /* abrir en navegador */ },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Text(text = "Visitar sitio oficial")
                        }
                    }
                }
            } else {
                Text(
                    text = "No se pudo cargar la información del juego.",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = "${label}:",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
fun PlatformRow(platforms: ArrayList<PlatformDTO>?) {
    if (platforms.isNullOrEmpty()) {
        Text(
            text = "Sin plataformas disponibles",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.error
        )
    } else {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(platforms) { platform ->
                Box(
                    modifier = Modifier
                        .background(
                            MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = platform.name ?: "Desconocido",
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }
}
