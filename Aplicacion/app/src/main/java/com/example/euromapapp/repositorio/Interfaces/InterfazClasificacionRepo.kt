package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.DatosClasificacionDTOEnvio
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO

interface InterfazClasificacionRepo {
    /**
     * obtiene todas las puntuaciones de los usuarios,
     * ordenadas de mejor a peor, de un mapa concreto
     */
    fun obtenerClasificacionMapa(
        authorization: String,
        idMapa: Int,
        onSuccess: (List<DatosClasificacionDTOEnvio>) -> Unit,
        onError: (String) -> Unit
    )
}