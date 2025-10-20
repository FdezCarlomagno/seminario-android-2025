package com.example.videogamesapp.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.videogamesapp.ViewModels.FiltersViewModel
import com.example.videogamesapp.ViewModels.VideogamesViewModel
import com.example.videogamesapp.ddl.models.DTOs.GenreDTO
import com.example.videogamesapp.ddl.models.DTOs.PlatformDTO
import com.example.videogamesapp.utils.FiltrosDeOrdenamiento
import com.example.videogamesapp.utils.OrderSelection
import com.google.accompanist.flowlayout.FlowRow

@Composable
fun FilterScreen(
    filtersViewModel: FiltersViewModel,
    navController: NavController,
    videogamesViewModel: VideogamesViewModel,
    page: String,
    page_size: String,
) {
    val filters = filtersViewModel.filters.collectAsStateWithLifecycle().value
    val genres = filtersViewModel.genres.collectAsStateWithLifecycle().value
    val platforms = filtersViewModel.platforms.collectAsStateWithLifecycle().value
    val selectedPlatforms = filtersViewModel.selectedPlatforms.collectAsStateWithLifecycle().value
    val selectedGenres = filtersViewModel.selectedGenres.collectAsStateWithLifecycle().value
    val isLoading = filtersViewModel.isLoading.collectAsStateWithLifecycle().value

    LaunchedEffect(Unit) {
        filtersViewModel.loadGenres()
        filtersViewModel.loadPlatforms()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.primary
            )
        } else {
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
                ) { Text("Volver") }

                Spacer(modifier = Modifier.height(12.dp))

                AppliedFiltersSection(
                    selectedGenres = selectedGenres,
                    selectedPlatforms = selectedPlatforms,
                    order = filters.order
                )

                Spacer(modifier = Modifier.height(16.dp))

                GenreFilterSection(
                    genres = genres,
                    selectedGenres = selectedGenres,
                    onToggle = { filtersViewModel.toggleGenre(it) }
                )

                Spacer(modifier = Modifier.height(16.dp))

                PlatformFilterSection(
                    platforms = platforms,
                    selectedPlatforms = selectedPlatforms,
                    onToggle = { filtersViewModel.togglePlatform(it) }
                )

                Spacer(modifier = Modifier.height(16.dp))

                OrderFilterSection(
                    currentOrder = filters.order,
                    onSelect = { sort, isDescending ->
                        filtersViewModel.setFilter(
                            platform = filters.platform,
                            genre = filters.genre,
                            order = OrderSelection(sort, isDescending)
                        )
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row {
                    Button(
                        onClick = {
                            videogamesViewModel.loadVideogames(page, page_size, filtersViewModel.filters.value)
                            navController.navigate("home")
                        },
                        enabled = !filters.isEmpty(),
                        modifier = Modifier.padding(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text("Aplicar")
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Button(
                        onClick = {
                            filtersViewModel.clearFilter()
                            videogamesViewModel.retry()
                        },
                        enabled = !filters.isEmpty(),
                        modifier = Modifier.padding(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error,
                            contentColor = MaterialTheme.colorScheme.onError
                        )
                    ) {
                        Text("Borrar filtros")
                    }
                }
            }
        }
    }
}

@Composable
fun AppliedFiltersSection(
    selectedGenres: List<GenreDTO>,
    selectedPlatforms: List<PlatformDTO>,
    order: OrderSelection?
) {
    Text(
        text = "Filtros aplicados",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )

    Spacer(modifier = Modifier.height(8.dp))

    if (selectedGenres.isEmpty() && selectedPlatforms.isEmpty() && order?.sort == null) {
        Text(
            text = "Ninguno",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
        )
    } else {
        FlowRow(
            mainAxisSpacing = 8.dp,
            crossAxisSpacing = 8.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            selectedGenres.forEach { genre ->
                FilterChip(text = genre.name ?: "", color = MaterialTheme.colorScheme.primary)
            }
            selectedPlatforms.forEach { platform ->
                FilterChip(text = platform.name ?: "", color = MaterialTheme.colorScheme.secondary)
            }
            order?.sort?.let {
                val directionArrow = if (order.isDescending) "↓" else "↑"
                FilterChip(text = "Orden: ${it.displayName} $directionArrow", color = MaterialTheme.colorScheme.tertiary)
            }
        }
    }
}


@Composable
fun FilterChip(text: String, color: androidx.compose.ui.graphics.Color) {
    Box(
        modifier = Modifier
            .background(color.copy(alpha = 0.1f), shape = RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            color = color,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun GenreFilterSection(
    genres: List<GenreDTO>,
    selectedGenres: List<GenreDTO>,
    onToggle: (GenreDTO) -> Unit
) {
    Text(
        text = "Género:",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onBackground
    )
    Spacer(modifier = Modifier.height(8.dp))
    FlowRow(
        mainAxisSpacing = 8.dp,
        crossAxisSpacing = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        genres.forEach { genre ->
            val isSelected = selectedGenres.any { it.id == genre.id }
            Box(
                modifier = Modifier
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clickable { onToggle(genre) }
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text(
                    text = genre.name ?: "",
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun PlatformFilterSection(
    platforms: List<PlatformDTO>,
    selectedPlatforms: List<PlatformDTO>,
    onToggle: (PlatformDTO) -> Unit
) {
    Text(
        text = "Plataforma:",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onBackground
    )
    Spacer(modifier = Modifier.height(8.dp))
    FlowRow(
        mainAxisSpacing = 8.dp,
        crossAxisSpacing = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        platforms.forEach { platform ->
            val isSelected = selectedPlatforms.any { it.id == platform.id }
            Box(
                modifier = Modifier
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clickable { onToggle(platform) }
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text(
                    text = platform.name ?: "",
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun OrderFilterSection(
    currentOrder: OrderSelection?,
    onSelect: (FiltrosDeOrdenamiento, Boolean) -> Unit
) {
    Text(
        text = "Ordenar por:",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onBackground
    )
    Spacer(modifier = Modifier.height(8.dp))
    FlowRow(
        mainAxisSpacing = 8.dp,
        crossAxisSpacing = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        FiltrosDeOrdenamiento.values().forEach { sortOption ->
            val isSelected = currentOrder?.sort == sortOption
            Box(
                modifier = Modifier
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clickable {
                        val newDirection =
                            if (isSelected) !currentOrder!!.isDescending else true
                        onSelect(sortOption, newDirection)
                    }
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = sortOption.displayName,
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (isSelected) {
                        Text(
                            text = if (currentOrder!!.isDescending) " ↓" else " ↑",
                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

