package com.demoactivity.compose

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.demoactivity.catalog.DemoStage
import com.demoactivity.ui.theme.AccentCyan
import com.demoactivity.ui.theme.AccentMint
import com.demoactivity.ui.theme.AccentPink
import com.demoactivity.ui.theme.AccentViolet
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class ConfettiPiece(
    val color: Color,
    val angle: Float,
    val speed: Float,
    val size: Float,
    val spin: Float,
)

@Composable
fun ConfettiDemo() {
    var burstAt by remember { mutableStateOf(0L) }
    val pieces = remember(burstAt) {
        if (burstAt == 0L) {
            emptyList()
        } else {
            val palette = listOf(AccentPink, AccentViolet, AccentCyan, AccentMint, Color(0xFFFFD166))
            List(28) {
                ConfettiPiece(
                    color = palette[it % palette.size],
                    angle = Random.nextFloat() * 360f,
                    speed = 180f + Random.nextFloat() * 240f,
                    size = 8f + Random.nextFloat() * 10f,
                    spin = -12f + Random.nextFloat() * 24f,
                )
            }
        }
    }
    val infinite = rememberInfiniteTransition(label = "confetti")
    val t by infinite.animateFloat(
        0f,
        1f,
        infiniteRepeatable(tween(1100, easing = LinearEasing), RepeatMode.Restart),
        label = "t",
    )
    DemoStage {
        Canvas(
            Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures { burstAt = System.currentTimeMillis() }
                },
        ) {
            drawCircle(Color.White.copy(alpha = 0.06f), radius = 8.dp.toPx(), center = center)
            pieces.forEach { piece ->
                val rad = Math.toRadians(piece.angle.toDouble())
                val dist = piece.speed * t
                val x = center.x + cos(rad).toFloat() * dist
                val y = center.y + sin(rad).toFloat() * dist + 220f * t * t
                drawRect(
                    color = piece.color.copy(alpha = 1f - t),
                    topLeft = Offset(x, y),
                    size = androidx.compose.ui.geometry.Size(piece.size, piece.size * 1.6f),
                )
            }
        }
    }
}

@Composable
fun WaveFieldDemo() {
    val infinite = rememberInfiniteTransition(label = "field")
    val phase by infinite.animateFloat(
        0f,
        (2f * PI).toFloat(),
        infiniteRepeatable(tween(2800, easing = LinearEasing)),
        label = "phase",
    )
    val colors = listOf(AccentCyan.copy(alpha = 0.9f), AccentViolet.copy(alpha = 0.7f), AccentPink.copy(alpha = 0.55f))
    DemoStage {
        Canvas(Modifier.fillMaxSize()) {
            colors.forEachIndexed { layer, color ->
                val path = Path()
                val amp = size.height * (0.08f + layer * 0.03f)
                val yBase = size.height * (0.35f + layer * 0.18f)
                path.moveTo(0f, yBase)
                var x = 0f
                while (x <= size.width) {
                    val y = yBase + sin(x / 70f + phase + layer) * amp
                    path.lineTo(x, y)
                    x += 8f
                }
                drawPath(path, color, style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round))
            }
        }
    }
}
