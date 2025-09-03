package com.example.xoch.screen

import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeDown
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.xoch.R
import kotlinx.coroutines.delay

import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext

@Composable
fun MusicScreen() {
    val context = LocalContext.current

    val songList = listOf(
        Triple(R.raw.cl, "Cielo Lunar", R.drawable.er),
        Triple(R.raw.we, "Gorila", R.drawable.a),
        Triple(R.raw.r, "Relajación", R.drawable.a),
        Triple(R.raw.we, "Relajación", R.drawable.wqq),
        Triple(R.raw.ma, "Música Alegre", R.drawable.app)


    )

    var currentIndex by remember { mutableStateOf(0) }
    var isPlaying by remember { mutableStateOf(false) }
    var volume by remember { mutableStateOf(1.0f) }
    var progress by remember { mutableStateOf(0f) }
    val duration = 100f // Valor simulado de duración

    var mediaPlayer by remember {
        mutableStateOf(MediaPlayer.create(context, songList[currentIndex].first))
    }

    fun playCurrent() {
        mediaPlayer.start()
        mediaPlayer.setVolume(volume, volume)
        isPlaying = true
    }

    fun pauseCurrent() {
        mediaPlayer.pause()
        isPlaying = false
    }

    fun releaseAndCreate(index: Int) {
        mediaPlayer.release()
        mediaPlayer = MediaPlayer.create(context, songList[index].first)
        playCurrent()
    }

    // Progreso simulado
    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            delay(300)
            progress += 1f
            if (progress >= duration) {
                progress = 0f
                currentIndex = (currentIndex + 1) % songList.size
                releaseAndCreate(currentIndex)
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose { mediaPlayer.release() }
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF1A237E), Color(0xFF4A148C))
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "🎵 Reproductor de Música",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(40.dp))

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Zona izquierda
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = songList[currentIndex].third),
                            contentDescription = "Portada canción",
                            modifier = Modifier
                                .size(180.dp)
                                .clip(CircleShape)
                        )

                        Spacer(Modifier.height(12.dp))

                        Text(
                            text = songList[currentIndex].second,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(16.dp))

                        LinearProgressIndicator(
                            progress = progress / duration,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp),
                            color = Color.Cyan,
                            trackColor = Color.White.copy(alpha = 0.3f)
                        )

                        Spacer(Modifier.height(16.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            IconButton(onClick = {
                                currentIndex = (currentIndex - 1 + songList.size) % songList.size
                                progress = 0f
                                releaseAndCreate(currentIndex)
                            }) {
                                Icon(Icons.Filled.SkipPrevious, contentDescription = "Anterior", tint = Color.White)
                            }

                            IconButton(onClick = {
                                if (isPlaying) pauseCurrent() else playCurrent()
                            }) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = "Play/Pause",
                                    tint = Color.White
                                )
                            }

                            IconButton(onClick = {
                                currentIndex = (currentIndex + 1) % songList.size
                                progress = 0f
                                releaseAndCreate(currentIndex)
                            }) {
                                Icon(Icons.Filled.SkipNext, contentDescription = "Siguiente", tint = Color.White)
                            }
                        }
                    }

                    // Zona derecha
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp)
                    ) {
                        Text(
                            "Next in Queue",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(Modifier.height(12.dp))

                        songList.forEachIndexed { index, triple ->
                            Button(
                                onClick = {
                                    mediaPlayer.pause()
                                    progress = 0f
                                    currentIndex = index
                                    releaseAndCreate(index)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B1FA2))
                            ) {
                                Text(text = triple.second, color = Color.White)
                            }
                        }
                    }
                }

                Spacer(Modifier.height(40.dp))

                Text(
                    text = "Volumen: ${(volume * 100).toInt()}%",
                    color = Color.White,
                    fontSize = 18.sp
                )

                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(40.dp)) {
                    IconButton(onClick = {
                        volume = (volume - 0.1f).coerceAtLeast(0.0f)
                        mediaPlayer.setVolume(volume, volume)
                    }) {
                        Icon(Icons.Filled.VolumeDown, contentDescription = "Bajar Volumen", tint = Color.White)
                    }

                    IconButton(onClick = {
                        volume = (volume + 0.1f).coerceAtMost(1.0f)
                        mediaPlayer.setVolume(volume, volume)
                    }) {
                        Icon(Icons.Filled.VolumeUp, contentDescription = "Subir Volumen", tint = Color.White)
                    }
                }
            }
        }
    }
}
