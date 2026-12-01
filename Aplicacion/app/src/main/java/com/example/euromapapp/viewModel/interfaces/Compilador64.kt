package com.example.euromapapp.viewModel.interfaces

interface Compilador64 {
    /** Lee los bytes de un recurso drawable (R.drawable...). */
    fun codificarImagen(idImagen: Int): ByteArray
}
