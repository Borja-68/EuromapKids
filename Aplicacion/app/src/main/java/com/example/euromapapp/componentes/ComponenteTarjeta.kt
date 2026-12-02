import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fitInside
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.euromapapp.R
import com.example.euromapapp.componentes.ComponenteImagenLocal
import kotlin.math.round

/**
 *@param imagen la imagen de la tarjeta
 *@param titulo el titulo de la tarjeta
 *@param accion lo que hara cuando se haga click en la tarjeta
 */
data class Tarjeta(
    val imagen: String="",
    val titulo: String="",
    val accion: () -> Unit = { Log.e("Testeo","tarjeta cliqueada")},
)

data class TarjetaResultadoPerfil(
    val imagen: Int,
    val msjNombre: String="",
    val msjTipo: String="",
    val msjAciertos: String="",
    val msjTiempo: String="",
    val tipo: String="",
    val nombreMapa: String="",
    val aciertos: String="",
    val tiempo: String="",
    val accion: () -> Unit = { Log.e("Testeo","tarjeta cliqueada")},
)

data class TarjetaPrincipal(
    val colorImagen: Color =Color.Transparent,
    val imagen: Int,
    val msjNombreTipo: String="",
    val msjInferior: String="",
    val accion: () -> Unit = { Log.e("Testeo","tarjeta cliqueada")},
)

data class TarjetaClasificacion(
    val posicion: Int = 0,
    val nombreUsuario: String="",
    val aciertos: String="",
    val tiempo: String="",
    val accion: () -> Unit = { Log.e("Testeo","tarjeta cliqueada")},
)
data class TarjetaResultado(
    val msjArriba: String="",
    val msjAciertos: String="",
    val msjTiempo: String="",
    val imagen: Int=0,
    val aciertos: String="",
    val tiempo: String="",
    val accion: () -> Unit = { Log.e("Testeo","tarjeta cliqueada")},
)

/**
 * crea una tarjeta con el contenido en horizontal
 * @param tamanio cambia el tamaño de la imagen y texto de la tarjeta, predefinido a 40
 */
@Composable
fun ComponenteTarjetaHorizontalPersonal(
    contenido: TarjetaResultadoPerfil,
    tamanio: Int = 40
) {
    var cadenaMapa=
        "    "+contenido.msjNombre+": "+contenido.nombreMapa+
        "    "+contenido.msjTipo+": "+contenido.tipo

    var cadenaResultado =
            "    "+contenido.msjAciertos+": "+contenido.aciertos+
            "    "+contenido.msjTiempo+": "+contenido.tiempo
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .background(color = MaterialTheme.colorScheme.primary)
            .padding(horizontal = 4.dp, vertical = 4.dp)
            .fillMaxWidth()
    ) {
        ComponenteImagenLocal(id = contenido.imagen, tamanio = (tamanio*1.5).toInt())
        Column(Modifier.fillMaxWidth()) {
            Text(
                text = cadenaMapa,
                modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                fontSize = (tamanio * 0.5).sp,
                color = MaterialTheme.colorScheme.onPrimary,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1

            )
            Text(
                text = cadenaResultado,
                modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                fontSize = (tamanio * 0.5).sp,
                color = MaterialTheme.colorScheme.onSecondary,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
        }
    }
}



/**
 * crea una tarjeta con el contenido en horizontal
 * @param tamanio cambia el tamaño de la imagen y texto de la tarjeta, predefinido a 40
 */
@Composable
fun ComponenteTarjetaHorizontalPrincipal(
    contenido: TarjetaPrincipal,
    tamanio: Int = 40
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(color = MaterialTheme.colorScheme.secondary)
            .padding(horizontal = 4.dp, vertical = 4.dp)
            .fillMaxWidth()
            .clickable(onClick = contenido.accion)

    ) {
        ComponenteImagenLocal(
            id = contenido.imagen,
            tamanio = (tamanio*1.5).toInt(),
            color = contenido.colorImagen)
        Column(Modifier.fillMaxWidth()) {
            Text(
                text = contenido.msjNombreTipo,
                modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                fontSize = (tamanio * 0.5).sp,
                color = MaterialTheme.colorScheme.onSecondary,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1

            )
            Text(
                text = contenido.msjInferior,
                modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                fontSize = (tamanio * 0.5).sp,
                color = MaterialTheme.colorScheme.onSecondary,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
        }
    }
}

