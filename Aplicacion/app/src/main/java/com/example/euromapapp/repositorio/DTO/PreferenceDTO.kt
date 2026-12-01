package com.example.euromapapp.repositorio.DTO
/**
 * objeto que representa todas las preferencias guardadas en el set preference
*/
data class PreferenceDTO(
    var id: Int = 1,
    var idioma: String = "",
    var modoOscuro: Boolean = true,
    var fwt: String = ""


)