package com.example.xoch

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp       // if you’re also using dp literals
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.compose.foundation.clickable
import android.net.Uri


@Composable
fun PantallaConfiguracion(navController: NavHostController, themeViewModel: ThemeViewModel){

    val opciones = listOf(
        "📺 Resolución" to "1920x1080 (Full HD)",
        "🌐 Wi-Fi" to "Conectado a 'MiRed5G'",
        "🌎 Idioma" to "Español (México)",
        "🌗 Modo Oscuro" to "Activado",
        "💾 Almacenamiento" to "12.5 GB disponibles",
        "🛠️ Versión del sistema" to "Android TV 13.0"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(32.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = "🔧 Configuración del Sistema",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(32.dp))

            opciones.forEach { (titulo, valor) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {
                            val encodedTitulo = Uri.encode(titulo)
                            val encodedValor = Uri.encode(valor)
                            navController.navigate("detalle_config/$encodedTitulo/$encodedValor")
                        }
                    ,
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = titulo,
                            fontSize = 24.sp,
                            modifier = Modifier.padding(end = 12.dp),
                            color = Color.White
                        )
                        Text(
                            text = valor,
                            fontSize = 18.sp,
                            color = Color.LightGray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = { navController.navigate("home") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333333)),
                modifier = Modifier
                    .width(260.dp)
                    .height(52.dp),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text("Volver al Inicio", fontSize = 18.sp, color = Color.White)
            }
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { themeViewModel.toggleTheme() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF555555)),
                modifier = Modifier
                    .width(260.dp)
                    .height(52.dp),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text("Cambiar Tema", fontSize = 18.sp, color = Color.White)
            }

        }
    }
}
