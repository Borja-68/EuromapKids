package com.example.euromapapp.repositorio.Interfaces

import android.content.SharedPreferences
import com.example.euromapapp.repositorio.DTO.PreferenceDTO
import com.example.euromapapp.repositorio.ReposRetrofit.PreferencesRepo.Companion.IDIOMA_KEY
import com.example.euromapapp.repositorio.ReposRetrofit.PreferencesRepo.Companion.MODO_OSCURO_KEY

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

    /**
     * cambia el idioma y modo de visualizacion de el usuario
     */
    fun setIdiomaYModo(
        idioma: String,
        modoOscuro: Boolean,
        onSuccess: () -> Unit,
        onError: () -> Unit
    )

    /**
     * cambia el idioma de el usuario
     */
     fun setIdioma(
        idioma: String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    )

    /**
     * cambia el modo de visualización
     */
     fun setCambioModoOscuro(
        onSuccess: () -> Unit,
        onError: () -> Unit
    )
}