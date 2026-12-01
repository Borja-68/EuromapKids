package com.example.euromapapp.viewModel.vm

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import com.example.euromapapp.repositorio.ReposRetrofit.PreferencesRepo
import com.example.euromapapp.repositorio.objetosRepo.ObjetoPerfilYCambioDatosRepo
import com.example.euromapapp.repositorio.objetosRepo.ObjetoPrincipalRepo
import com.example.euromapapp.viewModel.Uis.DatosPaginaPrincipalUiState
import com.example.euromapapp.viewModel.interfaces.RecursosString
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PaginaPrincipalVM(application: Application) : AndroidViewModel(application), RecursosString {
    private val _uiState = MutableStateFlow(DatosPaginaPrincipalUiState())
    val uiState: StateFlow<DatosPaginaPrincipalUiState> = _uiState.asStateFlow()
    override val context: Context
        get() = getApplication<Application>().applicationContext
    val usuarioActual= PreferencesRepo(context!!)

    val repo= ObjetoPrincipalRepo.repo

    fun cargar(){
        val usuario= usuarioActual.getUsuario()
        repo.obtenerDatos(
            authorization = usuario!!.fwt,
            onSuccess = {it->
                _uiState.value = _uiState.value.copy(tipos = it)
            },
            onError = { Log.e("Log", it)}
        )
    }
}
