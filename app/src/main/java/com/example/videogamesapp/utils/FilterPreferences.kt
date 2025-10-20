package com.example.videogamesapp.utils

import android.content.Context
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext

class FilterPreferences(
    @ApplicationContext private val context: Context
) {

    private val prefs = context.getSharedPreferences("filters_prefs", Context.MODE_PRIVATE)

    fun saveFilter(filter: Filter) {
        prefs.edit {
            putString("platform", filter.platform)
            putString("genre", filter.genre)
            putString("order_sort", filter.order?.sort?.name)       // el nombre del campo
            putBoolean("order_desc", filter.order?.isDescending ?: false) // dirección
        }
    }

    fun loadFilter(): Filter {
        val platform = prefs.getString("platform", null)
        val genre = prefs.getString("genre", null)
        val sortName = prefs.getString("order_sort", null)
        val isDesc = prefs.getBoolean("order_desc", false)

        val order = sortName?.let { sortStr ->
            val sortEnum = FiltrosDeOrdenamiento.values().firstOrNull { it.name == sortStr }
            sortEnum?.let { OrderSelection(it, isDesc) }
        }

        return Filter(
            platform = platform,
            genre = genre,
            order = order
        )
    }


    fun clearFilter() {
        prefs.edit {
            remove("platform")
            remove("genre")
            remove("order_sort")
            remove("order_desc")
        }
    }

}
