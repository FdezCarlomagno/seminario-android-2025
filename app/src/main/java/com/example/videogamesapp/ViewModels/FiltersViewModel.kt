package com.example.videogamesapp.ViewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.videogamesapp.ddl.models.DTOs.GenreDTO
import com.example.videogamesapp.ddl.models.DTOs.PlatformDTO
import com.example.videogamesapp.ddl.repository.VideojuegosRepository
import com.example.videogamesapp.utils.Filter
import com.example.videogamesapp.utils.FilterPreferences
import com.example.videogamesapp.utils.FiltrosDeOrdenamiento
import com.example.videogamesapp.utils.OrderSelection
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class FiltersViewModel @Inject constructor(
    private val repository: VideojuegosRepository,
    private val filterPreferences: FilterPreferences
) : ViewModel() {

    private val _genres = MutableStateFlow<List<GenreDTO>>(emptyList())
    val genres: StateFlow<List<GenreDTO>> get() = _genres

    private val _platforms = MutableStateFlow<List<PlatformDTO>>(emptyList())
    val platforms: StateFlow<List<PlatformDTO>> get() = _platforms

    private val _filters = MutableStateFlow(Filter())
    val filters: StateFlow<Filter> get() = _filters

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _selectedGenres = MutableStateFlow<List<GenreDTO>>(emptyList())
    val selectedGenres: StateFlow<List<GenreDTO>> = _selectedGenres.asStateFlow()

    private val _selectedPlatforms = MutableStateFlow<List<PlatformDTO>>(emptyList())
    val selectedPlatforms: StateFlow<List<PlatformDTO>> = _selectedPlatforms.asStateFlow()

    init {
        val savedFilter = filterPreferences.loadFilter()
        if (!savedFilter.isEmpty()) {
            _filters.value = savedFilter
        }
        restoreSelections()
    }

    private fun saveCurrentFilter() {
        filterPreferences.saveFilter(_filters.value)
    }

    fun loadGenres() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.getVideogameGenres()
            _isLoading.value = false
            result?.let {
                _genres.value = it
                restoreSelections()
            }
        }
    }

    fun loadPlatforms() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.getVideogamePlatforms()
            _isLoading.value = false
            result?.let {
                _platforms.value = it
                restoreSelections()
            }
        }
    }

    fun setFilter(
        platform: String? = _filters.value.platform,
        genre: String? = _filters.value.genre,
        order: OrderSelection? = _filters.value.order
    ) {
        _filters.value = _filters.value.copy(
            platform = platform,
            genre = genre,
            order = order
        )
        saveCurrentFilter()
    }

    fun updateFilter(newFilter: Filter) {
        _filters.value = newFilter
        saveCurrentFilter()
    }

    fun clearFilter() {
        _selectedPlatforms.value = emptyList()
        _selectedGenres.value = emptyList()
        _filters.value = Filter()
        filterPreferences.clearFilter()
    }

    fun toggleGenre(genre: GenreDTO) {
        _selectedGenres.update { current ->
            if (current.any { it.id == genre.id }) current.filterNot { it.id == genre.id }
            else current + genre
        }
        _filters.update {
            it.copy(genre = _selectedGenres.value.joinToString(",") { g -> g.id.toString() })
        }
        saveCurrentFilter()
    }

    fun togglePlatform(platform: PlatformDTO) {
        _selectedPlatforms.update { current ->
            if (current.any { it.id == platform.id }) current.filterNot { it.id == platform.id }
            else current + platform
        }
        _filters.update {
            it.copy(platform = _selectedPlatforms.value.joinToString(",") { p -> p.id.toString() })
        }
        saveCurrentFilter()
    }

    fun setOrder(sort: FiltrosDeOrdenamiento, isDescending: Boolean) {
        _filters.update { it.copy(order = OrderSelection(sort, isDescending)) }
        saveCurrentFilter()
    }

    private fun restoreSelections() {
        val filter = _filters.value

        if (!filter.genre.isNullOrEmpty()) {
            val selectedIds = filter.genre!!.split(",")
            _selectedGenres.value = _genres.value.filter { selectedIds.contains(it.id.toString()) }
        }

        if (!filter.platform.isNullOrEmpty()) {
            val selectedIds = filter.platform!!.split(",")
            _selectedPlatforms.value = _platforms.value.filter { selectedIds.contains(it.id.toString()) }
        }
    }

}

