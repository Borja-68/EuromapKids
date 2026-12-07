package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.DatosUsuarioDTO

interface InterfazPrincipalRepo {
    /**
     * obtiene los tipos de mapas que hay el la BD
     */
    fun obtenerDatos(
        authorization: String,
        onSuccess: (List<String>) -> Unit,
        onError: (String) -> Unit
    )
}