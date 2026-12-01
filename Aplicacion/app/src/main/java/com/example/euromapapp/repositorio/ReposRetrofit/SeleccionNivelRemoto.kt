package com.example.euromapapp.repositorio.ReposRetrofit

import com.example.euromapapp.repositorio.DTO.PuntuacionDTO
import com.example.euromapapp.repositorio.DTO.TipoMapaDTO
import com.example.euromapapp.repositorio.Interfaces.InterfazSeleccionDeNivelRepo
import com.example.euromapapp.repositorio.retro.InicioYregistroInterfazRepo
import com.example.euromapapp.repositorio.retro.SeleccionNivelInterfazRepo
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SeleccionNivelRemoto(private val recomendadosRetrofit: SeleccionNivelInterfazRepo):
    InterfazSeleccionDeNivelRepo {
    override fun obtenerTiposMapa(
        authorization: String,
        tipo: String,
        onSuccess: (List<TipoMapaDTO>) -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.obtenerTiposMapa(
            authorization = "Bearer $authorization",
            tipo = tipo
        )
        .enqueue(object : Callback<List<TipoMapaDTO>>{
            override fun onResponse(
                call: Call<List<TipoMapaDTO>>,
                response: Response<List<TipoMapaDTO>>
            ) {
                if (response.isSuccessful) {
                    onSuccess(response.body()!!)
                } else {
                    onError("sin mapas de esa categoria")
                }
            }

            override fun onFailure(call: Call<List<TipoMapaDTO>>, t: Throwable) {
                onError("fallo")
            }
        })
    }

    override fun obtenerNombreMapa(
        authorization: String,
        id: Int,
        idioma: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.obtenerNombreMapa(
            authorization = "Bearer $authorization",
            idioma = idioma,
            id = id
        )
        .enqueue(object : Callback<String>{
            override fun onResponse(
                call: Call<String>,
                response: Response<String>
            ) {
                if (response.isSuccessful) {
                    onSuccess(response.body()!!)
                } else {
                    onError(response.errorBody()!!.string())
                }
            }

            override fun onFailure(call: Call<String>, t: Throwable) {
                onError("fallo")
            }
        })
    }

    override fun obtenerPuntuacionMapa(
        authorization: String,
        idMapa: Int,
        idUsuario: Int,
        onSuccess: (PuntuacionDTO) -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.obtenerPuntuacionMapa(
            authorization = "Bearer $authorization",
            idMapa = idMapa,
            idUsuario = idUsuario
        )
        .enqueue(object : Callback<PuntuacionDTO>{
            override fun onResponse(
                call: Call<PuntuacionDTO>,
                response: Response<PuntuacionDTO>
            ) {
                if (response.isSuccessful) {
                    onSuccess(response.body()!!)
                } else {
                    onError("no se encontro puntuacion")
                }
            }

            override fun onFailure(call: Call<PuntuacionDTO>, t: Throwable) {
                onError("fallo")
            }
        })
    }
}