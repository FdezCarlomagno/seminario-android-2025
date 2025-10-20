package com.example.videogamesapp.ddl.dataSources

import com.example.videogamesapp.BuildConfig
import com.example.videogamesapp.mappers.toGenreDTO
import com.example.videogamesapp.mappers.toPlatformDTO
import com.example.videogamesapp.mappers.toVideogameDetailsDTO
import com.example.videogamesapp.mappers.toVideogamesDto
import com.example.videogamesapp.ddl.models.DTOs.GenreDTO
import com.example.videogamesapp.ddl.models.DTOs.PlatformDTO
import com.example.videogamesapp.ddl.models.DTOs.VideogameDTO
import com.example.videogamesapp.ddl.models.DTOs.VideogameDetailsDTO
import com.example.videogamesapp.ddl.models.VideojuegosApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class VideojuegosDataSource @Inject constructor(
    private val videojuegosApi: VideojuegosApi
) {
    private val apiKey = BuildConfig.API_KEY

    suspend fun getVideogames(
        page: String,
        pageSize: String,
        platforms: String?,
        genres: String?,
        order: String?
    ): List<VideogameDTO>? {
        return withContext(Dispatchers.IO) {
            try {
                val response = videojuegosApi.getVideogames(
                    key = apiKey,
                    page = page,
                    pageSize = pageSize,
                    platforms = platforms,
                    genres = genres,
                    ordering = order
                )

                if (response.isSuccessful) {
                    val parsedVideogames = response.body()?.toVideogamesDto()
                    println("✅ Se obtuvieron ${parsedVideogames?.size ?: 0} videojuegos")
                    parsedVideogames
                } else {
                    println("❌ Error al traer videojuegos: código ${response.code()} - ${response.message()}")
                    null
                }
            } catch (e: IOException) {
                println("🚨 Error de red o conexión: ${e.message}")
                null
            } catch (e: HttpException) {
                println("🚨 Error HTTP: ${e.code()} - ${e.message()}")
                null
            } catch (e: Exception) {
                println("🚨 Error inesperado: ${e.localizedMessage}")
                null
            }
        }
    }

    suspend fun getVideogamesBySearch(
        search: String
    ): List<VideogameDTO>? {
        return withContext(Dispatchers.IO){
            try {
               val response = videojuegosApi.getVideogamesBySearch(apiKey, search)

               if(response.isSuccessful){
                   val result = response.body()?.toVideogamesDto()
                   println("✅ Se obtuvieron ${result?.size ?: 0} videojuegos por busqueda")
                   result
               } else {
                   println("❌ Error al traer videojuegos con busqueda: código ${response.code()} - ${response.message()}")
                   null
               }
            } catch (e: IOException) {
                println("🚨 Error de red o conexión: ${e.message}")
                null
            } catch (e: HttpException) {
                println("🚨 Error HTTP: ${e.code()} - ${e.message()}")
                null
            } catch (e: Exception) {
                println("🚨 Error inesperado: ${e.localizedMessage}")
                null
            }
        }
    }

    suspend fun getVideogameById(id: String): VideogameDetailsDTO? {
        return withContext(Dispatchers.IO) {
            try {
                val response = videojuegosApi.getVideogameById(key = apiKey, id = id)

                if (response.isSuccessful) {
                    val parsedVideogame = response.body()?.toVideogameDetailsDTO()
                    println("✅ Videojuego obtenido correctamente: $parsedVideogame")
                    parsedVideogame
                } else {
                    println("❌ No se pudo traer el videojuego con id $id - Código: ${response.code()} - ${response.message()}")
                    null
                }
            } catch (e: IOException) {
                println("🚨 Error de red o conexión: ${e.message}")
                null
            } catch (e: HttpException) {
                println("🚨 Error HTTP: ${e.code()} - ${e.message()}")
                null
            } catch (e: Exception) {
                println("🚨 Error inesperado: ${e.localizedMessage}")
                null
            }
        }
    }

    suspend fun getVideogameGenres() : List<GenreDTO>? {
        return withContext(Dispatchers.IO){
            try {
                val response = videojuegosApi.getVideogameGenres(apiKey)

                if(response.isSuccessful){
                    val genres = response.body()?.toGenreDTO()
                    println("Generos obtenidos ${genres?.size}")
                    genres
                } else {
                    println("❌ No se pudieron traer los generos. Código: ${response.code()} - ${response.message()}")
                    null
                }

            } catch (e: IOException) {
                println("🚨 Error de red o conexión: ${e.message}")
                null
            } catch (e: HttpException) {
                println("🚨 Error HTTP: ${e.code()} - ${e.message()}")
                null
            } catch (e: Exception) {
                println("🚨 Error inesperado: ${e.localizedMessage}")
                null
            }
        }
    }

    suspend fun getVideogamePlatforms() : List<PlatformDTO>? {
        return withContext(Dispatchers.IO){
            try {
                val response = videojuegosApi.getVideogamePlatforms(apiKey)

                if(response.isSuccessful){
                    val platforms = response.body()?.toPlatformDTO()
                    println("Plataformas traidas correctamente ${platforms?.size}")
                    platforms
                } else {
                    println("❌ No se pudieron traer las plataformas. Código: ${response.code()} - ${response.message()}")
                    null
                }

            } catch (e: IOException) {
                println("🚨 Error de red o conexión: ${e.message}")
                null
            } catch (e: HttpException) {
                println("🚨 Error HTTP: ${e.code()} - ${e.message()}")
                null
            } catch (e: Exception) {
                println("🚨 Error inesperado: ${e.localizedMessage}")
                null
            }
        }
    }
}
