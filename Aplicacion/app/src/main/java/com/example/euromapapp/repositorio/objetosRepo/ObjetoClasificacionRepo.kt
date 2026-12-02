package com.example.euromapapp.repositorio.objetosRepo

import com.example.euromapapp.repositorio.ReposRetrofit.ClasificacionRemoto
import com.example.euromapapp.repositorio.ReposRetrofit.InicioYRegistroRemoto
import com.example.euromapapp.repositorio.retrofit.Network

object ObjetoClasificacionRepo {
    val repo = ClasificacionRemoto(Network.Clasificacion)
}