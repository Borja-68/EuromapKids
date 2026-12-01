package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.DatosACambiarDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO
import com.example.euromapapp.repositorio.DTO.TipoMapaDTO

interface InterfazSeleccionDeNivelRepo {
    fun obtenerTiposMapa(
        authorization: String,
        tipo: String,
        onSuccess: (List<TipoMapaDTO>) -> Unit,
        onError: (String) -> Unit
    )

    fun obtenerNombreMapa(
        authorization: String,
        id: Int,
        idioma: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    )

    fun obtenerPuntuacionMapa(
        authorization: String,
        idMapa: Int,
        idUsuario: Int,
        onSuccess: (PuntuacionDTO) -> Unit,
        onError: (String) -> Unit
    )
}