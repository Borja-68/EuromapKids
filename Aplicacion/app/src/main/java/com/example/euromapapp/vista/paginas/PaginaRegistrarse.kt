package com.example.euromapapp.vista.paginas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.euromapapp.componentes.AceptarBoton
import com.example.euromapapp.componentes.BotonesDobleAvanzarLineaImagen
import com.example.euromapapp.componentes.BotonesDobleAvanzarLineaTexto
import com.example.euromapapp.componentes.ComponenteSwitchConTexto
import com.example.euromapapp.componentes.ComponenteTextField
import com.example.euromapapp.componentes.ComponenteTextFieldContrasena
import com.example.euromapapp.componentes.DatosBotonDoblePasaImagen
import com.example.euromapapp.componentes.DatosBotonDoblePasaTexto
import com.example.euromapapp.componentes.DatosSwitch
import com.example.euromapapp.componentes.DatosTextField
import com.example.euromapapp.viewModel.vm.PaginaRegistrarseVM
import com.example.euromapapp.viewModel.vm.MainViewModel

/**
 * Pagina para crear una nueva cuenta
 */


@Composable
fun PaginaRegistrarse(
    main: MainViewModel,
    paginaSignUpUi : PaginaRegistrarseVM = viewModel(),
    onSignUpClick:()-> Unit={}
) {
    val uiState by paginaSignUpUi.uiState.collectAsState()
    val modoOscuroState by main.uiState.collectAsState()

    var posicionImagen by remember { mutableIntStateOf(0) }
    var posicionIdioma by remember { mutableIntStateOf(paginaSignUpUi.obtenerPosicionIdioma(main.getIdioma())) }
    val idioma = uiState.idiomas.get(posicionIdioma)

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
            Column(
                verticalArrangement = Arrangement.spacedBy(space = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally)
            {
                ComponenteTextField(
                    DatosTextField(
                        msjPregunta = paginaSignUpUi.obtenerString(nombre = "mensaje_nombre_usuario_sign_up", idioma = idioma),
                        listaColor = listOf(
                            MaterialTheme.colorScheme.background,
                            MaterialTheme.colorScheme.onBackground,
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.onPrimary
                        ),
                        txtContenido = uiState.nombre,
                        accion = {
                            paginaSignUpUi.setNombre(it)
                        }
                    )
                )
                ComponenteTextField(
                    DatosTextField(
                        msjPregunta = paginaSignUpUi.obtenerString(nombre = "mensaje_correo_usuario_sign_up", idioma = idioma),
                        listaColor = listOf(
                            MaterialTheme.colorScheme.background,
                            MaterialTheme.colorScheme.onBackground,
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.onPrimary
                        ),
                        txtContenido = uiState.correo,
                        accion = {
                            paginaSignUpUi.setCorreo(it)
                        }
                    )
                )
                ComponenteTextFieldContrasena(
                    DatosTextField(
                        msjPregunta = paginaSignUpUi.obtenerString(nombre = "mensaje_contrasena_usuario", idioma = idioma),
                        listaColor = listOf(
                            MaterialTheme.colorScheme.background,
                            MaterialTheme.colorScheme.onBackground,
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.onPrimary
                        ),
                        txtContenido = uiState.contrasena,
                        accion = {
                            paginaSignUpUi.setContrasena(it)
                        }
                    ),
                    onclickIcon = { paginaSignUpUi.setVisibilidad() },
                    visible = uiState.contrasenaVisible
                )

                BotonesDobleAvanzarLineaTexto(datosBotones = DatosBotonDoblePasaTexto(
                    msjBot1 = "<-",
                    msjBot2 = "->",
                    texto = paginaSignUpUi.obtenerString(nombre = "titulo_idioma", idioma = uiState.idiomas.get(posicionIdioma)),
                    accionBoton1 = {
                        posicionIdioma = paginaSignUpUi.idiomaAnterior(posicionIdioma)
                        main.setIdioma(idioma)
                    },
                    accionBoton2 = {
                       posicionIdioma = paginaSignUpUi.idiomaSiguiente(posicionIdioma)
                        main.setIdioma(idioma)
                    }
                ))

                BotonesDobleAvanzarLineaImagen(datosBotones = DatosBotonDoblePasaImagen(
                    msjBot1 = "<-",
                    msjBot2 = "->",
                    imagen = uiState.imagenPerfil.get(posicionImagen),
                    accionBoton1 = {
                       posicionImagen = paginaSignUpUi.imagenAnterior(posicionImagen)
                    },
                    accionBoton2 = {
                       posicionImagen = paginaSignUpUi.imagenSiguiente(posicionImagen)
                    }
                ))

                ComponenteSwitchConTexto(valor = DatosSwitch(
                    valor = modoOscuroState.modoOscuro,
                    accion = {main.setModoOscuro()}),
                    msg = paginaSignUpUi.obtenerString(nombre = "mensaje_modo_oscuro", idioma = idioma)
                )

                AceptarBoton(
                    msj = paginaSignUpUi.obtenerString("mensaje_btn_crear",idioma),
                    accion = {
                        paginaSignUpUi.registrarse(
                            idioma = uiState.idiomas.get(posicionIdioma),
                            modoOscuro = modoOscuroState.modoOscuro,
                            imagen = uiState.imagenPerfil.get(posicionImagen),
                            onSuccess = onSignUpClick,
                            onError = {}
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

        }
    }
}


@Preview(showSystemUi = true)
@Composable
fun PrevSignUp() {
//        PaginaRegistrarse(onItemClick = {}, onSignUpClick = {})
}
