package com.example.euromapapp.repositorio.objetosRepo

import com.example.euromapapp.repositorio.ReposRetrofit.InicioYRegistroRemoto
import com.example.euromapapp.repositorio.retrofit.Network

object ObjetoInicioSesionYRegistroRepo {
    val repo = InicioYRegistroRemoto(Network.InicioYRegistro)
}