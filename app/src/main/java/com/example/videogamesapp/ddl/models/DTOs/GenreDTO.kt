package com.example.videogamesapp.ddl.models.DTOs

import com.google.gson.annotations.SerializedName

data class GenreDTO(

    @SerializedName("id")
    val id: Int? = null,

    @SerializedName("name")
    val name: String? = null,

    @SerializedName("slug")
    val slug: String? = null,

    @SerializedName("games_count")
    val gamesCount: Int? = null,

    @SerializedName("image_background")
    val imageBackground: String? = null
)
