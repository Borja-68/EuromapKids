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


    fun setIdiomaYModo(
        idioma: String,
        modoOscuro: Boolean,
        onSuccess: () -> Unit,
        onError: () -> Unit
    )
     fun setIdioma(
        idioma: String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    )
     fun setCambioModoOscuro(
        onSuccess: () -> Unit,
        onError: () -> Unit
    )
}