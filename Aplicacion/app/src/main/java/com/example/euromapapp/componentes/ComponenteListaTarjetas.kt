package com.example.euromapapp.componentes


import ComponenteTarjetaClasificacion
import ComponenteTarjetaHorizontalPersonal
import ComponenteTarjetaHorizontalPrincipal
import TarjetaClasificacion
import TarjetaPrincipal
import TarjetaResultadoPerfil
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.euromapapp.R

/**
 * crea una lista de trajetas que se puede escrolear de manera vertical
 * @param tipos contiene los tipos de mapas que se van a mostrar
 * @param tamanioCaja la altura que tendrá donde se contiene la lista
 * @param tamanio tamaño de las tarjetas de dentro de la lista
 */
@Composable
fun ComponenteListaTarjetasVerticalTipos(
    tipos: List<TarjetaPrincipal>,
    tamanioCaja: Int = 250,
    tamanio: Int = 20
) {

    Box(
        contentAlignment = Alignment.Center
    ) {

        LazyColumn(
            modifier = Modifier
                .padding(all = (tamanio/2.5 ).dp)
                .fillMaxWidth()
                .height(height = tamanioCaja.dp),
            verticalArrangement = Arrangement.spacedBy((tamanio).dp)
        )
        {
            items(tipos) { tipos ->
                ComponenteTarjetaHorizontalPrincipal(
                    contenido = tipos,
                    tamanio = tamanio
                )
            }
        }
    }
}

/**
 * crea una lista de trajetas que se puede escrolear de manera vertical
 * @param clasificacion contiene las puntuaciones de los usuarios de un mapa concreto
 * @param tamanioCaja la altura que tendrá donde se contiene la lista
 * @param tamanio tamaño de las tarjetas de dentro de la lista
 */
@Composable
fun ComponenteListaTarjetasVerticalClasificacion(
    msjNombre: String,
    msjAciertos: String,
    msjTiempo: String,
    clasificacion: List<TarjetaClasificacion>,
    tamanioCaja: Int = 250,
    tamanio: Int = 20
) {

    Box(
        Modifier.background(
            MaterialTheme.colorScheme.onBackground,
            RoundedCornerShape(8.dp)
        )
    ) {

        LazyColumn(
            modifier = Modifier
                .padding(all = (tamanio/2.5 ).dp)
                .fillMaxWidth()
                .height(height = tamanioCaja.dp),
            verticalArrangement = Arrangement.spacedBy((tamanio * 0.3).dp)
        )
        {
            items(clasificacion) { tipos ->
                ComponenteTarjetaClasificacion(
                    msjNombre = msjNombre,
                    msjAciertos = msjAciertos,
                    msjTiempo = msjTiempo,
                    contenido= tipos,
                    tamanio=tamanio
                )
            }
        }
    }
}


/**
 * crea una lista de trajetas que se puede escrolear de manera vertical
 * @param puntuaciones puntuaciones de un usuario
 * @param tamanioCaja la altura que tendrá donde se contiene la lista
 * @param tamanio tamaño de las tarjetas de dentro de la lista
 */
@Composable
fun ComponenteListaTarjetasVerticalPerfil(
    puntuaciones: List<TarjetaResultadoPerfil>,
    tamanioCaja: Int = 250,
    tamanio: Int = 20
) {

    Box(
    ) {

        LazyColumn(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.onBackground)
                .padding(all = (tamanio/2.5 ).dp)
                .fillMaxWidth()
                .height(height = tamanioCaja.dp),
            verticalArrangement = Arrangement.spacedBy((tamanio * 0.3).dp)
        )
        {
            items(puntuaciones) { tipos ->
                ComponenteTarjetaHorizontalPersonal(
                    tipos,
                    tamanio=tamanio
                )
            }
        }
    }
}


@Preview(showSystemUi = true)
@Composable
fun prevComponenteListaTarjetas() {
    val tarjetas: List<TarjetaResultadoPerfil> = listOf(
        TarjetaResultadoPerfil(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        TarjetaResultadoPerfil(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        TarjetaResultadoPerfil(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        TarjetaResultadoPerfil(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        TarjetaResultadoPerfil(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        TarjetaResultadoPerfil(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        TarjetaResultadoPerfil(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10"),
        TarjetaResultadoPerfil(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10")
    )
    val tipos: List<DatosTituloCaja> = listOf(
        DatosTituloCaja("str"),
        DatosTituloCaja("str")
    )
    Column {
        ComponenteListaTarjetasVerticalPerfil(tarjetas)
    }
}