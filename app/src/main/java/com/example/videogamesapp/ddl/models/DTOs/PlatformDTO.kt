package com.example.videogamesapp.ddl.models.DTOs

import com.google.gson.annotations.SerializedName

data class PlatformDTO(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("slug") val slug: String? = null
)
