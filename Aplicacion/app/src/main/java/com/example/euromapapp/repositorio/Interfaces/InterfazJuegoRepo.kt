package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.CreaPuntuacionDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO

interface InterfazJuegoRepo {
    /**
     * obtiene la puntuación de un usuario de un mapa concreto
     */
    fun obtenerPuntuacionMapa(
        authorization: String,
        idMapa: Int,
        idUsuario: Int,
        onSuccess: () -> Unit,
        onError: () -> Unit
    )

    /**
     * crea una nueva puntuación de un usuario en un mapa
     */
    fun crearPuntuacion(
        authorization: String,
        puntuacion: CreaPuntuacionDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    /**
     * cambia la puntuación de un usuario en un mapa, solo se cambia si es mejor que la previa
     */
    fun modificarPuntuacion(
        authorization: String,
        puntuacion: CreaPuntuacionDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )
}