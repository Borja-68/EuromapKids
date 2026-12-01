package com.example.euromapapp.repositorio.Interfaces

import com.example.euromapapp.repositorio.DTO.DatosUsuarioDTO

interface InterfazPrincipalRepo {
    fun obtenerDatos(
        authorization: String,
        onSuccess: (List<String>) -> Unit,
        onError: (String) -> Unit
    )
}