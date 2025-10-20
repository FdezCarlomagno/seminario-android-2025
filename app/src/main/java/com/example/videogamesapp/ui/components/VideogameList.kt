package com.example.videogamesapp.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.videogamesapp.ViewModels.FiltersViewModel
import com.example.videogamesapp.ViewModels.VideogamesViewModel
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.ui.platform.LocalConfiguration
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun VideogameList(
    videogamesViewModel: VideogamesViewModel,
    page: String,
    pageSize: String,
    navController: NavController,
    filtersViewModel: FiltersViewModel
) {
    val videogames by videogamesViewModel.videogames.collectAsStateWithLifecycle()
    val isLoading by videogamesViewModel.isLoading.collectAsStateWithLifecycle()
    val filters by filtersViewModel.filters.collectAsStateWithLifecycle()
    val selectedGenres by filtersViewModel.selectedGenres.collectAsStateWithLifecycle()
    val selectedPlatforms by filtersViewModel.selectedPlatforms.collectAsStateWithLifecycle()
    val errorMessage by videogamesViewModel.errorMessage.collectAsStateWithLifecycle()

    val focusManager = LocalFocusManager.current

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE

    val listState = rememberLazyListState()
    val gridState = rememberLazyGridState()

    LaunchedEffect(isLandscape) {
        if (isLandscape) {
            snapshotFlow { gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
                .collectLatest { lastVisibleIndex ->
                    if (lastVisibleIndex != null && lastVisibleIndex >= videogames.lastIndex - 5 && !isLoading) {
                        videogamesViewModel.loadNextPage()
                    }
                }
        } else {
            snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
                .collectLatest { lastVisibleIndex ->
                    if (lastVisibleIndex != null && lastVisibleIndex >= videogames.lastIndex - 5 && !isLoading) {
                        videogamesViewModel.loadNextPage()
                    }
                }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .pointerInput(Unit) { detectTapGestures { focusManager.clearFocus() } }
            .padding(horizontal = if (isLandscape) 8.dp else 16.dp, vertical = 8.dp)
    ) {

        HeaderSection(
            onLoadClick = { videogamesViewModel.loadVideogames(page, pageSize, filters) },
            onFilterClick = { navController.navigate("filter") },
            isLoading = isLoading,
            isLandscape = isLandscape
        )

        Spacer(modifier = Modifier.height(if (isLandscape) 4.dp else 8.dp))

        SearchBar(viewModel = videogamesViewModel)

        Spacer(modifier = Modifier.height(if (isLandscape) 4.dp else 12.dp))

        AppliedFiltersSection(
            selectedGenres = selectedGenres,
            selectedPlatforms = selectedPlatforms,
            order = filters.order
        )

        Spacer(modifier = Modifier.height(if (isLandscape) 4.dp else 12.dp))

        when {
            errorMessage != null -> {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = errorMessage ?: "",
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = { videogamesViewModel.retry() },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text("Reintentar", color = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                }
            }

            isLoading && videogames.isEmpty() -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }

            videogames.isEmpty() -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        "No hay videojuegos para mostrar",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            else -> {
                if (isLandscape) {
                    LazyVerticalGrid(
                        state = gridState,
                        columns = GridCells.Adaptive(minSize = 150.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(videogames) { videogame ->
                            VideogameCard(
                                videogame = videogame,
                                onClick = { id -> navController.navigate("games/$id") }
                            )
                        }

                        if (isLoading) {
                            item(span = { GridItemSpan(maxLineSpan) }) {
                                Box(
                                    modifier = Modifier.fillMaxWidth(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                } else {
                    LazyColumn(
                        state = listState,
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(videogames) { videogame ->
                            VideogameCard(
                                videogame = videogame,
                                onClick = { id -> navController.navigate("games/$id") }
                            )
                        }

                        if (isLoading) {
                            item {
                                Box(
                                    modifier = Modifier.fillMaxWidth(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HeaderSection(
    onLoadClick: () -> Unit,
    onFilterClick: () -> Unit,
    isLoading: Boolean,
    isLandscape: Boolean
) {
    val buttonHeight = if (isLandscape) 36.dp else 48.dp
    val fontStyle = if (isLandscape) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = if (isLandscape) 4.dp else 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Button(
            onClick = onLoadClick,
            enabled = !isLoading,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
            modifier = Modifier
                .weight(1f)
                .height(buttonHeight)
        ) {
            Text("Cargar videojuegos", style = fontStyle, color = MaterialTheme.colorScheme.onPrimary)
        }

        Spacer(modifier = Modifier.width(if (isLandscape) 8.dp else 12.dp))

        Button(
            onClick = onFilterClick,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
            modifier = Modifier
                .weight(1f)
                .height(buttonHeight)
        ) {
            Text("Filtros", style = fontStyle, color = MaterialTheme.colorScheme.onSecondary)
        }
    }
}

@Composable
fun MainScreen(){
    val viewModel : VideogamesViewModel = hiltViewModel()
    val filtersViewModel: FiltersViewModel = hiltViewModel()

    val page = "1"
    val pageSize = "60"

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ){
        composable(
            route = "home"
        ){
            VideogameList(
                viewModel,
                page,
                pageSize,
                navController,
                filtersViewModel
            )
        }
        composable(
            route = "games/{id}"
        ){ backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            VideogameDetailsScreen(id, viewModel, navController)
        }
        composable(
            route = "filter"
        ) {
            FilterScreen(filtersViewModel, navController, viewModel, page, pageSize)
        }
    }
}
