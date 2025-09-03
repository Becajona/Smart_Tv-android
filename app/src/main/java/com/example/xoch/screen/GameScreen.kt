package com.example.xoch.screen

import android.content.Context
import android.media.MediaPlayer
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.xoch.R
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun GameScreen() {
    val context = LocalContext.current

    var playerX by remember { mutableStateOf(0f) }
    var isGameOver by remember { mutableStateOf(false) }
    var isPaused by remember { mutableStateOf(false) }
    var gameKey by remember { mutableStateOf(0) }

    var obstacles by remember { mutableStateOf(List(3) { generateObstacle() }) }

    val sonidoColision = remember { MediaPlayer.create(context, R.raw.colision) }
    val sonidoReinicio = remember { MediaPlayer.create(context, R.raw.reinicio) }

    LaunchedEffect(gameKey) {
        while (!isGameOver) {
            delay(16)
            if (!isPaused) {
                obstacles = obstacles.map { (x, y) ->
                    var newY = y + 10f
                    var newX = x
                    if (newY > 800f) {
                        newY = 0f
                        newX = Random.nextFloat() * 600f
                    }

                    if (newY in 700f..750f && playerX + 100f > newX && playerX < newX + 100f) {
                        isGameOver = true
                        sonidoColision.start()
                    }

                    newX to newY
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEAEAEA))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            for ((x, y) in obstacles) {
                drawRect(
                    Color.Red,
                    topLeft = androidx.compose.ui.geometry.Offset(x, y),
                    size = androidx.compose.ui.geometry.Size(100f, 50f)
                )
            }
        }

        Image(
            painter = painterResource(id = R.drawable.crr),
            contentDescription = "Carro",
            modifier = Modifier
                .size(100.dp, 50.dp)
                .absoluteOffset(x = playerX.dp, y = 750.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { isPaused = !isPaused }) {
                    Text(if (isPaused) "▶️ Reanudar" else "⏸️ Pausar", fontSize = 14.sp)
                }
                Button(onClick = {
                    sonidoReinicio.start()
                    playerX = 0f
                    isGameOver = false
                    isPaused = false
                    gameKey++
                    obstacles = List(3) { generateObstacle() }
                }) {
                    Text("🔄 Reiniciar", fontSize = 14.sp)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = {
                    if (playerX > 0f) playerX -= 50f
                }) { Text("⬅️", fontSize = 20.sp) }

                Button(onClick = {
                    if (playerX < 500f) playerX += 50f
                }) { Text("➡️", fontSize = 20.sp) }
            }
        }

        if (isGameOver) {
            Text(
                text = "💀 GAME OVER",
                color = Color.Black,
                fontSize = 32.sp,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

private fun generateObstacle(): Pair<Float, Float> {
    val x = Random.nextFloat() * 600f
    val y = Random.nextFloat() * -800f
    return x to y
}
