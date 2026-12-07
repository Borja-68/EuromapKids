package com.example.euromapapp.viewModel.interfaces

interface Compilador64 {
    /**
     *  Lee los bytes de un una imagen de drawable y lo transforma a una cadena de bytes en base 64
     */
    fun codificarImagen(idImagen: Int): ByteArray
}
