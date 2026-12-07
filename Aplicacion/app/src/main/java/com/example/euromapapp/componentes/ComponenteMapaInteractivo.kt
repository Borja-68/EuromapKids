package com.example.euromapapp.componentes

import android.webkit.WebView
import android.webkit.JavascriptInterface
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.viewinterop.AndroidView

/**
 * Crea el mapa interactivo
 * @param idioma indica en que idioma se va a jugar
 * @param mapaNombre aunque se llame así, contiene la id del mapa, sirve para seleccionar el mapa a jugar
*/
@Composable
fun ComponenteMapaInteractivo(
    idioma: String,
    mapaNombre: String,
    modifier: Modifier = Modifier,
    onCorrectas: (Int) -> Unit = {},
    onIncorrectas: (Int) -> Unit = {},
    onTiempoFinalizado: (Long) -> Unit = {}
) {
    val fondo = MaterialTheme.colorScheme.background.toArgb()
    val fondoHexadecimal = "#%06X".format(0xFFFFFF and fondo)
    val principalHexadecimal = "#%06X".format(0xFFFFFF and MaterialTheme.colorScheme.primary.toArgb())
    val onPrincipalHexadecimal = "#%06X".format(0xFFFFFF and MaterialTheme.colorScheme.onPrimary.toArgb())
    val datosHtml = "$idioma|$mapaNombre|$fondoHexadecimal|$principalHexadecimal|$onPrincipalHexadecimal"
    val correctas = rememberUpdatedState(onCorrectas)
    val incorrectas = rememberUpdatedState(onIncorrectas)
    val tiempo = rememberUpdatedState(onTiempoFinalizado)

    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                settings.javaScriptEnabled = true
                settings.allowFileAccess = true
                setBackgroundColor(fondo)
                addJavascriptInterface(object {
                    @JavascriptInterface
                    fun onCorrectas(total: Int) {
                        post { correctas.value(total) }
                    }

                    @JavascriptInterface
                    fun onIncorrectas(total: Int) {
                        post { incorrectas.value(total) }
                    }

                    @JavascriptInterface
                    fun onTiempoFinalizado(tiempoMs: Long) {
                        post { tiempo.value(tiempoMs) }
                    }
                }, "AndroidBridge")
                cargarPagina(
                    this, context.assets, idioma, mapaNombre,
                    fondoHexadecimal, principalHexadecimal, onPrincipalHexadecimal, datosHtml
                )
            }
        },
        update = { webView ->
            if (webView.tag != datosHtml) {
                webView.setBackgroundColor(fondo)
                cargarPagina(
                    webView, webView.context.assets, idioma, mapaNombre,
                    fondoHexadecimal, principalHexadecimal, onPrincipalHexadecimal, datosHtml
                )
            }
        }
    )
}

/**
 * Prepara y carga en el WebView la página del mapa interactivo.
 * Lee desde assets la plantilla HTML y los archivos SVG y JSON del mapa,
 * sustituye los marcadores de contenido e idioma, aplica los colores recibidos
 * y carga el HTML resultante en el WebView.
 * Guarda [pageKey] en la etiqueta del WebView para identificar la página cargada.
 */
private fun cargarPagina(
    webView: WebView,
    assets: android.content.res.AssetManager,
    idioma: String,
    mapaNombre: String,
    backgroundCss: String,
    primaryCss: String,
    onPrimaryCss: String,
    pageKey: String
) {
    val pagina = assets.open("componentes_juego/baseMapa.html")
        .bufferedReader().use { it.readText() }
    val svg = assets.open("datos_mapas/svgs/$mapaNombre.svg")
        .bufferedReader().use { it.readText() }
    val json = assets.open("datos_mapas/jsons/$mapaNombre.json")
        .bufferedReader().use { it.readText() }
    val html = pagina
        .replace("<!--MAP_SVG-->", svg)
        .replace("<!--MAP_JSON-->", json)
        .replace("<!--MAP_LANG-->", idioma)
        .replace(
            "</head>",
            """<style>
                html, body { background-color: $backgroundCss !important; }
                #timer-box, #info-box {
                    background-color: $primaryCss !important;
                    color: $onPrimaryCss !important;
                }
                #timer-box {
                    padding: 10px 20px;
                    border-radius: 8px;
                    box-shadow: 0 2px 4px rgba(0,0,0,0.2);
                }
            </style></head>""".trimIndent()
        )

    webView.tag = pageKey
    webView.loadDataWithBaseURL(
        "file:///android_asset/componentes_juego/",
        html,
        "text/html",
        "UTF-8",
        null
    )
}
