package com.example.videogamesapp.mappers

import com.example.example.Platforms
import com.example.example.Results
import com.example.example.VideogameResponse
import com.example.videogamesapp.ddl.models.DTOs.GenreDTO
import com.example.videogamesapp.ddl.models.DTOs.PlatformDTO
import com.example.videogamesapp.ddl.models.DTOs.VideogameDTO
import com.example.videogamesapp.ddl.models.DTOs.VideogameDetailsDTO
import com.example.videogamesapp.ddl.models.videogame.GenreResponse
import com.example.videogamesapp.ddl.models.videogame.PlatformResponse
import com.example.videogamesapp.ddl.models.videogame.VideogameDetailsResponse

fun VideogameResponse.toVideogamesDto(): List<VideogameDTO> {
    return this.results.map { result ->
        VideogameDTO(
            id = result.id.toString(),
            name = result.name ?: "",
            rating = result.rating ?: 0f,
            image = result.backgroundImage ?: "",
        )
    }
}

fun Results.toVideogameDetailsDto(): VideogameDetailsDTO {
    val result = this
    return VideogameDetailsDTO(
            id = result.id.toString(),
            name = result.name ?: "",
            rating = result.rating ?: 0f,
            backgroundImage = result.backgroundImage ?: "",
            released = result.released,
            metacritic = result.metacritic,
            playtime = result.playtime,
            platforms = result.platforms.toPlatformDTO()

    )
}


fun ArrayList<Platforms>.toPlatformDTO() : ArrayList<PlatformDTO>? {
    return this.map { platform ->
        val p = platform.platform
        PlatformDTO(
            id = p?.id,
            name = p?.name,
            slug = p?.slug
        )
    } as ArrayList<PlatformDTO>
}


fun VideogameDetailsResponse.toVideogameDetailsDTO(): VideogameDetailsDTO {
    return VideogameDetailsDTO(
        id = this.id.toString(),
        name = this.name,
        released = this.released,
        backgroundImage = this.backgroundImage,
        rating = this.rating,
        metacritic = this.metacritic,
        playtime = this.playtime,
        description = this.description,
        website = this.website,
        esrbRating = this.esrbRating?.name,
        platforms = this.platforms.toPlatformDTO()
    )
}


fun GenreResponse.toGenreDTO(): List<GenreDTO> {
    return this.results.map { genre ->
        GenreDTO(
            id = genre.id,
            name = genre.name,
            slug = genre.slug
        )
    }
}

fun PlatformResponse.toPlatformDTO() : List<PlatformDTO> {
    return this.results.map { platform ->
        PlatformDTO(
            id = platform.id,
            name = platform.name,
            slug = platform.slug
        )

    }
}