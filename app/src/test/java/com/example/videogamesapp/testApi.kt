package com.example.videogamesapp

/*
fun main() = runBlocking {
    // Inicializar Retrofit y Repository
    val retrofit = retrofit2.Retrofit.Builder()
        .baseUrl("https://api.rawg.io/api/")
        .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
        .build()

    val api = retrofit.create(com.example.videogamesapp.models.VideojuegosApi::class.java)
    val dataSource = com.example.videogamesapp.dataSources.VideojuegosDataSource(api)
    val repository = com.example.videogamesapp.ddl.repository.VideojuegosRepository(dataSource)

    // Traer todas las plataformas
    val platforms = repository.getVideogamePlatforms()
    if (platforms.isNullOrEmpty()) {
        println("No se pudieron obtener las plataformas.")
        return@runBlocking
    }

    // Probar cada plataforma: name y slug
    for (platform in platforms) {
        val name = platform.name ?: continue
        val slug = platform.slug ?: continue
        val id = platform.id.toString() ?: continue

        println("=== Probando plataforma: id='$id', slug='$slug' ===")

        // Con 'id' (API espera esto)
        val gamesByName = repository.getVideogames(
            page = "1",
            pageSize = "5",
            platforms = id,
            genres = null,
            order = null
        )

        println()
    }
}*/
