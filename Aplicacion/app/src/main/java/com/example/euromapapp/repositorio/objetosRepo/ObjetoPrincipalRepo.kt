package com.example.euromapapp.repositorio.objetosRepo

import com.example.euromapapp.repositorio.ReposRetrofit.PrincipalRemoto
import com.example.euromapapp.repositorio.retrofit.Network

object ObjetoPrincipalRepo {
    val repo = PrincipalRemoto(Network.Principal)
}