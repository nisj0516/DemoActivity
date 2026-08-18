package com.demoactivity.compose

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.demoactivity.catalog.DemoStage
import com.demoactivity.ui.theme.AccentCyan
import com.demoactivity.ui.theme.AccentMint
import com.demoactivity.ui.theme.AccentViolet
import kotlinx.coroutines.delay

@Composable
fun WaveRingsDemo() {
    val waves = remember { List(4) { Animatable(0f) } }
    waves.forEachIndexed { index, animatable ->
        LaunchedEffect(animatable) {
            delay(index * 900L)
            animatable.animateTo(
                1f,
                infiniteRepeatable(tween(3600, easing = FastOutLinearInEasing), RepeatMode.Restart),
            )
        }
    }
    DemoStage {
        Box(Modifier.size(180.dp), contentAlignment = Alignment.Center) {
            waves.forEach { wave ->
                val dy = wave.value
                Box(
                    Modifier
                        .size(48.dp)
                        .graphicsLayer {
                            scaleX = 1f + dy * 3.2f
                            scaleY = 1f + dy * 3.2f
                            alpha = 1f - dy
                        }
                        .background(AccentCyan, CircleShape),
                )
            }
            Box(
                Modifier
                    .size(56.dp)
                    .background(Color.White, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.Mic, contentDescription = null, tint = Color.Black)
            }
        }
    }
}

@Composable
fun PacmanDemo() {
    val infinite = rememberInfiniteTransition(label = "pac")
    val mouth by infinite.animateFloat(
        0f,
        40f,
        infiniteRepeatable(tween(420, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "mouth",
    )
    DemoStage {
        Canvas(Modifier.size(140.dp)) {
            drawArc(
                color = Color(0xFFFFE066),
                startAngle = mouth,
                sweepAngle = 360f - mouth * 2f,
                useCenter = true,
            )
            drawCircle(
                color = Color.Black,
                radius = 10.dp.toPx(),
                center = Offset(size.width * 0.62f, size.height * 0.32f),
            )
        }
    }
}

@Composable
fun ThreeBounceDemo() {
    val dots = remember { List(3) { Animatable(0.25f) } }
    dots.forEachIndexed { index, animatable ->
        LaunchedEffect(animatable) {
            delay(index * 160L)
            animatable.animateTo(
                1f,
                infiniteRepeatable(tween(520, easing = FastOutLinearInEasing), RepeatMode.Reverse),
            )
        }
    }
    DemoStage {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            dots.forEach { dot ->
                Box(
                    Modifier
                        .size(28.dp)
                        .scale(dot.value)
                        .alpha(0.35f + dot.value * 0.65f)
                        .background(AccentCyan, CircleShape),
                )
            }
        }
    }
}

@Composable
fun TwinCircleDemo() {
    val infinite = rememberInfiniteTransition(label = "twin")
    val scale by infinite.animateFloat(
        1f,
        2.4f,
        infiniteRepeatable(tween(1100, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "scale",
    )
    DemoStage {
        Row(
            modifier = Modifier
                .size(140.dp)
                .clip(CircleShape)
                .background(AccentViolet),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                Modifier
                    .size(18.dp)
                    .scale(scale)
                    .clip(CircleShape)
                    .background(Color.White),
            )
            Spacer(Modifier.width(10.dp))
            Box(
                Modifier
                    .size(18.dp)
                    .scale(scale)
                    .clip(CircleShape)
                    .background(Color.White),
            )
        }
    }
}

@Composable
fun ClockDemo() {
    val infinite = rememberInfiniteTransition(label = "clock")
    val second by infinite.animateFloat(
        0f,
        1f,
        infiniteRepeatable(tween(1400, easing = LinearEasing)),
        label = "sec",
    )
    val hour by infinite.animateFloat(
        0f,
        1f,
        infiniteRepeatable(tween(9000, easing = LinearEasing)),
        label = "hour",
    )
    DemoStage {
        Canvas(
            Modifier
                .size(160.dp)
                .border(2.dp, Color.White, CircleShape)
                .background(Color.White.copy(alpha = 0.08f), CircleShape),
        ) {
            val middle = Offset(size.minDimension / 2f, size.minDimension / 2f)
            withTransform({ rotate(360f * second, middle) }) {
                drawLine(
                    color = AccentCyan,
                    start = middle,
                    end = Offset(middle.x, 28.dp.toPx()),
                    strokeWidth = 6.dp.toPx(),
                    cap = StrokeCap.Round,
                )
            }
            withTransform({ rotate(360f * hour, middle) }) {
                drawLine(
                    color = Color.White,
                    start = middle,
                    end = Offset(middle.x, 48.dp.toPx()),
                    strokeWidth = 8.dp.toPx(),
                    cap = StrokeCap.Round,
                )
            }
            drawCircle(AccentMint, radius = 6.dp.toPx(), center = middle)
        }
    }
}

@Composable
fun ArcRotationDemo() {
    val infinite = rememberInfiniteTransition(label = "arc")
    val a1 by infinite.animateFloat(
        0f,
        360f,
        infiniteRepeatable(tween(1200, easing = LinearEasing)),
        label = "a1",
    )
    val a2 by infinite.animateFloat(
        180f,
        540f,
        infiniteRepeatable(tween(1200, easing = LinearEasing)),
        label = "a2",
    )
    val inner by infinite.animateFloat(
        28f,
        46f,
        infiniteRepeatable(tween(900, easing = FastOutLinearInEasing), RepeatMode.Reverse),
        label = "inner",
    )
    DemoStage {
        Canvas(Modifier.size(140.dp)) {
            drawCircle(Color.White.copy(alpha = 0.12f), radius = size.minDimension / 2.2f)
            drawArc(
                color = Color.White,
                startAngle = a1,
                sweepAngle = 80f,
                useCenter = false,
                style = Stroke(12f, cap = StrokeCap.Round),
            )
            drawArc(
                color = AccentMint,
                startAngle = a2,
                sweepAngle = 80f,
                useCenter = false,
                style = Stroke(12f, cap = StrokeCap.Round),
            )
            drawCircle(AccentMint, radius = inner)
        }
    }
}
