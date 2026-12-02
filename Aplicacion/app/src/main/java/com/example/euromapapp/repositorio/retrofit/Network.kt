package com.example.euromapapp.repositorio.retrofit

import com.example.euromapapp.repositorio.retro.CambioDatosYPerfilRepo
import com.example.euromapapp.repositorio.retro.ClasificacionRepo
import com.example.euromapapp.repositorio.retro.InicioYregistroInterfazRepo
import com.example.euromapapp.repositorio.retro.JuegoRepo
import com.example.euromapapp.repositorio.retro.PrincipalInterfazRepo
import com.example.euromapapp.repositorio.retro.SeleccionNivelInterfazRepo
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory

object Network {
    private const val BASE_URL = "http://10.0.2.2:5601/"
    val retrofit: Retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(ScalarsConverterFactory.create())
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    val InicioYRegistro: InicioYregistroInterfazRepo = retrofit.create(InicioYregistroInterfazRepo::class.java)
    val PerfilYCambio: CambioDatosYPerfilRepo = retrofit.create(CambioDatosYPerfilRepo::class.java)
    val Principal: PrincipalInterfazRepo = retrofit.create(PrincipalInterfazRepo::class.java)
    val SeleccionNivel: SeleccionNivelInterfazRepo = retrofit.create(SeleccionNivelInterfazRepo::class.java)
    val Juego: JuegoRepo = retrofit.create(JuegoRepo::class.java)
    val Clasificacion: ClasificacionRepo = retrofit.create(ClasificacionRepo::class.java)




}
