package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.CreaUsuarioDTO
import com.example.euromapapp.repositorio.DTO.DatosUsuarioDTO
import com.example.euromapapp.repositorio.DTO.InicioSesionDTO

interface InterfazInicioYRegistroRepo {
    fun crearUsuario(
        usuario: CreaUsuarioDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    fun IniciarSesion(
        datosInicio: InicioSesionDTO,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    )
    fun obtenerDatos(
        authorization: String,
        nombreOCorreo: String,
        onSuccess: (DatosUsuarioDTO) -> Unit,
        onError: (String) -> Unit
    )
}