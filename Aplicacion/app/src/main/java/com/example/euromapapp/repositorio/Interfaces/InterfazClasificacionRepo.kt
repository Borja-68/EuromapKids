package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.DatosClasificacionDTOEnvio
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO

interface InterfazClasificacionRepo {
    fun obtenerClasificacionMapa(
        authorization: String,
        idMapa: Int,
        onSuccess: (List<DatosClasificacionDTOEnvio>) -> Unit,
        onError: (String) -> Unit
    )
}