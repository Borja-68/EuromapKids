package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.CreaPuntuacionDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO

interface InterfazJuegoRepo {
    fun obtenerPuntuacionMapa(
        authorization: String,
        idMapa: Int,
        idUsuario: Int,
        onSuccess: () -> Unit,
        onError: () -> Unit
    )

    fun crearPuntuacion(
        authorization: String,
        puntuacion: CreaPuntuacionDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    fun modificarPuntuacion(
        authorization: String,
        puntuacion: CreaPuntuacionDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )
}