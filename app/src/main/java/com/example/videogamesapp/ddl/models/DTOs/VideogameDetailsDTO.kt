package com.example.videogamesapp.ddl.models.DTOs


import com.google.gson.annotations.SerializedName

data class VideogameDetailsDTO(
    @SerializedName("id") val id: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("released") val released: String? = null,
    @SerializedName("background_image") val backgroundImage: String? = null,
    @SerializedName("rating") val rating: Number? = null,
    @SerializedName("metacritic") val metacritic: Int? = null,
    @SerializedName("playtime") val playtime: Int? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("website") val website: String? = null,
    @SerializedName("esrb_rating") val esrbRating: String? = null,
    @SerializedName("platforms") val platforms: ArrayList<PlatformDTO>? = ArrayList()
)


