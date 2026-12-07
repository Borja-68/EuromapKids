package com.example.euromapapp.viewModel.interfaces

interface Decompilador64 {
    /**
     *  Lee una cadena en base64 y lo transforma a una cadena de bytes
     */
    fun decodificarImagen(base64: String): ByteArray
}
