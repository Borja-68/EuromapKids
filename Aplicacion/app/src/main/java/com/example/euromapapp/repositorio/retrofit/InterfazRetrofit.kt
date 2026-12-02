package com.example.euromapapp.repositorio.retro

import com.example.euromapapp.repositorio.DTO.CreaPuntuacionDTO
import com.example.euromapapp.repositorio.DTO.CreaUsuarioDTO
import com.example.euromapapp.repositorio.DTO.DatosACambiarDTO
import com.example.euromapapp.repositorio.DTO.DatosClasificacionDTOEnvio
import com.example.euromapapp.repositorio.DTO.DatosUsuarioDTO
import com.example.euromapapp.repositorio.DTO.InicioSesionDTO
import com.example.euromapapp.repositorio.DTO.ModificaUsuarioDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionPersonalPorTipoEnvioDTO
import com.example.euromapapp.repositorio.DTO.TipoMapaDTO
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface InicioYregistroInterfazRepo{

    @POST("/euroAPI/usuario/registro")
    fun crearUsuario(@Body dto: CreaUsuarioDTO): Call<String>

    @POST("/euroAPI/usuario/login")
    fun inicioSesion(@Body dto: InicioSesionDTO): Call<String>

    @GET("/euroAPI/usuario/{nombreOCorreo}")
    fun obtenerDatos(@Header("Authorization") authorization: String,@Path("nombreOCorreo") nombreOCorreo: String ): Call<DatosUsuarioDTO>


}


interface CambioDatosYPerfilRepo{

    @PATCH("/euroAPI/usuario/{id}")
    fun modificarDatos(@Header("Authorization") authorization: String, @Path("id") id: Int, @Body dto: ModificaUsuarioDTO): Call<String>


    @GET("/euroAPI/usuario/datos/{id}")
    fun obtenerDatosACambiar(@Header("Authorization") authorization: String,@Path("id") id: Int ): Call<DatosACambiarDTO>

    @GET("/euroAPI/puntuacion/puntuaciones/{nombreUsuario}")
    fun obtenerPuntuaciones(@Header("Authorization") authorization: String,@Path("nombreUsuario") nombre: String ): Call<List<PuntuacionPersonalPorTipoEnvioDTO>>

}

interface PrincipalInterfazRepo{
    @GET("/euroAPI/mapa/tipos")
    fun obtenerTiposMapa(@Header("Authorization") authorization: String): Call<List<String>>
}

interface SeleccionNivelInterfazRepo{
    @GET("/euroAPI/mapa/{tipoMapa}")
    fun obtenerTiposMapa(@Header("Authorization") authorization: String,@Path("tipoMapa") tipo: String): Call<List<TipoMapaDTO>>

    @GET("/euroAPI/nombreMapa/{id}-{idioma}")
    fun obtenerNombreMapa(@Header("Authorization") authorization: String,@Path("id") id: Int,@Path("idioma") idioma: String): Call<String>

    @GET("euroAPI/puntuacion/{idMapa}/{idUsuario}")
    fun obtenerPuntuacionMapa(@Header("Authorization") authorization: String,@Path("idMapa") idMapa: Int,@Path("idUsuario") idUsuario: Int): Call<PuntuacionDTO>

}

interface JuegoRepo{
    @GET("euroAPI/puntuacion/{idMapa}/{idUsuario}")
    fun obtenerPuntuacionMapa(@Header("Authorization") authorization: String,@Path("idMapa") idMapa: Int,@Path("idUsuario") idUsuario: Int): Call<PuntuacionDTO>

    @POST("euroAPI/puntuacion")
    fun crearPuntuacion(@Header("Authorization") authorization: String,@Body dto: CreaPuntuacionDTO): Call<String>

    @PATCH("euroAPI/puntuacion")
    fun modificarPuntuacion(@Header("Authorization") authorization: String,@Body dto: CreaPuntuacionDTO): Call<String>
}

interface ClasificacionRepo{
    @GET("/euroAPI/puntuacion/{idMapa}")
    fun obtenerClasificacion(@Header("Authorization") authorization: String,@Path("idMapa") idMapa: Int): Call<List<DatosClasificacionDTOEnvio>>

  }