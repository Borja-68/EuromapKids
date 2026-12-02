package com.example.euromapapp.vista.paginas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.euromapapp.componentes.ComponenteListaTarjetasVerticalClasificacion
import com.example.euromapapp.componentes.ComponenteTitulo
import com.example.euromapapp.componentes.DenegarBoton
import com.example.euromapapp.viewModel.vm.PaginaClasificacion

val tamanioCajaClasificacion=500
val tamanioTextoClasificacion=30
@Composable
fun PaginaClasificacion(
    idioma: String,
    idMapa: Int,
    nombreMapa: String,
    paginaClasificacionUi : PaginaClasificacion = viewModel(),
)
{
    LaunchedEffect(paginaClasificacionUi) {
        paginaClasificacionUi.cargar(idMapa)
    }

    val uiState by paginaClasificacionUi.uiState.collectAsState()
    Box(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 24.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(space = 24.dp),
            modifier = Modifier.padding(vertical = 24.dp, horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            ComponenteTitulo(titulo = nombreMapa)
            ComponenteListaTarjetasVerticalClasificacion(
                msjNombre = paginaClasificacionUi.obtenerString("msj_nombre",idioma),
                msjAciertos = paginaClasificacionUi.obtenerString("msj_aciertos",idioma),
                msjTiempo = paginaClasificacionUi.obtenerString("msj_tiempo",idioma),
                tipos = uiState.clasificacion,
                tamanioCaja = tamanioCajaClasificacion,
                tamanio = tamanioTextoClasificacion)


        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PaginaClasificacionPreview() {
    PaginaClasificacion(idioma = "es", idMapa = 4, nombreMapa = "a")
}