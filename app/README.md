# VideoGamesApp - Trabajo Práctico Seminario Android

## Overview

Esta aplicación Android es un proyecto desarrollado como parte del seminario de desarrollo móvil. Su objetivo principal es aplicar los conceptos aprendidos durante el curso, utilizando Kotlin y siguiendo patrones de arquitectura recomendados como MVVM y Repository Pattern.

La aplicación permite al usuario explorar un catálogo de videojuegos obtenido de la API de [RAWG](https://rawg.io/apidocs), buscar videojuegos por nombre, aplicar filtros por plataforma y género, y ordenar resultados según diferentes criterios.

---

## Objetivos del Trabajo

El trabajo práctico consta de dos partes:

1. **Enunciado principal (obligatorio)**  
   - Visualizar una lista de videojuegos con nombre y foto de portada.
   - Permitir aplicar filtros (plataforma, género, ordenamiento) desde una segunda pantalla.
   - Mostrar indicadores de carga mientras se consultan los servicios.
   - Manejar errores de red mostrando mensajes y permitiendo reintentos.

2. **Enunciados secundarios (opcionales / desafíos)**  
   - Detalles de videojuego.  
   - Guardar filtros de búsqueda.  
   - Búsqueda por título.  
   - Paginado de resultados.  
   - Lista de deseados.  
   - UI adaptativa (modo landscape y dark mode).  
   - Interacción con otras apps (compartir y abrir sitio web).

---

## Funcionalidades Completadas

Hasta el momento, el proyecto incluye:

- **Listado de videojuegos (pantalla principal)** ✅  
  - Muestra nombre y portada.  
  - Permite hacer scroll infinito (paginación manual implementada).  
  - Indicadores de carga y mensajes de error en caso de fallo.

- **Filtros de búsqueda** ✅  
  - Filtrado por plataforma y género.  
  - Ordenamiento configurable (alfabético, fecha de lanzamiento).  

- **Persistencia de filtros** ✅
  - Los filtros se guardan usando `SharedPreferences` para mantenerlos entre sesiones.

- **Búsqueda por título** ✅  
  - Campo de búsqueda en la pantalla principal.  
  - Ignora filtros preseleccionados mientras se busca.  
  - Mensaje de “No hay resultados” cuando no se encuentra ningún juego.

- **Detalles de videojuego** ✅  
  - Al seleccionar un juego, se navega a una pantalla con información adicional: sinopsis, géneros, fecha de lanzamiento, plataformas y tiendas.

- **UI adaptativa** ✅  
  - Layout horizontal (landscape) optimizado mostrando los videojuegos en grilla adaptativa.  
  - Ajustes de padding, altura de botones y tipografía para mostrar más cards visibles.  
  - Soporte de dark mode y light mode mediante `MaterialTheme`.

- **Manejo de errores y carga** ✅  
  - Indicadores de carga (`CircularProgressIndicator`).  
  - Mensajes de error y botones para reintentar consultas.

---

## Funcionalidades Pendientes / Opcionales

- **Lista de deseados**  
  - Permitir marcar/desmarcar juegos como favoritos y mostrarlos en un tab separado.  
  - Guardado mínimo de información (ID y datos básicos).

- **Paginación automática usando Paging 3**  
  - Actualmente se implementa paginación manual, falta integración con la librería Paging.

- **Interacción con otras apps**  
  - Botón para compartir información del juego (WhatsApp, redes sociales, etc.).  
  - Botón para abrir el sitio web del juego en navegador predeterminado.

---

## Tecnologías y Conceptos Aplicados

- Kotlin, Jetpack Compose  
- MVVM + Repository Pattern  
- Hilt para inyección de dependencias  
- SharedPreferences para persistencia de filtros  
- Llamadas a API REST (RAWG API)  
- LazyColumn / LazyVerticalGrid para listas y grillas adaptativas  
- Manejo de estados: loading, success, error  
- Orientación adaptativa y dark mode

---

## Cómo Ejecutar

1. Obtener un **API Key de RAWG** en [https://rawg.io/apidocs](https://rawg.io/apidocs).  
2. Configurar el token en el proyecto (por ejemplo, en `local.properties`).  
3. Abrir el proyecto en **Android Studio**.  
4. Compilar y ejecutar en un emulador o dispositivo físico.  

---

## Notas

- El proyecto sigue buenas prácticas de desarrollo Android y Kotlin.  
- Se priorizó la estabilidad y usabilidad: la aplicación no debería cerrarse por errores de red ni bloqueos de UI.  

