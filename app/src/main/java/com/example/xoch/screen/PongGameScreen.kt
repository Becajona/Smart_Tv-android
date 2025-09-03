package com.example.xoch.screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
//import androidx.compose.ui.input.pointer.consume
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.math.min

data class Paddle(val x: Float, val y: Float, val width: Float, val height: Float)
data class Ball(val x: Float, val y: Float, val radius: Float, val vx: Float, val vy: Float)
data class PongState(
    val leftPaddle: Paddle,
    val rightPaddle: Paddle,
    val ball: Ball,
    val leftScore: Int,
    val rightScore: Int
)

fun initialPongState(canvasW: Float, canvasH: Float): PongState {
    val paddleW = canvasW * 0.02f
    val paddleH = canvasH * 0.2f
    val centerX = canvasW / 2f
    val centerY = canvasH / 2f
    return PongState(
        leftPaddle  = Paddle(paddleW, centerY - paddleH / 2f, paddleW, paddleH),
        rightPaddle = Paddle(canvasW - 2 * paddleW, centerY - paddleH / 2f, paddleW, paddleH),
        ball        = Ball(centerX, centerY, min(canvasW, canvasH) * 0.02f, canvasW * 0.005f, canvasH * 0.005f),
        leftScore   = 0,
        rightScore  = 0
    )
}
private fun sign(v: Float) = if (v >= 0f) 1f else -1f

fun PongState.moveBall(canvasW: Float, canvasH: Float): PongState {
    val b = ball
    var newX = b.x + b.vx
    var newY = b.y + b.vy
    var newVx = b.vx
    var newVy = b.vy
    var lScore = leftScore
    var rScore = rightScore

    if (newY - b.radius < 0f || newY + b.radius > canvasH) {
        newVy = -newVy
        newY = if (newY - b.radius < 0f) b.radius else canvasH - b.radius
    }
    if (newX - b.radius < 0f) {
        rScore++
        return resetRound(this.copy(leftScore = lScore, rightScore = rScore), canvasW, canvasH)
    }
    if (newX + b.radius > canvasW) {
        lScore++
        return resetRound(this.copy(leftScore = lScore, rightScore = rScore), canvasW, canvasH)
    }
    listOf(leftPaddle, rightPaddle).forEach { p ->
        val collisionX = newX + b.radius * sign(b.vx)
        if (collisionX in p.x..(p.x + p.width) && newY in p.y..(p.y + p.height)) {
            newVx = -newVx
            val relativeY = (newY - (p.y + p.height / 2f)) / (p.height / 2f)
            newVy = b.vy + relativeY * abs(newVx) * 0.5f
        }
    }
    return copy(
        ball       = b.copy(x = newX, y = newY, vx = newVx, vy = newVy),
        leftScore  = lScore,
        rightScore = rScore
    )
}
private fun resetRound(state: PongState, canvasW: Float, canvasH: Float): PongState {
    val init = initialPongState(canvasW, canvasH)
    return state.copy(
        leftPaddle  = init.leftPaddle,
        rightPaddle = init.rightPaddle,
        ball        = init.ball
    )
}

@Composable
fun PongBoard(state: PongState, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.background(Color.Black)) {
        listOf(state.leftPaddle, state.rightPaddle).forEach { p ->
            drawRect(Color.White, Offset(p.x, p.y), Size(p.width, p.height))
        }
        drawCircle(Color.Yellow, radius = state.ball.radius, center = Offset(state.ball.x, state.ball.y))
        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.WHITE
                textSize = 64f
                textAlign = android.graphics.Paint.Align.CENTER
            }
            drawText(
                "${state.leftScore}  –  ${state.rightScore}",
                size.width / 2f,
                paint.textSize + 16f,
                paint
            )
        }
    }
}

@Composable
fun PongGameScreen(onBack: () -> Unit) {
    var state by remember { mutableStateOf<PongState?>(null) }
    val canvasSize = remember { mutableStateOf(Size.Zero) }
    var isPaused by remember { mutableStateOf(false) }

    BackHandler { onBack() }

    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .align(Alignment.Center)
                .onSizeChanged { canvasSize.value = it.toSize() }
                .pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        state?.let { s ->
                            val halfW = canvasSize.value.width / 2f
                            val p = if (change.position.x < halfW) s.leftPaddle else s.rightPaddle
                            val newY = (p.y + dragAmount.y)
                                .coerceIn(0f, canvasSize.value.height - p.height)
                            state = if (change.position.x < halfW)
                                s.copy(leftPaddle = p.copy(y = newY))
                            else
                                s.copy(rightPaddle = p.copy(y = newY))
                        }
                    }
                }
        ) {
            LaunchedEffect(canvasSize.value) {
                val (w, h) = canvasSize.value
                if (w > 0f && state == null) {
                    state = initialPongState(w, h)
                }
            }
            state?.let { s ->
                LaunchedEffect(s, isPaused) {
                    if (!isPaused) {
                        delay(16L)
                        state = s.moveBall(canvasSize.value.width, canvasSize.value.height)
                    }
                }
                PongBoard(s, Modifier.fillMaxSize())
            }
        }

        state?.let {
            Text(
                text = "${it.leftScore}  –  ${it.rightScore}",
                color = Color.White,
                fontSize = 32.sp,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 16.dp)
            )
        }

        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            IconButton(
                onClick = { isPaused = !isPaused },
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.White.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(
                    imageVector = if (isPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                    contentDescription = "Pausa/Reanudar",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.Red.copy(alpha = 0.7f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Salir",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}