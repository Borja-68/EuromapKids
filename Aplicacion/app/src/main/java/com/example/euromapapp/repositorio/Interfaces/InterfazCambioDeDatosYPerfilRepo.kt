package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.DatosACambiarDTO
import com.example.euromapapp.repositorio.DTO.ModificaUsuarioDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionPersonalPorTipoEnvioDTO

interface InterfazCambioDeDatosYPerfilRepo {
    /**
     * obtiene todos los datos se pueden cambiar del usuario de la base de datos
     */
    fun obtenerDatosACambiar(
        authorization: String,
        id: Int,
        onSuccess: (DatosACambiarDTO) -> Unit,
        onError: (String) -> Unit
    )

    /**
     * cambia los datos de un usuario
     */
    fun modificarDatos(
        authorization: String,
        id: Int,
        nuevosDatos: ModificaUsuarioDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    /**
     * obtiene todas las puntuaciones de un usuario
     */
    fun obtenerPuntuaciones(
        authorization: String,
        nombre: String,
        onSuccess: (List<PuntuacionPersonalPorTipoEnvioDTO>) -> Unit,
        onError: (String) -> Unit
    )
}