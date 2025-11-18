package com.example.sst.utils

import android.content.Context
import com.example.sst.data.models.Location
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.IOException

/**
 * Clase utilitaria para cargar las ubicaciones desde el archivo JSON
 */
object LocationLoader {

    /**
     * Carga las ubicaciones desde el archivo locations.json en assets
     *
     * @param context Contexto de la aplicación
     * @return Lista de ubicaciones o lista vacía si hay error
     */
    fun loadLocations(context: Context): List<Location> {
        return try {
            val jsonString = context.assets.open("locations.json")
                .bufferedReader()
                .use { it.readText() }

            val listType = object : TypeToken<List<Location>>() {}.type
            Gson().fromJson(jsonString, listType)
        } catch (e: IOException) {
            e.printStackTrace()
            emptyList()
        }
    }
}
