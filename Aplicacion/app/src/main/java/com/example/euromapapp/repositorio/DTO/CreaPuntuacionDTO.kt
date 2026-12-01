package com.example.euromapapp.repositorio.DTO

class CreaPuntuacionDTO(
    val idMapa: Int,
    val idUsuario: Int,
    val aciertos: Int,
    val fallos: Int,
    val tiempo: Long
)