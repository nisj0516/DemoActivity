package com.demoactivity.compose

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demoactivity.catalog.DemoStage
import com.demoactivity.ui.theme.AccentViolet

enum class PresetKind {
    Bounce,
    Shake,
    Pulse,
    FadeIn,
    SlideUp,
    ZoomIn,
    FlipX,
    RubberBand,
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PresetDemo() {
    var kind by remember { mutableStateOf(PresetKind.Bounce) }
    var token by remember { mutableStateOf(0) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        DemoStage {
            PresetBox(kind = kind, token = token)
        }
        Spacer(Modifier.height(12.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            PresetKind.entries.forEach { item ->
                FilterChip(
                    selected = kind == item,
                    onClick = {
                        kind = item
                        token++
                    },
                    label = { Text(item.name) },
                )
            }
        }
    }
}

@Composable
private fun PresetBox(kind: PresetKind, token: Int) {
    val t = remember { Animatable(0f) }
    LaunchedEffect(kind, token) {
        t.snapTo(0f)
        when (kind) {
            PresetKind.Bounce -> t.animateTo(
                1f,
                keyframes {
                    durationMillis = 900
                    0f at 0
                    0.3f at 200 using FastOutSlowInEasing
                    0.55f at 400
                    0.75f at 550
                    0.9f at 700
                    1f at 900
                },
            )
            PresetKind.Shake -> t.animateTo(1f, tween(600, easing = LinearEasing))
            PresetKind.Pulse -> t.animateTo(1f, tween(700, easing = FastOutSlowInEasing))
            PresetKind.FadeIn -> t.animateTo(1f, tween(500))
            PresetKind.SlideUp -> t.animateTo(1f, tween(520, easing = FastOutSlowInEasing))
            PresetKind.ZoomIn -> t.animateTo(1f, tween(480, easing = FastOutSlowInEasing))
            PresetKind.FlipX -> t.animateTo(1f, tween(640, easing = FastOutSlowInEasing))
            PresetKind.RubberBand -> t.animateTo(1f, tween(800, easing = FastOutSlowInEasing))
        }
    }
    val progress = t.value
    Box(
        modifier = Modifier
            .size(160.dp)
            .graphicsLayer { applyPreset(kind, progress) }
            .background(AccentViolet, RoundedCornerShape(28.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text(kind.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(8.dp))
    }
}

private fun GraphicsLayerScope.applyPreset(kind: PresetKind, p: Float) {
    when (kind) {
        PresetKind.Bounce -> {
            val bounceY = when {
                p < 0.3f -> (1f - p / 0.3f) * 80f
                p < 0.55f -> (1f - (p - 0.3f) / 0.25f) * 36f
                p < 0.75f -> (1f - (p - 0.55f) / 0.2f) * 16f
                else -> 0f
            }
            translationY = bounceY
        }
        PresetKind.Shake -> {
            translationX = kotlin.math.sin(p * Math.PI.toFloat() * 8f) * 18f
        }
        PresetKind.Pulse -> {
            val s = 1f + 0.18f * kotlin.math.sin(p * Math.PI.toFloat())
            scaleX = s
            scaleY = s
        }
        PresetKind.FadeIn -> {
            alpha = p
            translationY = (1f - p) * 24f
        }
        PresetKind.SlideUp -> {
            alpha = p
            translationY = (1f - p) * 72f
        }
        PresetKind.ZoomIn -> {
            alpha = p
            scaleX = 0.4f + 0.6f * p
            scaleY = 0.4f + 0.6f * p
        }
        PresetKind.FlipX -> {
            rotationY = 90f * (1f - p)
            cameraDistance = 12f * density
            transformOrigin = TransformOrigin.Center
            alpha = (p * 1.4f).coerceAtMost(1f)
        }
        PresetKind.RubberBand -> {
            val sx = if (p < 0.4f) 1f + p else 1.4f - (p - 0.4f) * 0.66f
            val sy = 2f - sx
            scaleX = sx
            scaleY = sy
        }
    }
}
