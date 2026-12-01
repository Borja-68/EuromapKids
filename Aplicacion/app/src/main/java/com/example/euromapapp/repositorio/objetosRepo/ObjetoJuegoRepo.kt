package com.example.euromapapp.repositorio.objetosRepo

import com.example.euromapapp.repositorio.ReposRetrofit.JuegoRemoto
import com.example.euromapapp.repositorio.ReposRetrofit.PerfilYCambioDatosRemoto
import com.example.euromapapp.repositorio.retrofit.Network

object ObjetoJuegoRepo {
    val repo = JuegoRemoto(Network.Juego)
}