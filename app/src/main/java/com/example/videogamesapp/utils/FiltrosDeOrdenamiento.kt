package com.example.videogamesapp.utils


/*
*
string
Available fields: name, released, added, created, updated, rating, metacritic. You can reverse the sort order adding a hyphen, for example: -released.
* */
enum class FiltrosDeOrdenamiento(
    val field: String,       // nombre de campo sin guión
    val displayName: String, // lo que se muestra en UI
) {
    NAME("name", "Name"),
    RELEASED("released", "Released"),
    ADDED("added", "Added"),
    CREATED("created", "Created"),
    UPDATED("updated", "Updated"),
    RATING("rating", "Rating"),
    METACRITIC("metacritic", "Metacritic");

    fun apiValue(desc: Boolean): String {
        return if (desc) "-$field" else field
    }
}
