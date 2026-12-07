package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.DatosACambiarDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO
import com.example.euromapapp.repositorio.DTO.TipoMapaDTO

interface InterfazSeleccionDeNivelRepo {
    /**
     * obtiene las imagen e ids de los mapa de un tipo concreto
     */
    fun obtenerTiposMapa(
        authorization: String,
        tipo: String,
        onSuccess: (List<TipoMapaDTO>) -> Unit,
        onError: (String) -> Unit
    )

    /**
     * obtiene el nombre de un mapa segun el idioma
     */
    fun obtenerNombreMapa(
        authorization: String,
        id: Int,
        idioma: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    )

    /**
     * obtiene la puntuacion de el usuario en un mapa
     */
    fun obtenerPuntuacionMapa(
        authorization: String,
        idMapa: Int,
        idUsuario: Int,
        onSuccess: (PuntuacionDTO) -> Unit,
        onError: (String) -> Unit
    )
}