package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.CreaUsuarioDTO
import com.example.euromapapp.repositorio.DTO.DatosUsuarioDTO
import com.example.euromapapp.repositorio.DTO.InicioSesionDTO

interface InterfazInicioYRegistroRepo {
    /**
     * crea un nuevo usuario
     */
    fun crearUsuario(
        usuario: CreaUsuarioDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    /**
     * inicia la sasión de un usuario si los creadenciales son correctos
     * y devuelve un fwt
     */
    fun IniciarSesion(
        datosInicio: InicioSesionDTO,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    )

    /**
     * obtiene el identificador y las preferencias del usuario
     */
    fun obtenerDatos(
        authorization: String,
        nombreOCorreo: String,
        onSuccess: (DatosUsuarioDTO) -> Unit,
        onError: (String) -> Unit
    )
}