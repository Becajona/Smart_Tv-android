package com.example.xoch.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.xoch.R
import kotlinx.coroutines.delay

@Composable
fun GaleriaFamiliarScreen() {
    // Lista de imágenes (reemplaza con tus imágenes reales en res/drawable)
    val imagenes = listOf(
        R.drawable.qw,
        R.drawable.er,
        R.drawable.re,
        R.drawable.pe,
        R.drawable.wa
    )

    val fondoElegante: Painter = painterResource(id = R.drawable.er) // ← tu imagen elegante de fondo
    var indiceActual by remember { mutableStateOf(0) }
    var slideshowActivo by remember { mutableStateOf(false) }

    // Slideshow automático
    LaunchedEffect(slideshowActivo) {
        while (slideshowActivo) {
            delay(3000)
            indiceActual = (indiceActual + 1) % imagenes.size
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Fondo elegante
        Image(
            painter = fondoElegante,
            contentDescription = "Fondo elegante",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Capa oscura con transparencia (estilo vidrio)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.5f))
        )

        // Contenido principal
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "📸 Galería Familiar",
                color = Color.White,
                fontSize = 28.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                itemsIndexed(imagenes) { index, imageRes ->
                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = "Foto $index",
                        modifier = Modifier
                            .size(if (index == indiceActual) 280.dp else 220.dp)
                            .padding(8.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = {
                    indiceActual = if (indiceActual > 0) indiceActual - 1 else imagenes.lastIndex
                }) {
                    Text("⬅️ Anterior")
                }

                Button(onClick = {
                    slideshowActivo = !slideshowActivo
                }) {
                    Text(if (slideshowActivo) "⏸️ Pausar" else "▶️ Slideshow")
                }

                Button(onClick = {
                    indiceActual = (indiceActual + 1) % imagenes.size
                }) {
                    Text("Siguiente ➡️")
                }
            }
        }
    }
}
