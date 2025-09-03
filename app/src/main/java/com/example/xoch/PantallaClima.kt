package com.example.xoch.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ForecastDay(
    val day: String,
    val tempMax: Int,
    val tempMin: Int,
    val precipitation: Double,
    val windSpeed: Int,
    val icon: String
)

val forecastMock = listOf(
    ForecastDay("Sábado", 25, 13, 0.5, 12, "🌤️"),
    ForecastDay("Domingo", 24, 12, 0.0, 10, "☁️"),
    ForecastDay("Lunes", 23, 11, 2.3, 18, "⛅"),
    ForecastDay("Martes", 26, 14, 0.0, 6, "☀️"),
    ForecastDay("Miércoles", 27, 15, 0.0, 4, "☀️"),
    ForecastDay("Jueves", 27, 15, 0.0, 4, "☀️"),
    ForecastDay("Viernes", 27, 15, 0.0, 4, "☀️")
)

@Composable
fun PantallaClima() {
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFFB3E5FC), Color(0xFFE1F5FE)),
                    center = Offset.Zero,
                    radius = 1200f
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Información general
            Text("📍 Puebla", color = Color.Black, fontSize = 26.sp, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceAround,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(horizontalAlignment = Alignment.Start) {
                    Text("Humedad: 70%", color = Color.Black)
                    Text("Lluvia: 30%", color = Color.Black)
                    Text("Viento: 15 km/h", color = Color.Black)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("21°C", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    Text("🌤️", fontSize = 36.sp)
                    Text("Máx: 24°C | Mín: 14°C", fontSize = 14.sp, color = Color.Black)
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text("Sensación: 22°C", color = Color.Black)
                    Text("🌅 6:30 AM", color = Color.Black)
                    Text("🌇 7:15 PM", color = Color.Black)
                }
            }

            Spacer(Modifier.height(30.dp))

            // Pronóstico de días en tarjetas
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(forecastMock) { day ->
                    Column(
                        modifier = Modifier
                            .width(120.dp)
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color(0xFFB3E5FC), Color(0xFFE1F5FE))
                                ),
                                shape = MaterialTheme.shapes.medium
                            )
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(day.day.take(3).uppercase(), color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(day.icon, fontSize = 28.sp)
                        Spacer(Modifier.height(4.dp))
                        Text("${day.tempMin}° / ${day.tempMax}°", fontSize = 14.sp, color = Color.Black)
                        Spacer(Modifier.height(4.dp))
                        Text("🌧️ ${day.precipitation * 10}%", color = Color.Black)
                        Text("💧 67%", color = Color.Black)
                        Text("⬆ ${day.windSpeed} km/h", color = Color.Black)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

        }
    }
}
