package com.demoactivity.compose

import android.os.Build
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demoactivity.catalog.DemoStage
import com.demoactivity.ui.theme.AccentCyan
import com.demoactivity.ui.theme.AccentMint
import com.demoactivity.ui.theme.AccentPink
import com.demoactivity.ui.theme.AccentViolet
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun WaterRippleDemo() {
    val pool = remember { WaterPool(cols = 42, rows = 26) }
    var frame by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        var last = 0L
        var dripAcc = 0f
        while (true) {
            withFrameNanos { now ->
                val dt = if (last == 0L) 0.016f else ((now - last) / 1_000_000_000f).coerceAtMost(0.04f)
                last = now
                dripAcc += dt
                if (dripAcc > 1.6f) {
                    dripAcc = 0f
                    pool.splash(0.25f + Random.nextFloat() * 0.5f, 0.2f + Random.nextFloat() * 0.3f, 1.6f)
                }
                pool.step()
                frame++
            }
        }
    }
    Column {
        DemoStage {
            Canvas(
                Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectTapGestures { tap ->
                            pool.splash(tap.x / size.width, tap.y / size.height, 3.4f)
                        }
                    },
            ) {
                @Suppress("UNUSED_VARIABLE")
                val tick = frame
                val cw = size.width / pool.cols
                val ch = size.height / pool.rows
                val deep = Color(0xFF042033)
                val mid = Color(0xFF0E7490)
                val highlight = Color(0xFFA5F3FC)
                for (y in 0 until pool.rows) {
                    for (x in 0 until pool.cols) {
                        val h = pool.heightAt(x, y)
                        val t = ((h + 1.2f) / 2.4f).coerceIn(0f, 1f)
                        val color = lerpColor(deep, if (h > 0.15f) highlight else mid, t)
                        drawRect(
                            color = color,
                            topLeft = Offset(x * cw, y * ch),
                            size = Size(cw + 1f, ch + 1f),
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("点水面会产生涟漪，并自动落雨滴", style = MaterialTheme.typography.bodyMedium)
    }
}

private class WaterPool(val cols: Int, val rows: Int) {
    private var current = FloatArray(cols * rows)
    private var previous = FloatArray(cols * rows)

    fun heightAt(x: Int, y: Int): Float = current[x + y * cols]

    fun splash(nx: Float, ny: Float, force: Float) {
        val cx = (nx * (cols - 1)).toInt().coerceIn(2, cols - 3)
        val cy = (ny * (rows - 1)).toInt().coerceIn(2, rows - 3)
        for (dy in -1..1) {
            for (dx in -1..1) {
                val falloff = if (dx == 0 && dy == 0) 1f else 0.55f
                previous[(cx + dx) + (cy + dy) * cols] = force * falloff
            }
        }
    }

    fun step() {
        val cols = this.cols
        val rows = this.rows
        val prev = previous
        val curr = current
        for (y in 1 until rows - 1) {
            val row = y * cols
            for (x in 1 until cols - 1) {
                val i = row + x
                val next = (
                    prev[i - 1] + prev[i + 1] + prev[i - cols] + prev[i + cols]
                    ) * 0.5f - curr[i]
                curr[i] = next * 0.985f
            }
        }
        val swap = current
        current = previous
        previous = swap
    }
}

private fun lerpColor(a: Color, b: Color, t: Float): Color {
    return Color(
        red = a.red + (b.red - a.red) * t,
        green = a.green + (b.green - a.green) * t,
        blue = a.blue + (b.blue - a.blue) * t,
        alpha = 1f,
    )
}

private enum class ParticleMode { Fountain, Snow, Sparks }

private class Particle {
    var x = 0f
    var y = 0f
    var vx = 0f
    var vy = 0f
    var life = 0f
    var maxLife = 1f
    var size = 4f
    var color = Color.White
    var active = false
}

@Composable
fun ParticleFieldDemo() {
    var mode by remember { mutableStateOf(ParticleMode.Fountain) }
    val particles = remember { Array(160) { Particle() } }
    var frame by remember { mutableIntStateOf(0) }
    LaunchedEffect(mode) {
        particles.forEach { it.active = false }
        var last = 0L
        while (true) {
            withFrameNanos { now ->
                val dt = if (last == 0L) 0.016f else ((now - last) / 1_000_000_000f).coerceAtMost(0.033f)
                last = now
                repeat(emitCount(mode)) { spawnParticle(particles, mode) }
                particles.forEach { p ->
                    if (!p.active) return@forEach
                    p.life -= dt
                    if (p.life <= 0f) {
                        p.active = false
                        return@forEach
                    }
                    when (mode) {
                        ParticleMode.Fountain -> {
                            p.vy += 1.7f * dt
                            p.vx *= 0.995f
                        }
                        ParticleMode.Snow -> {
                            p.vy += 0.04f * dt
                            p.vx += sin(p.y * 12f) * 0.08f * dt
                        }
                        ParticleMode.Sparks -> {
                            p.vy += 0.55f * dt
                            p.vx *= 0.99f
                            p.vy *= 0.99f
                        }
                    }
                    p.x += p.vx * dt
                    p.y += p.vy * dt
                }
                frame++
            }
        }
    }
    Column {
        DemoStage {
            Canvas(Modifier.fillMaxSize()) {
                @Suppress("UNUSED_VARIABLE")
                val tick = frame
                particles.forEach { p ->
                    if (!p.active) return@forEach
                    val alpha = (p.life / p.maxLife).coerceIn(0f, 1f)
                    drawCircle(
                        color = p.color.copy(alpha = alpha),
                        radius = p.size,
                        center = Offset(p.x * size.width, p.y * size.height),
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ParticleMode.entries.forEach { item ->
                FilterChip(
                    selected = mode == item,
                    onClick = { mode = item },
                    label = { Text(particleLabel(item)) },
                )
            }
        }
    }
}

private fun particleLabel(mode: ParticleMode): String {
    return when (mode) {
        ParticleMode.Fountain -> "喷泉"
        ParticleMode.Snow -> "雪花"
        ParticleMode.Sparks -> "火星"
    }
}

private fun emitCount(mode: ParticleMode): Int {
    return when (mode) {
        ParticleMode.Fountain -> 4
        ParticleMode.Snow -> 2
        ParticleMode.Sparks -> 6
    }
}

private fun spawnParticle(pool: Array<Particle>, mode: ParticleMode) {
    val p = pool.firstOrNull { !it.active } ?: return
    p.active = true
    when (mode) {
        ParticleMode.Fountain -> {
            p.x = 0.5f + (Random.nextFloat() - 0.5f) * 0.06f
            p.y = 0.92f
            p.vx = (Random.nextFloat() - 0.5f) * 0.55f
            p.vy = -0.95f - Random.nextFloat() * 0.45f
            p.size = 3.5f + Random.nextFloat() * 3.5f
            p.color = if (Random.nextFloat() > 0.5f) AccentCyan else AccentMint
            p.maxLife = 1.4f + Random.nextFloat() * 0.6f
        }
        ParticleMode.Snow -> {
            p.x = Random.nextFloat()
            p.y = -0.04f
            p.vx = (Random.nextFloat() - 0.5f) * 0.12f
            p.vy = 0.08f + Random.nextFloat() * 0.08f
            p.size = 2.2f + Random.nextFloat() * 3.2f
            p.color = Color.White
            p.maxLife = 4.5f + Random.nextFloat() * 2f
        }
        ParticleMode.Sparks -> {
            val angle = Random.nextFloat() * (PI * 2.0).toFloat()
            val speed = 0.45f + Random.nextFloat() * 0.7f
            p.x = 0.5f
            p.y = 0.55f
            p.vx = cos(angle) * speed
            p.vy = sin(angle) * speed
            p.size = 2.4f + Random.nextFloat() * 2.8f
            p.color = if (Random.nextFloat() > 0.4f) Color(0xFFFFB74D) else AccentPink
            p.maxLife = 0.55f + Random.nextFloat() * 0.4f
        }
    }
    p.life = p.maxLife
}

@Composable
fun GaussianBlurDemo() {
    var radius by remember { mutableFloatStateOf(18f) }
    var focused by remember { mutableStateOf(false) }
    val animatedRadius by animateDpAsState(
        targetValue = if (focused) 0.dp else radius.dp,
        animationSpec = tween(520),
        label = "blur",
    )
    Column {
        DemoStage {
            Box(Modifier.fillMaxSize()) {
                BlurScene(Modifier.compatBlur(animatedRadius))
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(220.dp, 112.dp)
                        .clip(RoundedCornerShape(22.dp)),
                ) {
                    BlurScene(Modifier.compatBlur(28.dp))
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(Color.White.copy(alpha = 0.14f)),
                    )
                    Text(
                        text = "毛玻璃",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        modifier = Modifier.align(Alignment.Center),
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("背景模糊 ${animatedRadius.value.toInt()} dp · Android 12+ 为高斯模糊")
        Slider(
            value = radius,
            onValueChange = {
                focused = false
                radius = it
            },
            valueRange = 0f..32f,
            modifier = Modifier.fillMaxWidth(),
        )
        FilterChip(
            selected = focused,
            onClick = { focused = !focused },
            label = { Text(if (focused) "已对焦" else "模拟对焦") },
        )
    }
}

@Composable
private fun BlurScene(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFF312E81), AccentViolet, AccentPink, AccentCyan),
                ),
            ),
    ) {
        Box(
            Modifier
                .padding(start = 28.dp, top = 36.dp)
                .size(90.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(AccentMint.copy(alpha = 0.85f)),
        )
        Box(
            Modifier
                .align(Alignment.BottomEnd)
                .padding(28.dp)
                .size(120.dp)
                .clip(RoundedCornerShape(60.dp))
                .background(Color(0xFFFFD166).copy(alpha = 0.9f)),
        )
    }
}

private fun Modifier.compatBlur(radius: Dp): Modifier {
    return if (Build.VERSION.SDK_INT >= 31) {
        blur(radius)
    } else {
        graphicsLayer {
            alpha = 0.78f
            scaleX = 1.03f
            scaleY = 1.03f
        }
    }
}

@Composable
fun MetaballDemo() {
    val infinite = rememberInfiniteTransition(label = "meta")
    val t by infinite.animateFloat(
        0f,
        (2f * PI).toFloat(),
        infiniteRepeatable(tween(9000, easing = LinearEasing)),
        label = "t",
    )
    DemoStage {
        Box(
            Modifier
                .fillMaxSize()
                .background(Color(0xFF050816)),
        ) {
            Canvas(
                Modifier
                    .fillMaxSize()
                    .compatBlur(22.dp),
            ) {
                val blobs = listOf(
                    Offset(size.width * (0.5f + 0.22f * cos(t)), size.height * (0.48f + 0.18f * sin(t))),
                    Offset(size.width * (0.5f + 0.2f * cos(t + 2.1f)), size.height * (0.5f + 0.2f * sin(t * 1.3f))),
                    Offset(size.width * (0.5f + 0.18f * sin(t * 0.8f)), size.height * (0.5f + 0.16f * cos(t + 1.2f))),
                )
                val colors = listOf(AccentCyan, AccentMint, AccentViolet)
                val radii = listOf(size.minDimension * 0.22f, size.minDimension * 0.18f, size.minDimension * 0.2f)
                blobs.forEachIndexed { index, pos ->
                    drawCircle(colors[index], radii[index], pos)
                }
            }
        }
    }
}
