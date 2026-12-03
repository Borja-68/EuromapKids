package com.example.euromapapp.viewModel.vm

import android.app.Application
import android.content.Context
import android.util.Base64
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO
import com.example.euromapapp.repositorio.ReposRetrofit.PreferencesRepo
import com.example.euromapapp.repositorio.objetosRepo.ObjetoPerfilYCambioDatosRepo
import com.example.euromapapp.repositorio.objetosRepo.ObjetoSeleccionNivelRepo
import com.example.euromapapp.viewModel.Uis.DatosPaginaPrincipalUiState
import com.example.euromapapp.viewModel.Uis.DatosSelccionNivel
import com.example.euromapapp.viewModel.Uis.PaginaSeleccionNivelUiState
import com.example.euromapapp.viewModel.interfaces.Decompilador64
import com.example.euromapapp.viewModel.interfaces.RecursosString
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PaginaSeleccionNivelVM(application: Application) : AndroidViewModel(application), RecursosString,Decompilador64 {
    private val _uiState = MutableStateFlow(PaginaSeleccionNivelUiState())
    val uiState: StateFlow<PaginaSeleccionNivelUiState> = _uiState.asStateFlow()
    override val context: Context
        get() = getApplication<Application>().applicationContext

    val usuarioActual= PreferencesRepo(context!!)

    val repo= ObjetoSeleccionNivelRepo.repo

    fun cargar(tipo: String, onSuccess: ()-> Unit){
        val usuario= usuarioActual.getUsuario()
        repo.obtenerTiposMapa(
            authorization = usuario!!.fwt,
            tipo = tipo,
            onSuccess = {lista->
                _uiState.value = _uiState.value.copy(
                    mapas = lista.map {mapa->
                        DatosSelccionNivel(
                            idMapa = mapa.idMapa,
                            imagen = decodificarImagen(mapa.imagen)
                        )
                    }
                )
                onSuccess()
            },
            onError = { Log.e("Crear", it) }
            )
    }

    override fun decodificarImagen(base64: String): ByteArray {
        val contenido = base64.substringAfter(",", base64).trim()
        return Base64.decode(contenido, Base64.DEFAULT)
    }
    fun mapaAnterior(mapa: Int): Int{
        var mapaNuevo=mapa
        if(mapaNuevo==0){mapaNuevo = _uiState.value.mapas.size-1}
        else {mapaNuevo-=1}
        return mapaNuevo
    }

    fun mapaSiguiente(mapa: Int): Int{
        var mapaNuevo=mapa
        if(mapaNuevo==_uiState.value.mapas.size-1){mapaNuevo = 0}
        else {mapaNuevo+=1}
        return mapaNuevo
    }

    fun obtenerPosicionMapaId(mapaId: Int): Int{
        val posicion = _uiState.value.mapas.indexOfFirst { it.idMapa == mapaId }
        return if(posicion==-1) 0 else posicion
    }

    fun drawableParaRango(char: Char): Int {
        val app = getApplication<Application>()
        return app.resources.getIdentifier(
            "rango_${char.lowercaseChar()}",
            "drawable",
            app.packageName
        )
    }

    fun obtenerNombre(idMapa: Int, idioma: String){
        val usuario= usuarioActual.getUsuario()
        repo.obtenerNombreMapa(
            authorization = usuario!!.fwt,
            id = idMapa,
            idioma = idioma,
            onSuccess = { _uiState.value = _uiState.value.copy(nombreMapa =it)},
            onError = { Log.e("Crear", it) }
        )
    }

    fun obtenerPuntuacion(idMapa: Int){
        val usuario= usuarioActual.getUsuario()
        repo.obtenerPuntuacionMapa(
            authorization = usuario!!.fwt,
            idMapa = idMapa,
            idUsuario = usuario.id,
            onSuccess = { _uiState.value = _uiState.value.copy(puntuacion =it)},
            onError = {
                _uiState.value = _uiState.value.copy(puntuacion =
                    PuntuacionDTO(
                        rango = 'a',
                        tiempo = "0",
                        resultado = ""
                    )
                )
            }
        )
    }

    fun existeMapa(numero: Int): Boolean {
        val nombreArchivo = "mp_${numero}.json"
        return context.assets
            .list("datos_mapas/jsons")
            ?.contains(nombreArchivo) == true
    }
}
