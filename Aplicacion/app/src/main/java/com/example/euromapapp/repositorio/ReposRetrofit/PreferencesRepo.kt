package com.example.euromapapp.repositorio.ReposRetrofit

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.euromapapp.R
import com.example.euromapapp.repositorio.DTO.PreferenceDTO
import com.example.euromapapp.repositorio.Interfaces.PreferencesRepoInterface
import com.example.euromapapp.repositorio.ReposRetrofit.PreferencesRepo.Companion.MODO_OSCURO_KEY

class PreferencesRepo(var context: Context) : PreferencesRepoInterface {
    private var logueado = false

    companion object {
        val FWT_KEY = "fwt_key"
        val MODO_OSCURO_KEY = "modo_oscuro_key"
        val IDIOMA_KEY = "idioma_key";
        val ID_KEY = "id_key";
    }

    override fun getUsuario(): PreferenceDTO? {
        val sp = getSharedPref()

        with(sp) {
            try {
                val id = getInt(ID_KEY, -1)
                val idioma = getString(IDIOMA_KEY, "")
                val modoOscuro = getBoolean(MODO_OSCURO_KEY, true)
                val fwt = getString(FWT_KEY, "")

                if (id != -1 && idioma != "" && fwt != "") {
                    return PreferenceDTO(id = id!!, idioma = idioma!!, modoOscuro = modoOscuro, fwt = fwt!!)
                } else {
                    return PreferenceDTO()
                }
            } catch (e: TypeCastException) {
                e.printStackTrace()
                sp.edit { clear() };
                return null
            }

        }
    }

    override fun registraUsuario(
        usuario: PreferenceDTO,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        val sp = getSharedPref()
        with(sp.edit()) {
            putInt(ID_KEY, usuario.id)
            putBoolean(MODO_OSCURO_KEY, usuario.modoOscuro)
            putString(IDIOMA_KEY, usuario.idioma)
            putString(FWT_KEY,usuario.fwt)
            if (commit()) onSuccess() else onError()
        }
    }

    override fun cerrarSesion(
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        val sp = getSharedPref()
        with(sp.edit()) {
            val modoOsc= sp.getBoolean(MODO_OSCURO_KEY, true)
            val idioma= sp.getString(IDIOMA_KEY, "es")
            clear()
            putBoolean(MODO_OSCURO_KEY, modoOsc)
            putString(IDIOMA_KEY, idioma)
            if (commit()) onSuccess() else onError()
        }
    }


    override fun getSharedPref(): SharedPreferences {
        val sp = context.getSharedPreferences(
            context.getString(R.string.preferences_file),
            Context.MODE_PRIVATE
        )
        return sp
    }

    override fun setIdiomaYModo(
        idioma: String,
        modoOscuro: Boolean,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        val sp = getSharedPref()
        with(sp.edit()) {
            putBoolean(MODO_OSCURO_KEY, modoOscuro)
            putString(IDIOMA_KEY, idioma)
            if (commit()) onSuccess() else onError()
        }
    }

    override fun setIdioma(
        idioma: String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        val sp = getSharedPref()
        with(sp.edit()) {
            putString(IDIOMA_KEY, idioma)
            if (commit()) onSuccess() else onError()
        }
    }
    override fun setCambioModoOscuro(
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        val sp = getSharedPref()
        with(sp.edit()) {
            val modoOsc= sp.getBoolean(MODO_OSCURO_KEY, true)
            putBoolean(MODO_OSCURO_KEY, !modoOsc)
            if (commit()) onSuccess() else onError()
        }
    }
}

