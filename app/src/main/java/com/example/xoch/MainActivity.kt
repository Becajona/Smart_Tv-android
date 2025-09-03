package com.example.xoch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Surface
import androidx.tv.material3.Text
import com.example.xoch.ui.theme.XochTheme

import com.example.xoch.ui.theme.PantallaDetalleConfiguracion
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import com.example.xoch.ui.theme.PantallaClima
import com.example.xoch.screen.MusicScreen
import com.example.xoch.screen.YoutubeScreen
import com.example.xoch.screen.VideoPlayerScreen
import com.example.xoch.screen.GameScreen
import com.example.xoch.screen.PeliculasScreen
import com.example.xoch.screen.DisneyScreen

import com.example.xoch.screen.GaleriaFamiliarScreen

import com.example.xoch.screen.PongGameScreen

import androidx.compose.runtime.Composable
import java.util.*
import androidx.navigation.NavType
import androidx.navigation.navArgument

import androidx.lifecycle.viewmodel.compose.viewModel



import androidx.tv.material3.Text as TvText
import androidx.compose.material3.Text as AppText
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.ui.draw.clip






class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val themeViewModel: ThemeViewModel = viewModel() // ✅ Usa viewModel de Compose
            val isDark = themeViewModel.isDarkTheme.collectAsState().value // ✅ Observa el estado

            XochTheme(darkTheme = isDark) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(if (isDark) Color.Black else Color.White) // Fondo cambia con el tema
                    ) {
                        XochApp(themeViewModel) // ✅ Pásalo a toda la app
                    }
                }
            }
        }
    }
}

@Composable
fun XochApp(themeViewModel: ThemeViewModel = viewModel()) {
    val isDarkTheme by themeViewModel.isDarkTheme.collectAsState()

    // Aplicamos el tema dinámico
    XochTheme(darkTheme = isDarkTheme) {
        val navController = rememberNavController()

        NavHost(navController, startDestination = "inicio") {
            composable("inicio") { PantallaInicio(navController) }
            composable("home") { PantallaPrincipal(navController) }
            composable("galeria") { GaleriaMultimedia(navController) }
            composable("configuracion") { PantallaConfiguracion(navController, themeViewModel) }
            composable("clima") { PantallaClima() }
            composable("musica") { MusicScreen() }
            composable("youtube") { YoutubeScreen() }
            composable("video") { VideoPlayerScreen() }
            composable("juego") { GameScreen() }
            composable("galeriaFamiliar") { GaleriaFamiliarScreen() }

            composable("peliculas") { PeliculasScreen() }
            composable("disney") { DisneyScreen() }
            composable("pong") { PongGameScreen(onBack = { navController.popBackStack() }) }

            // Pantalla de detalle de configuración
            composable(
                "detalle_config/{titulo}/{valor}",
                arguments = listOf(
                    navArgument("titulo") { defaultValue = "Título" },
                    navArgument("valor") { defaultValue = "Valor" }
                )
            ) { backStackEntry ->
                val titulo = backStackEntry.arguments?.getString("titulo") ?: ""
                val valor = backStackEntry.arguments?.getString("valor") ?: ""
                PantallaDetalleConfiguracion(titulo, valor, navController)
            }
        }
    }
}


