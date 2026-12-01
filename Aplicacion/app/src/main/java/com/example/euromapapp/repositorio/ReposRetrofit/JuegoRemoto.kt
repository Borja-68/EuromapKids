package com.example.euromapapp.repositorio.ReposRetrofit

import com.example.euromapapp.repositorio.DTO.CreaPuntuacionDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO
import com.example.euromapapp.repositorio.Interfaces.InterfazJuegoRepo
import com.example.euromapapp.repositorio.retro.JuegoRepo
import com.example.euromapapp.repositorio.retro.SeleccionNivelInterfazRepo
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class JuegoRemoto(private val recomendadosRetrofit: JuegoRepo): InterfazJuegoRepo {
    override fun obtenerPuntuacionMapa(
        authorization: String,
        idMapa: Int,
        idUsuario: Int,
        onSuccess: () -> Unit,
        onError: () -> Unit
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
                    onSuccess()
                } else {
                    onError()
                }
            }

            override fun onFailure(call: Call<PuntuacionDTO>, t: Throwable) {
                onError()
            }
        })
    }

    override fun crearPuntuacion(
        authorization: String,
        puntuacion: CreaPuntuacionDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.crearPuntuacion(
            authorization = "Bearer $authorization",
            dto = puntuacion
        )
        .enqueue(object : Callback<String>{
            override fun onResponse(
                call: Call<String>,
                response: Response<String>
            ) {
                if (response.isSuccessful) {
                    onSuccess()
                } else {
                    onError(response.errorBody()!!.string())
                }
            }

            override fun onFailure(call: Call<String>, t: Throwable) {
                onError("fallo")
            }
        })
    }

    override fun modificarPuntuacion(
        authorization: String,
        puntuacion: CreaPuntuacionDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.modificarPuntuacion(
            authorization = "Bearer $authorization",
            dto = puntuacion
        )
        .enqueue(object : Callback<String>{
            override fun onResponse(
                call: Call<String>,
                response: Response<String>
            ) {
                if (response.isSuccessful) {
                    onSuccess()
                } else {
                    onError(response.errorBody()!!.string())
                }
            }

            override fun onFailure(call: Call<String>, t: Throwable) {
                onError("fallo")
            }
        })
    }
}