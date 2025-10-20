package com.example.videogamesapp.ddl.models.DTOs

import com.google.gson.annotations.SerializedName

class VideogameDTO(
    @SerializedName("id") val id: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("image") val image: String? = null,
    @SerializedName("rating") val rating: Number? = null
) {
}
