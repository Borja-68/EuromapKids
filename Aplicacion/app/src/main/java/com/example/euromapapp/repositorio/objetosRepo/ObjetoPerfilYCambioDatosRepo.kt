package com.example.euromapapp.repositorio.objetosRepo

import com.example.euromapapp.repositorio.ReposRetrofit.PerfilYCambioDatosRemoto
import com.example.euromapapp.repositorio.retrofit.Network

object ObjetoPerfilYCambioDatosRepo {
    val repo = PerfilYCambioDatosRemoto(Network.PerfilYCambio)
}