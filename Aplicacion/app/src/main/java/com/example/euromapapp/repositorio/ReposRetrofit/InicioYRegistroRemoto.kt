package com.example.euromapapp.repositorio.ReposRetrofit

import com.example.euromapapp.repositorio.DTO.CreaUsuarioDTO
import com.example.euromapapp.repositorio.DTO.DatosUsuarioDTO
import com.example.euromapapp.repositorio.DTO.InicioSesionDTO
import com.example.euromapapp.repositorio.Interfaces.InterfazInicioYRegistroRepo
import com.example.euromapapp.repositorio.retro.InicioYregistroInterfazRepo
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class InicioYRegistroRemoto(private val recomendadosRetrofit: InicioYregistroInterfazRepo):
    InterfazInicioYRegistroRepo {
    override fun crearUsuario(
        usuario: CreaUsuarioDTO,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.crearUsuario(usuario)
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

    override fun IniciarSesion(
        datosInicio: InicioSesionDTO,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.inicioSesion(datosInicio)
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
                    onError("Fallo")
                }
            })
    }

    override fun obtenerDatos(
        authorization: String,
        nombreOCorreo: String,
        onSuccess: (DatosUsuarioDTO) -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.obtenerDatos(authorization = "Bearer $authorization", nombreOCorreo = nombreOCorreo)
            .enqueue(object : Callback<DatosUsuarioDTO>{
                override fun onResponse(
                    call: Call<DatosUsuarioDTO>,
                    response: Response<DatosUsuarioDTO>
                ) {
                    if (response.isSuccessful) {
                        onSuccess(response.body()!!)
                    } else {
                        onError("datos no encontrados")
                    }
                }

                override fun onFailure(call: Call<DatosUsuarioDTO>, t: Throwable) {
                    onError("fallo")
                }
            })
    }
}
