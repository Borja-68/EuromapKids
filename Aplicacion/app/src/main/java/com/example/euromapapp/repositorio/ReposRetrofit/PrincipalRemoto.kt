package com.example.euromapapp.repositorio.ReposRetrofit

import com.example.euromapapp.repositorio.DTO.DatosUsuarioDTO
import com.example.euromapapp.repositorio.Interfaces.InterfazPrincipalRepo
import com.example.euromapapp.repositorio.retro.CambioDatosYPerfilRepo
import com.example.euromapapp.repositorio.retro.PrincipalInterfazRepo
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PrincipalRemoto(private val recomendadosRetrofit: PrincipalInterfazRepo):
    InterfazPrincipalRepo {
    override fun obtenerDatos(
        authorization: String,
        onSuccess: (List<String>) -> Unit,
        onError: (String) -> Unit
    ) {
        recomendadosRetrofit.obtenerTiposMapa(authorization = "Bearer $authorization")
            .enqueue(object : Callback<List<String>>{
                override fun onResponse(
                    call: Call<List<String>>,
                    response: Response<List<String>>
                ) {
                    if (response.isSuccessful) {
                        onSuccess(response.body()!!)
                    } else {
                        onError("datos no encontrados")
                    }
                }

                override fun onFailure(call: Call<List<String>>, t: Throwable) {
                    onError("fallo")
                }
            })
    }
}