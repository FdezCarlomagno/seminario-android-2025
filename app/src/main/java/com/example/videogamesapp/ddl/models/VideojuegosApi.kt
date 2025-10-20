package com.example.videogamesapp.ddl.models

import com.example.example.VideogameResponse
import com.example.videogamesapp.ddl.models.videogame.GenreResponse
import com.example.videogamesapp.ddl.models.videogame.PlatformResponse
import com.example.videogamesapp.ddl.models.videogame.VideogameDetailsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface VideojuegosApi {

    @GET("games")
    suspend fun getVideogames(
        @Query("key") key : String,
        @Query("page") page : String,
        @Query("page_size") pageSize : String,
        @Query("platforms") platforms : String? = null,
        @Query("genres") genres : String? = null,
        @Query("ordering") ordering : String? = null
    ): Response<VideogameResponse>

    @GET("games")
    suspend fun getVideogamesBySearch(
        @Query("key") key : String,
        @Query("search") search : String
    ): Response<VideogameResponse>

    @GET("games/{id}")
    suspend fun getVideogameById(
        @Path("id") id : String,
        @Query("key") key : String
    ) : Response<VideogameDetailsResponse>

    @GET("genres")
    suspend fun getVideogameGenres(
        @Query("key") key : String
    ): Response<GenreResponse>

    @GET("platforms")
    suspend fun getVideogamePlatforms(
        @Query("key") key : String
    ) : Response<PlatformResponse>

}