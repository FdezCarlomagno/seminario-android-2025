package com.example.videogamesapp.ddl.repository

import com.example.videogamesapp.ddl.dataSources.VideojuegosDataSource
import com.example.videogamesapp.ddl.models.DTOs.GenreDTO
import com.example.videogamesapp.ddl.models.DTOs.PlatformDTO
import com.example.videogamesapp.ddl.models.DTOs.VideogameDTO
import com.example.videogamesapp.ddl.models.DTOs.VideogameDetailsDTO
import com.example.videogamesapp.utils.OrderSelection
import javax.inject.Inject

class VideojuegosRepository @Inject constructor(
    var videojuegosDataSource: VideojuegosDataSource
) {

    suspend fun getVideogames(
        page: String,
        pageSize: String,
        platforms: String?,
        genres: String?,
        order: OrderSelection?
    ): List<VideogameDTO>? {
        val orderString: String? = order?.let { it.sort?.apiValue(it.isDescending) }

        return this.videojuegosDataSource.getVideogames(
            page = page,
            pageSize = pageSize,
            platforms = platforms,
            genres = genres,
            order = orderString
        )
    }

    suspend fun getVideogameById(
        id : String
    ): VideogameDetailsDTO? {
        return this.videojuegosDataSource.getVideogameById(id)
    }

    suspend fun getVideogameGenres() : List<GenreDTO>? {
        return this.videojuegosDataSource.getVideogameGenres()
    }

    suspend fun getVideogamePlatforms() : List<PlatformDTO>? {
        return this.videojuegosDataSource.getVideogamePlatforms()
    }

    suspend fun getVideogamesBySearch(
        search: String
    ): List<VideogameDTO>? {
        return this.videojuegosDataSource.getVideogamesBySearch(search)
    }
}