package com.example.videogamesapp.ui.theme.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.videogamesapp.ViewModels.VideogamesViewModel

@Composable
fun SearchBar(
    viewModel: VideogamesViewModel
) {
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    OutlinedTextField(
        value = searchQuery,
        onValueChange = { viewModel.onSearchQueryChanged(it) },
        label = { Text("Buscar videojuego", color = MaterialTheme.colorScheme.onSurfaceVariant) },
        trailingIcon = {
            if (searchQuery.isNotEmpty()) {
                IconButton(onClick = { viewModel.onSearchQueryChanged("") }) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Limpiar búsqueda",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        },
        modifier = Modifier.fillMaxWidth()
    )
}
