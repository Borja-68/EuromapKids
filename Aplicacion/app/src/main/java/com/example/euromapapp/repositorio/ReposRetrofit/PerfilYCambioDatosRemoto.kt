package com.example.euromapapp.repositorio.ReposRetrofit

import com.example.euromapapp.repositorio.DTO.DatosACambiarDTO
import com.example.euromapapp.repositorio.DTO.ModificaUsuarioDTO
import com.example.euromapapp.repositorio.DTO.PuntuacionPersonalPorTipoEnvioDTO
import com.example.euromapapp.repositorio.Interfaces.InterfazCambioDeDatosYPerfilRepo
import com.example.euromapapp.repositorio.retro.CambioDatosYPerfilRepo
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PerfilYCambioDatosRemoto (private val recomendadosRetrofit: CambioDatosYPerfilRepo):
    InterfazCambioDeDatosYPerfilRepo {
    override fun obtenerDatosACambiar(
        authorization: String,
        id: Int,
        onSuccess: (DatosACambiarDTO) -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.obtenerDatosACambiar(authorization = "Bearer $authorization",id = id)
            .enqueue(object : Callback<DatosACambiarDTO>{
                override fun onResponse(
                    call: Call<DatosACambiarDTO>,
                    response: Response<DatosACambiarDTO>
                ) {
                    if (response.isSuccessful) {
                        onSuccess(response.body()!!)
                    } else {
                        onError("datos no encontrados")
                    }
                }
                override fun onFailure(call: Call<DatosACambiarDTO>, t: Throwable) {
                    onError("fallo")
                }
            })
    }

    override fun modificarDatos(
        authorization: String,
        id: Int,
        nuevosDatos: ModificaUsuarioDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.modificarDatos(authorization = "Bearer $authorization",id = id, dto = nuevosDatos)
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

    override fun obtenerPuntuaciones(
        authorization: String,
        nombre: String,
        onSuccess: (List<PuntuacionPersonalPorTipoEnvioDTO>) -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.obtenerPuntuaciones(authorization = "Bearer $authorization", nombre = nombre)
            .enqueue(object : Callback<List<PuntuacionPersonalPorTipoEnvioDTO>>{
                override fun onResponse(
                    call: Call<List<PuntuacionPersonalPorTipoEnvioDTO>>,
                    response: Response<List<PuntuacionPersonalPorTipoEnvioDTO>>
                ) {
                    if (response.isSuccessful) {
                        onSuccess(response.body()!!)
                    } else {
                        onError("algo pasó")
                    }
                }
                override fun onFailure(call: Call<List<PuntuacionPersonalPorTipoEnvioDTO>>, t: Throwable) {
                    onError("fallo")
                }
            })
    }
}