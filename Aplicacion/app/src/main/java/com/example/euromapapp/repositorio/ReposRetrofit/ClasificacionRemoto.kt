package com.example.euromapapp.repositorio.ReposRetrofit

import com.example.euromapapp.repositorio.DTO.DatosClasificacionDTOEnvio
import com.example.euromapapp.repositorio.DTO.PuntuacionDTO
import com.example.euromapapp.repositorio.Interfaces.InterfazClasificacionRepo
import com.example.euromapapp.repositorio.retro.ClasificacionRepo
import com.example.euromapapp.repositorio.retro.InicioYregistroInterfazRepo
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ClasificacionRemoto(private val recomendadosRetrofit: ClasificacionRepo): InterfazClasificacionRepo {
    override fun obtenerClasificacionMapa(
        authorization: String,
        idMapa: Int,
        onSuccess: (List<DatosClasificacionDTOEnvio>) -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.obtenerClasificacion(
            authorization = "Bearer $authorization",
            idMapa = idMapa
        )
        .enqueue(object : Callback<List<DatosClasificacionDTOEnvio>>{
            override fun onResponse(
                call: Call<List<DatosClasificacionDTOEnvio>>,
                response: Response<List<DatosClasificacionDTOEnvio>>
            ) {
                if (response.isSuccessful) {
                    onSuccess(response.body()!!)
                } else {
                    onError("no encontradas")
                }
            }

            override fun onFailure(call: Call<List<DatosClasificacionDTOEnvio>>, t: Throwable) {
                onError("fallo")
            }
        })
    }
}