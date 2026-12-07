package com.example.euromapapp.viewModel.interfaces

import android.content.Context

interface RecursosString {
    val context: Context

    /**
     * busca en string values el contenido de la cadena mediante como se llama la cadena y el idioma
     * para traducir dinámicamente
     */
    fun obtenerString(nombre: String, idioma: String): String {
        val id = context.resources.getIdentifier(
            "${nombre}_$idioma",
            "string",
            context.packageName
        )
        return if (id != 0) context.getString(id) else ""
    }
}
