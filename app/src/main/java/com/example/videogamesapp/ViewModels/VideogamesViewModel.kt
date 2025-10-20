package com.example.videogamesapp.ViewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.videogamesapp.ddl.models.DTOs.VideogameDTO
import com.example.videogamesapp.ddl.models.DTOs.VideogameDetailsDTO
import com.example.videogamesapp.ddl.repository.VideojuegosRepository
import com.example.videogamesapp.utils.Filter
import com.example.videogamesapp.utils.FilterPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VideogamesViewModel @Inject constructor(
    private val repository: VideojuegosRepository,
    private val filterPreferences: FilterPreferences
) : ViewModel() {

    private val _videogames = MutableStateFlow<List<VideogameDTO>>(emptyList())
    val videogames: StateFlow<List<VideogameDTO>> get() = _videogames

    private val _selectedGame = MutableStateFlow<VideogameDetailsDTO?>(null)
    val selectedGame: StateFlow<VideogameDetailsDTO?> get() = _selectedGame

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    // Estado de error
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> get() = _errorMessage

    // Guardamos los últimos parámetros de filtros y paginación
    private var lastPage: String = "1"
    private var lastPageSize: String = "20"
    private var lastFilter: Filter = filterPreferences.loadFilter()

    /**
     * Paginacion
     * */
    private var currentPage = 1
    private var isLastPage = false
    private var isLoadingMore = false


    init {
        // Cargar videojuegos automáticamente al iniciar
        loadVideogames(lastPage, lastPageSize, lastFilter)

        viewModelScope.launch {
            _searchQuery
                .debounce(500)  //Espera medio segundo antes de buscar
                .distinctUntilChanged()      // Evita llamadas repetidas
                .collect { query ->
                    if (query.isBlank()) {
                        // Si se borra el input → volver a cargar con filtros anteriores
                        loadVideogames(lastPage, lastPageSize, lastFilter)
                    } else {
                        // Buscar ignorando filtros
                        searchVideogames(query)
                    }
                }
        }
    }

    fun onSearchQueryChanged(newQuery: String) {
        _searchQuery.value = newQuery
    }


    fun searchVideogames(search: String) {
        resetPagination()
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val result = repository.getVideogamesBySearch(search)
                _videogames.value = result ?: emptyList()
            } catch (e: Exception) {
                _errorMessage.value = "Error al buscar videojuegos. Verifica tu conexión."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadVideogames(
        page: String = currentPage.toString(),
        pageSize: String = lastPageSize,
        filter: Filter = lastFilter,
        append: Boolean = false
    ) {
        lastPage = page
        lastPageSize = pageSize
        lastFilter = filter

        viewModelScope.launch {
            if (append) isLoadingMore = true else _isLoading.value = true
            _errorMessage.value = null
            try {

                val result = repository.getVideogames(
                    page = page,
                    pageSize = pageSize,
                    platforms = filter.platform.takeIf { !it.isNullOrEmpty() },
                    genres = filter.genre.takeIf { !it.isNullOrEmpty() },
                    order = filter.order
                )

                if (result != null) {
                    if (append) {
                        _videogames.value = _videogames.value + result
                    } else {
                        _videogames.value = result
                    }
                    if (result.isEmpty()) {
                        isLastPage = true
                    }
                } else {
                    _errorMessage.value = "No hay conexión a internet."
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error al cargar datos."
            } finally {
                if (append) isLoadingMore = false else _isLoading.value = false
            }
        }
    }

    fun loadNextPage() {
        if (isLoadingMore || isLastPage || _isLoading.value) return
        currentPage++
        loadVideogames(page = currentPage.toString(), append = true)
    }

    fun resetPagination() {
        currentPage = 1
        isLastPage = false
        _videogames.value = emptyList()
    }



    fun loadVideogameById(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val result = repository.getVideogameById(id)
                _selectedGame.value = result
            } catch (e: Exception) {
                _errorMessage.value = "Error al cargar el videojuego."
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Reintentar carga
    fun retry() {
        resetPagination()
        loadVideogames()
    }
}
