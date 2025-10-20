package com.example.videogamesapp.ddl.models.videogame

import com.google.gson.annotations.SerializedName


data class GenreResponse (
    @SerializedName("count"    ) var count    : Int?               = null,
    @SerializedName("next"     ) var next     : String?            = null,
    @SerializedName("previous" ) var previous : String?            = null,
    @SerializedName("results"  ) var results  : ArrayList<GenreResults> = arrayListOf()
)