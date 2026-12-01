package com.example.euromapapp.viewModel.Uis

import TarjetaClasificacion
import com.example.euromapapp.R
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionesDTO
import com.example.euromapapp.repositorio.DTO.TipoMapaDTO

data class PaginaJuegoUiState(
    val idMapa: Int = 1,
    val idioma: String = "",
    var correctas: Int = 0,
    var Incorrectas: Int =0,
    var tiempoFinalMs: Long =0
)

data class MainUiState(
    var modoOscuro: Boolean =true,
    val topbarMain: Boolean=false,
    val topbarAccionAtras: Boolean=false,
    val mensaje: String="",
    val idioma: String= "es",
    val logueado: Boolean=false,
    val accionRegreso: () -> Unit={}
)

data class DatosSelccionNivel(
    val idMapa: Int=0,
    val imagen: ByteArray=byteArrayOf()
)
data class PaginaSeleccionNivelUiState(
    val mapas: List<DatosSelccionNivel> = listOf<DatosSelccionNivel>(
        DatosSelccionNivel(idMapa = 1 ),
        ),
    var nombreMapa: String = "",
    var puntuacion: PuntuacionDTO = PuntuacionDTO(
        rango = 'a',
        resultado = "1/10",
        tiempo = "10:10:10")
)

data class PaginaClasificacionUiState(
    val nombremapa: String = "NombreMapa",
    var clasificacion: List<TarjetaClasificacion> = listOf(
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        TarjetaClasificacion(posicion = 1, nombreUsuario = "as", aciertos = "10/10", tiempo= "200"),
        )
)

data class PaginaPerfilUiState(
    val imagenPerfil: ByteArray = byteArrayOf(),
    val nombreUsuario: String="aitana",
    val correoUsuario: String="aitana@gmail.com",
    val tarjetasUsuario: List<PuntuacionesDTO> = listOf(PuntuacionesDTO(rango = 'A', aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        PuntuacionesDTO(rango = 'A', aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        PuntuacionesDTO(rango = 'A', aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        PuntuacionesDTO(rango = 'A', aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        PuntuacionesDTO(rango = 'A', aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        PuntuacionesDTO(rango = 'A', aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        PuntuacionesDTO(rango = 'A', aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        PuntuacionesDTO(rango = 'A', aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        )
)

data class TarjetaDatosPerfilUiState(
    val tipoMapa: String,
    val nombreMapa: String,
    val rango: Char,
    val aciertos: String,
    val tiempo: String
)

data class DatosPaginaLoginUiState(
    var nombreOCorreo: String="",
    var contrasena: String="",
    var contrasenaVisible: Boolean= true
)

data class DatosPaginaRegistroUiState(
    var nombre: String="",
    var correo: String="",
    var contrasena: String="",
    var contrasenaVisible: Boolean= true,
    var imagenPerfil: List<Int> =R.drawable::class.java.fields
        .filter { it.name.startsWith("avatar_") }
        .sortedBy { it.name }
        .map { it.getInt(null) },
    var idiomas: List<String> =listOf("es","en"),
)

data class DatosPaginaCambioDatosUiState(
    var nombre: String="",
    var contrasena: String="",
    var contrasenaVisible: Boolean= true,
    var imagenPerfil: List<Int> =R.drawable::class.java.fields
        .filter { it.name.startsWith("avatar_") }
        .sortedBy { it.name }
        .map { it.getInt(null) },
    var idiomas: List<String> =listOf("es","en"),
)

data class DatosPaginaPrincipalUiState(
    var tipos: List<String> = listOf("Politicos", "Rios")
)

data class DatosTarjetaPrincipal(
    var titulo: String
)
