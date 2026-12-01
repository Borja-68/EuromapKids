package com.example.euromapapp.viewModel.vm

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import com.example.euromapapp.repositorio.DTO.CreaPuntuacionDTO
import com.example.euromapapp.repositorio.ReposRetrofit.PreferencesRepo
import com.example.euromapapp.repositorio.objetosRepo.ObjetoJuegoRepo
import com.example.euromapapp.repositorio.objetosRepo.ObjetoPerfilYCambioDatosRepo
import com.example.euromapapp.viewModel.Uis.PaginaJuegoUiState
import com.example.euromapapp.viewModel.Uis.PaginaPerfilUiState
import com.example.euromapapp.viewModel.interfaces.RecursosString
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class PaginaJuegoVM(application: Application) : AndroidViewModel(application), RecursosString {
    private val _uiState = MutableStateFlow(PaginaJuegoUiState())
    val uiState: StateFlow<PaginaJuegoUiState> = _uiState.asStateFlow()
    override val context: Context
        get() = getApplication<Application>().applicationContext
    val usuarioActual= PreferencesRepo(context!!)

    val repo= ObjetoJuegoRepo.repo
    fun cargarIdiomaYMapa(idioma:String , idMapa: Int){
        _uiState.value = _uiState.value.copy(idioma = idioma)
        _uiState.value = _uiState.value.copy(idMapa = idMapa)
    }

    fun salida(onSuccess:()-> Unit, onError: ()->Unit){
        val usuario= usuarioActual.getUsuario()

        repo.obtenerPuntuacionMapa(
            authorization = usuario!!.fwt,
            idMapa = _uiState.value.idMapa,
            idUsuario = usuario.id,
            onSuccess={
                repo.modificarPuntuacion(
                    authorization = usuario!!.fwt,
                    puntuacion = CreaPuntuacionDTO(
                        idMapa = _uiState.value.idMapa,
                        idUsuario = usuario.id,
                        aciertos = _uiState.value.correctas,
                        fallos = _uiState.value.Incorrectas,
                        tiempo = _uiState.value.tiempoFinalMs),
                    onSuccess = onSuccess,
                    onError = { Log.e("Modificar", it) }
                )
            },
            onError = {
                repo.crearPuntuacion(
                    authorization = usuario!!.fwt,
                    puntuacion = CreaPuntuacionDTO(
                        idMapa = _uiState.value.idMapa,
                        idUsuario = usuario.id,
                        aciertos = _uiState.value.correctas,
                        fallos = _uiState.value.Incorrectas,
                        tiempo = _uiState.value.tiempoFinalMs),
                    onSuccess = onSuccess,
                    onError = { Log.e("Crear", it) }
                )
            }
        )
    }
}