@Composable
fun PantallaInicio(navController: NavHostController) {
    val dateFormatFecha = remember { SimpleDateFormat("EEE d 'de' MMM", Locale("es", "MX")) }
    val dateFormatHora = remember { SimpleDateFormat("hh:mm:ss a", Locale("es", "MX")) }  // ⏱️ hh:mm:ss
    val zona = TimeZone.getTimeZone("America/Mexico_City")
    dateFormatFecha.timeZone = zona
    dateFormatHora.timeZone = zona

    var fechaHora by remember { mutableStateOf("") }
    val clima = "☀️ Despejado 25°C"

    LaunchedEffect(Unit) {
        while (true) {
            val calendar = Calendar.getInstance(zona)
            val fecha = dateFormatFecha.format(calendar.time)
            val hora = dateFormatHora.format(calendar.time)
                .replace("AM", "a. m.")
                .replace("PM", "p. m.")
            fechaHora = "$fecha   $hora"
            delay(1000) // 🔁 Actualiza cada segundo
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable { navController.navigate("home") }
    ) {
        Image(
            painter = painterResource(id = R.drawable.er),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = clima,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = fechaHora,
                color = Color.White,
                fontSize = 24.sp, // ⏱️ Más grande para mejor visibilidad
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}


@Composable
fun PantallaPrincipal(navController: NavHostController) {
    val dateFormatHora = remember { SimpleDateFormat("hh:mm:ss a", Locale("es", "MX")) }
    val timeZone = TimeZone.getTimeZone("America/Mexico_City")
    dateFormatHora.timeZone = timeZone

    var horaActual by remember { mutableStateOf(dateFormatHora.format(Date())) }
    val clima = "\u2600\ufe0f Despejado, 25\u00b0C"

    LaunchedEffect(Unit) {
        while (true) {
            horaActual = dateFormatHora.format(Date())
                .replace("AM", "a.\u202fm.").replace("PM", "p.\u202fm.")
            delay(1000)
        }
    }

    val menuOpciones = listOf("Inicio", "Destacado gratis", "Buscar", "Configuración")
    val sugerenciasPeliculas = listOf(R.drawable.re, R.drawable.rea,R.drawable.rew, R.drawable.wa)
    val apps = listOf(
        "Netflix" to R.drawable.nt,
        "Disney+" to R.drawable.ds,
        "Roku" to R.drawable.rk,
        "Galería Familiar" to R.drawable.ft,
        "Clima" to R.drawable.wt,
        "Reproductor de Música" to R.drawable.ms,
        "youtube" to R.drawable.yt,
        "Reproductor de Video" to R.drawable.vd,
        "juego" to R.drawable.jg,
        "juego2" to R.drawable.jg
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.wa),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)))

        Row(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(260.dp)
                    .background(Color(0xFF002244).copy(alpha = 0.95f))
                    .padding(24.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    menuOpciones.forEach { opcion ->
                        Text(
                            text = opcion,
                            color = if (opcion == "Inicio") Color.Yellow else Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable {
                                when (opcion) {
                                    "Inicio" -> navController.navigate("home")
                                    "Destacado gratis" -> navController.navigate("peliculas")
                                    "Buscar" -> navController.navigate("youtube")
                                    "Configuración" -> navController.navigate("configuracion")
                                }
                            }
                        )
                    }
                }
                Column {
                    Text(text = clima, color = Color.White, fontSize = 14.sp)
                    Text(text = horaActual, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)
                    .padding(24.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(text = clima, color = Color.White, fontSize = 16.sp)
                        Text(text = horaActual, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "\uD83C\uDFAC Sugerencias para ti",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(sugerenciasPeliculas) { img ->
                        Image(
                            painter = painterResource(id = img),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(width = 220.dp, height = 130.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { navController.navigate("peliculas") }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(apps.chunked(4)) { fila ->
                        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                            fila.forEach { (nombre, imgRes) ->
                                Box(
                                    modifier = Modifier
                                        .size(140.dp)
                                        .background(Color.White.copy(alpha = 0.8f), RoundedCornerShape(16.dp))
                                        .clickable {
                                            when (nombre) {
                                                "Clima" -> navController.navigate("clima")
                                                "Reproductor de Música" -> navController.navigate("musica")
                                                "youtube" -> navController.navigate("youtube")
                                                "Reproductor de Video" -> navController.navigate("video")
                                                "juego" -> navController.navigate("juego")
                                                "Galería Familiar" -> navController.navigate("galeriaFamiliar")
                                                "Disney+" -> navController.navigate("disney")
                                                "juego2" -> navController.navigate("pong")
                                                else -> navController.navigate("galeria")
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Image(
                                            painter = painterResource(id = imgRes),
                                            contentDescription = nombre,
                                            modifier = Modifier.size(60.dp)
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = nombre,
                                            color = Color.White,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Text(
            text = "\u00a9 2025 Jonathan Vega - Todos los derechos reservados",
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 14.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(12.dp)
        )
    }
}















@Composable
fun GaleriaMultimedia(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize().background(Color.Black).padding(64.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Galería Multimedia",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2A4066)
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Descubra nuestra selección curada de películas y series.",
            fontSize = 18.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(48.dp))
        Button(
            onClick = { navController.navigate("home") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2A4066)),
            modifier = Modifier.width(200.dp).height(50.dp)
        ) {
            Text(text = "Regresar al Inicio", color = Color.White, fontSize = 16.sp)
        }
    }
}
