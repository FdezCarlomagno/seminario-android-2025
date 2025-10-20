package com.example.videogamesapp.utils

data class Filter(
    var platform: String? = null,
    var genre : String? = null,
    var order : OrderSelection? = null
){
    fun isEmpty(): Boolean {
        return this.platform == null && this.genre == null && this.order == null
    }
}
