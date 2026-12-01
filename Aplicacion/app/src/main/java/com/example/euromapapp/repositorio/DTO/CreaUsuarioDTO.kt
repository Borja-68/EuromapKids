package com.example.euromapapp.repositorio.DTO

data class CreaUsuarioDTO (
    val nombreUsuario: String,
    val correoUsuario: String,
    val contrasenaUsuario: String,
    val idioma: String,
    val imagenUsuario: ByteArray,
    val modoOscuro: Boolean
)