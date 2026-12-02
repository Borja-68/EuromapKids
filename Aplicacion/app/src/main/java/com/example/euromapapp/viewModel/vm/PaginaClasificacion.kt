package com.example.euromapapp.viewModel.vm

import TarjetaClasificacion
import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import com.example.euromapapp.repositorio.ReposRetrofit.PreferencesRepo
import com.example.euromapapp.repositorio.objetosRepo.ObjetoClasificacionRepo
import com.example.euromapapp.repositorio.objetosRepo.ObjetoPerfilYCambioDatosRepo
import com.example.euromapapp.viewModel.Uis.PaginaClasificacionUiState
import com.example.euromapapp.viewModel.Uis.PaginaPerfilUiState
import com.example.euromapapp.viewModel.interfaces.RecursosString
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PaginaClasificacion(application: Application) : AndroidViewModel(application), RecursosString {
    private val _uiState = MutableStateFlow(PaginaClasificacionUiState())
    val uiState: StateFlow<PaginaClasificacionUiState> = _uiState.asStateFlow()
    override val context: Context
        get() = getApplication<Application>().applicationContext

    val usuarioActual= PreferencesRepo(context!!)

    val repo= ObjetoClasificacionRepo.repo

    fun cargar(idMapa: Int){
        val usuario= usuarioActual.getUsuario()
        repo.obtenerClasificacionMapa(
            authorization = usuario!!.fwt,
            idMapa = idMapa,
            onSuccess = {clasificacion->
                _uiState.value = _uiState.value.copy(clasificacion =
                    clasificacion.map {puntuacion->
                        TarjetaClasificacion(
                            posicion = puntuacion.posicion,
                            tiempo = puntuacion.tiempo,
                            nombreUsuario = puntuacion.nombreUsuario,
                            aciertos = puntuacion.resultado,
                            accion = {}
                        )
                    }
                )
            },
            onError = {Log.e("Crear", it) }
        )
    }
    fun setNombreMapa(nombreMapa: String){
        _uiState.value = _uiState.value.copy(nombremapa = nombreMapa)
    }
}
