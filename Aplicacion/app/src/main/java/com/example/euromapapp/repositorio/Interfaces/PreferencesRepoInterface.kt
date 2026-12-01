package com.example.euromapapp.repositorio.Interfaces

import android.content.SharedPreferences
import com.example.euromapapp.repositorio.DTO.PreferenceDTO

interface PreferencesRepoInterface {
    /**
     * cierra la sesion del usuario
     */
    fun cerrarSesion(
    onSuccess: () -> Unit,
    onError: () -> Unit
    )

    /**
     * registra la informacion del usuario pasado
     */
    fun registraUsuario(usuario: PreferenceDTO,
                        onSuccess: () -> Unit,
                        onError: () -> Unit
    )

    /**
     * obtiene al usuario
     */
    fun getUsuario(): PreferenceDTO?

    /**
     * obtiene las preferencias
     */
    fun getSharedPref(): SharedPreferences


    fun setIdiomaYModo(
        idioma: String,
        modoOscuro: Boolean,
        onSuccess: () -> Unit,
        onError: () -> Unit
    )
}