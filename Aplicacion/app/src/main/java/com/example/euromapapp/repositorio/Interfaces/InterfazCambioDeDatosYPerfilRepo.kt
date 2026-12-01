package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.DatosACambiarDTO
import com.example.euromapapp.repositorio.DTO.ModificaUsuarioDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionPersonalPorTipoEnvioDTO

interface InterfazCambioDeDatosYPerfilRepo {
    fun obtenerDatosACambiar(
        authorization: String,
        id: Int,
        onSuccess: (DatosACambiarDTO) -> Unit,
        onError: (String) -> Unit
    )

    fun modificarDatos(
        authorization: String,
        id: Int,
        nuevosDatos: ModificaUsuarioDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    fun obtenerPuntuaciones(
        authorization: String,
        nombre: String,
        onSuccess: (List<PuntuacionPersonalPorTipoEnvioDTO>) -> Unit,
        onError: (String) -> Unit
    )
}