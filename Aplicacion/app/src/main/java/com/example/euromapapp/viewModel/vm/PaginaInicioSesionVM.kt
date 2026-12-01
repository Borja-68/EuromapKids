package com.example.euromapapp.viewModel.vm

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import com.example.euromapapp.repositorio.DTO.InicioSesionDTO
import com.example.euromapapp.repositorio.DTO.PreferenceDTO
import com.example.euromapapp.repositorio.ReposRetrofit.PreferencesRepo
import com.example.euromapapp.repositorio.objetosRepo.ObjetoInicioSesionYRegistroRepo
import com.example.euromapapp.viewModel.Uis.DatosPaginaLoginUiState
import com.example.euromapapp.viewModel.interfaces.RecursosString
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PaginaInicioSesionVM(application: Application) : AndroidViewModel(application), RecursosString {
    private val _uiState = MutableStateFlow(DatosPaginaLoginUiState())
    val uiState: StateFlow<DatosPaginaLoginUiState> = _uiState.asStateFlow()
    override val context: Context
        get() = getApplication<Application>().applicationContext

    val usuarioActual= PreferencesRepo(context!!)

    val repo= ObjetoInicioSesionYRegistroRepo.repo

    /**
     * cambia el nombre
     */
    fun setNombre(correo: String): String {
        _uiState.value = _uiState.value.copy(nombreOCorreo = correo)
        return _uiState.value.nombreOCorreo
    }

    /**
     * cambia la contraseña
     */
    fun setContrasena(contrasena: String): String {
        _uiState.value = _uiState.value.copy(contrasena = contrasena)
        return _uiState.value.contrasena
    }

    /**
     * permite que la contraseña esté oculta o no
     */
    fun setVisibilidad() {
        _uiState.value = _uiState.value.copy(contrasenaVisible = !uiState.value.contrasenaVisible)
    }

    fun InicioSesion(onSuccess:()-> Unit, onError: ()->Unit){
        val datos=InicioSesionDTO(contrasenaUsuario = _uiState.value.contrasena)
        if (_uiState.value.nombreOCorreo.contains("@gmail.com")) datos.correoUsuario=_uiState.value.nombreOCorreo
        else datos.nombreUsuario=_uiState.value.nombreOCorreo


        repo.IniciarSesion(datosInicio = datos, onSuccess = {
            fwt->
                repo.obtenerDatos(authorization = fwt,
                    nombreOCorreo = _uiState.value.nombreOCorreo,
                    onSuccess = {datosUser ->
                        usuarioActual.registraUsuario(
                            usuario = PreferenceDTO(
                                id = datosUser.idUsuario,
                                idioma = datosUser.idioma,
                                modoOscuro = datosUser.modoOscuro,
                                fwt = fwt
                            ),
                            onSuccess = onSuccess,
                            onError= { Log.e("Log", "fallo del config") }
                        )
                        onSuccess()
                    },
                    onError = { Log.e("Log", it) }
                )
        },
        onError = { Log.e("Log", it) }
        )
    }

}
