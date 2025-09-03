package com.example.xoch.screen


import android.net.Uri
import android.widget.MediaController
import android.widget.VideoView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun VideoPlayerScreen() {
    val context = LocalContext.current
    val videoUrl = "https://www.html5rocks.com/en/tutorials/video/basics/devstories.webm"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(24.dp)
    ) {
        Text(
            text = "🎬 Reproductor de Video",
            color = Color.White,
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        AndroidView(
            factory = {
                val videoView = VideoView(it)
                val uri = Uri.parse(videoUrl)
                videoView.setVideoURI(uri)

                val mediaController = MediaController(it)
                mediaController.setAnchorView(videoView)
                videoView.setMediaController(mediaController)

                videoView.start()
                videoView
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp)
        )
    }
}