@Composable
fun ComponenteTarjetaClasificacion(
    msjNombre: String,
    msjAciertos: String,
    msjTiempo: String,
    contenido: TarjetaClasificacion,
    tamanio: Int = 40
) {
    val cadenaSuperior="    $msjNombre: "+contenido.nombreUsuario
    val cadena=
            "    $msjAciertos: "+contenido.aciertos+
            "    $msjTiempo: "+contenido.tiempo
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .background(color = MaterialTheme.colorScheme.primary)
            .padding(horizontal = 4.dp, vertical = 4.dp)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .size((tamanio*1.5).dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.onPrimary),
            contentAlignment = Alignment.Center
        ) {
            Text(contenido.posicion.toString(),
                color = MaterialTheme.colorScheme.secondary)
        }
        Column(Modifier.fillMaxWidth()) {
            Text(
                text = cadenaSuperior,
                modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = (tamanio * 0.5).sp,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )

            Text(
                text = cadena,
                modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = (tamanio * 0.5).sp,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
        }
    }
}

@Composable
fun ComponenteTarjetaPuntuacion(
    contenido: TarjetaResultado,
    tamanio: Int = 40
) {
    var aciertos= "----"
    var tiempo= "----"
    if (contenido.aciertos.isNotEmpty()) {
        aciertos=contenido.aciertos
        tiempo=contenido.tiempo
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .background(color = MaterialTheme.colorScheme.primary)
            .padding(horizontal = 4.dp, vertical = 4.dp)
            .fillMaxWidth()) {
        Text(
            text = contenido.msjArriba,
            modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
            fontSize = (tamanio * 0.5).sp,
            color = MaterialTheme.colorScheme.onPrimary,
            overflow = TextOverflow.Visible,
            maxLines = 1,
            textAlign = TextAlign.Left
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            if (contenido.aciertos.isNotEmpty()) {
                ComponenteImagenLocal(id = contenido.imagen, tamanio = ((tamanio*1.5).toInt()))
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = aciertos,
                    modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                    fontSize = (tamanio * 0.5).sp,
                    color = MaterialTheme.colorScheme.onSecondary,
                    overflow = TextOverflow.Visible,
                    maxLines = 1
                )

                Text(
                    text = contenido.msjAciertos,
                    modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                    fontSize = (tamanio * 0.5).sp,
                    color = MaterialTheme.colorScheme.onSecondary,
                    overflow = TextOverflow.Visible,
                    maxLines = 1
                )
            }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = tiempo,
                        modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                        fontSize = (tamanio * 0.5).sp,
                        color = MaterialTheme.colorScheme.onSecondary,
                        overflow = TextOverflow.Visible,
                        maxLines = 1
                    )

                    Text(
                        text = contenido.msjTiempo,
                        modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp),
                        fontSize = (tamanio * 0.5).sp,
                        color = MaterialTheme.colorScheme.onSecondary,
                        overflow = TextOverflow.Visible,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

///**
//* crea una tarjeta con el contenido en vertical
//* @param tamanio cambia el tamaño de la imagen y texto de la tarjeta, predefinido a 40
//*/
//@Composable
//fun ComponenteTarjetaVertical(
//    contenido: Tarjeta,
//    tamanio: Int = 40
//) {
//    Box( modifier = Modifier.clickable(onClick ={contenido.accion()})
//        .background(color = MaterialTheme.colorScheme.secondary)
//        .padding(horizontal = 4.dp,)
//        .width(width = (tamanio*4).dp),
//        contentAlignment = Alignment.Center
//    ){
//        Column (
//            horizontalAlignment = Alignment.CenterHorizontally){
//            ComponenteImagen(id = contenido.imagen, tamanio = (tamanio*4))
//            Text(
//                text = contenido.titulo,
//                modifier = Modifier.padding(horizontal = 4.dp),
//                fontSize = (tamanio).sp,
//                color =MaterialTheme.colorScheme.onSecondary,
//                overflow = TextOverflow.Ellipsis,
//                maxLines = 3
//
//            )
//        }
//    }
//}
//

@Preview
@Composable
fun PrevioTarjHoriz() {
    Column {
    val contenido = TarjetaResultadoPerfil(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", nombreMapa = "asa", tipo = "es", tiempo = "10:10:10")

    val contenidoPuntuacion = TarjetaResultado(imagen = R.drawable.avatar_picaxu, aciertos = "7/10", tiempo = "2:40:22")
        ComponenteTarjetaHorizontalPersonal(contenido)
        ComponenteTarjetaPuntuacion(contenidoPuntuacion)
    }
}
