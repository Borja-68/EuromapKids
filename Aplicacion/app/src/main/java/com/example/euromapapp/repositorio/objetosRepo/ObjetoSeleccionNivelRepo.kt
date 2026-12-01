package com.example.euromapapp.repositorio.objetosRepo

import com.example.euromapapp.repositorio.ReposRetrofit.PrincipalRemoto
import com.example.euromapapp.repositorio.ReposRetrofit.SeleccionNivelRemoto
import com.example.euromapapp.repositorio.retrofit.Network

object ObjetoSeleccionNivelRepo {
    val repo = SeleccionNivelRemoto(Network.SeleccionNivel)
}