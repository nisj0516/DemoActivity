package com.demoactivity.compose

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demoactivity.catalog.DemoStage
import com.demoactivity.ui.theme.AccentCyan
import com.demoactivity.ui.theme.AccentMint
import com.demoactivity.ui.theme.AccentPink
import com.demoactivity.ui.theme.AccentViolet
import kotlinx.coroutines.launch
import kotlin.math.abs

private enum class IslandMode { Compact, Music, Call }

@Composable
fun DynamicIslandDemo() {
    var mode by remember { mutableStateOf(IslandMode.Compact) }
    val width by animateDpAsState(
        targetValue = when (mode) {
            IslandMode.Compact -> 118.dp
            IslandMode.Music -> 196.dp
            IslandMode.Call -> 248.dp
        },
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "islandW",
    )
    val height by animateDpAsState(
        targetValue = when (mode) {
            IslandMode.Compact -> 36.dp
            IslandMode.Music -> 44.dp
            IslandMode.Call -> 72.dp
        },
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "islandH",
    )
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        DemoStage(contentAlignment = Alignment.TopCenter) {
            Box(Modifier.fillMaxSize().background(Color(0xFF0B0B10))) {
                ColorfulScene(Modifier.graphicsLayer { alpha = 0.35f })
                Box(
                    Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 18.dp)
                        .shadow(12.dp, RoundedCornerShape(height))
                        .width(width)
                        .height(height)
                        .clip(RoundedCornerShape(height))
                        .background(Color.Black)
                        .clickable {
                            mode = when (mode) {
                                IslandMode.Compact -> IslandMode.Music
                                IslandMode.Music -> IslandMode.Call
                                IslandMode.Call -> IslandMode.Compact
                            }
                        }
                        .padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    IslandBody(mode)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("点黑胶囊在紧凑 / 播放 / 来电之间变形", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun IslandBody(mode: IslandMode) {
    when (mode) {
        IslandMode.Compact -> Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.size(10.dp).clip(CircleShape).background(AccentMint))
            Box(Modifier.size(10.dp).clip(CircleShape).background(AccentPink))
        }
        IslandMode.Music -> {
            val pulse = rememberInfiniteTransition(label = "bars")
            val h1 by pulse.animateFloat(0.35f, 1f, infiniteRepeatable(tween(240), RepeatMode.Reverse), label = "b1")
            val h2 by pulse.animateFloat(0.5f, 1f, infiniteRepeatable(tween(180), RepeatMode.Reverse), label = "b2")
            val h3 by pulse.animateFloat(0.3f, 0.95f, infiniteRepeatable(tween(300), RepeatMode.Reverse), label = "b3")
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(Modifier.size(26.dp).clip(RoundedCornerShape(6.dp)).background(AccentViolet))
                Text("Neon", color = Color.White, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Row(horizontalArrangement = Arrangement.spacedBy(3.dp), verticalAlignment = Alignment.Bottom) {
                    Box(Modifier.width(3.dp).height((12 * h1).dp).background(AccentMint, CircleShape))
                    Box(Modifier.width(3.dp).height((12 * h2).dp).background(AccentMint, CircleShape))
                    Box(Modifier.width(3.dp).height((12 * h3).dp).background(AccentMint, CircleShape))
                }
            }
        }
        IslandMode.Call -> Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(Modifier.size(36.dp).clip(CircleShape).background(AccentCyan))
                Column {
                    Text("来电", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text("小云", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Filled.Call, null, tint = AccentMint, modifier = Modifier.size(22.dp))
                Icon(Icons.Filled.Close, null, tint = AccentPink, modifier = Modifier.size(22.dp))
            }
        }
    }
}

@Composable
fun DepthOfFieldDemo() {
    var focus by remember { mutableFloatStateOf(1f) }
    Column {
        DemoStage {
            Box(Modifier.fillMaxSize().background(Color(0xFF12101C))) {
                DepthCard(index = 0f, focus = focus, color = AccentViolet, y = 48.dp, label = "远")
                DepthCard(index = 1f, focus = focus, color = AccentPink, y = 118.dp, label = "中")
                DepthCard(index = 2f, focus = focus, color = AccentCyan, y = 188.dp, label = "近")
            }
        }
        Text("对焦平面 ${"%.1f".format(focus)}")
        Slider(value = focus, onValueChange = { focus = it }, valueRange = 0f..2f)
    }
}

@Composable
private fun DepthCard(index: Float, focus: Float, color: Color, y: Dp, label: String) {
    val delta = abs(index - focus)
    val blur = (delta * 12f).dp
    val scale = 1f - delta * 0.08f
    Box(
        Modifier
            .padding(top = y)
            .fillMaxWidth()
            .padding(horizontal = 36.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .compatBlur(blur)
            .clip(RoundedCornerShape(20.dp))
            .background(color)
            .height(72.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(label, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
    }
}

private enum class AppPage { Launcher, App }

@Composable
fun AppEnterExitDemo() {
    var page by remember { mutableStateOf(AppPage.Launcher) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        DemoStage {
            AnimatedContent(
                targetState = page,
                transitionSpec = {
                    if (targetState == AppPage.App) {
                        (scaleIn(initialScale = 0.72f, transformOrigin = TransformOrigin(0.22f, 0.38f), animationSpec = tween(420)) + fadeIn()) togetherWith
                            (scaleOut(targetScale = 1.06f) + fadeOut(tween(220)))
                    } else {
                        (fadeIn(tween(220)) + scaleIn(initialScale = 1.04f)) togetherWith
                            (scaleOut(targetScale = 0.74f, transformOrigin = TransformOrigin(0.22f, 0.38f), animationSpec = tween(380)) + fadeOut())
                    }
                },
                label = "app-open",
                modifier = Modifier.fillMaxSize(),
            ) { current ->
                when (current) {
                    AppPage.Launcher -> Box(Modifier.fillMaxSize().background(Color(0xFF161422)).padding(24.dp)) {
                        Box(
                            Modifier
                                .align(Alignment.CenterStart)
                                .padding(start = 12.dp, top = 8.dp)
                                .size(64.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(AccentViolet)
                                .clickable { page = AppPage.App },
                            contentAlignment = Alignment.Center,
                        ) {
                            Text("App", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Text("点图标打开应用", color = Color.White.copy(alpha = 0.7f), modifier = Modifier.align(Alignment.BottomCenter).padding(12.dp))
                    }
                    AppPage.App -> Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(AccentViolet, AccentPink)))) {
                        Column(Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("应用内页", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(12.dp))
                            Button(onClick = { page = AppPage.Launcher }) { Text("返回桌面") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BouncySheetDemo() {
    val density = LocalDensity.current
    val collapsed = with(density) { 68.dp.toPx() }
    val expanded = with(density) { 250.dp.toPx() }
    val height = remember { Animatable(collapsed) }
    val scope = rememberCoroutineScope()
    Column {
        DemoStage {
            Box(Modifier.fillMaxSize().background(Color(0xFF14121C))) {
                ColorfulScene(Modifier.graphicsLayer { alpha = 0.45f })
                val dim by animateFloatAsState((height.value - collapsed) / (expanded - collapsed), label = "dim")
                Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.35f * dim.coerceIn(0f, 1f))))
                Box(
                    Modifier
                        .align(Alignment.TopCenter)
                        .fillMaxWidth()
                        .height(with(density) { height.value.toDp() })
                        .shadow(16.dp, RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                        .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                        .background(Color(0xFF232033))
                        .pointerInput(collapsed, expanded) {
                            detectVerticalDragGestures(
                                onDragEnd = {
                                    scope.launch {
                                        val mid = (collapsed + expanded) / 2f
                                        val target = if (height.value > mid) expanded else collapsed
                                        height.animateTo(
                                            target,
                                            spring(
                                                dampingRatio = Spring.DampingRatioMediumBouncy,
                                                stiffness = Spring.StiffnessMediumLow,
                                            ),
                                        )
                                    }
                                },
                                onVerticalDrag = { change, drag ->
                                    change.consume()
                                    scope.launch {
                                        val raw = height.value + drag
                                        val next = if (raw > expanded) {
                                            expanded + (raw - expanded) * 0.28f
                                        } else {
                                            raw.coerceAtLeast(collapsed * 0.82f)
                                        }
                                        height.snapTo(next)
                                    }
                                },
                            )
                        },
                ) {
                    Column(
                        Modifier.fillMaxSize().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Box(Modifier.width(42.dp).height(4.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.35f)))
                        Spacer(Modifier.height(12.dp))
                        Text("下拉通知 / 弹框", color = Color.White, fontWeight = FontWeight.Bold)
                        if (height.value > collapsed + 40f) {
                            Spacer(Modifier.height(12.dp))
                            Text("松手会 Q 弹吸附到展开或收起", color = Color.White.copy(alpha = 0.75f), fontSize = 13.sp)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("下拉超过中点吸附展开，带回弹过冲", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun MediaGlowDemo() {
    val infinite = rememberInfiniteTransition(label = "media")
    val beat by infinite.animateFloat(
        0.92f,
        1.12f,
        infiniteRepeatable(tween(520, easing = LinearEasing), RepeatMode.Reverse),
        label = "beat",
    )
    val hue by infinite.animateFloat(0f, 360f, infiniteRepeatable(tween(8000, easing = LinearEasing)), label = "hue")
    val sweep by infinite.animateFloat(-1f, 2f, infiniteRepeatable(tween(2200, easing = LinearEasing)), label = "sweep")
    val glow = Color.hsv(hue % 360f, 0.55f, 1f)
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        DemoStage {
            Box(Modifier.fillMaxSize().background(Color(0xFF09090F)), contentAlignment = Alignment.Center) {
                Box(
                    Modifier
                        .size((210 * beat).dp)
                        .compatBlur(28.dp)
                        .background(glow.copy(alpha = 0.55f), CircleShape),
                )
                Box(
                    Modifier
                        .size(148.dp)
                        .shadow(24.dp, RoundedCornerShape(22.dp), spotColor = glow)
                        .clip(RoundedCornerShape(22.dp))
                        .background(Brush.linearGradient(listOf(AccentViolet, AccentPink))),
                ) {
                    Box(
                        Modifier
                            .fillMaxSize()
                            .graphicsLayer { translationX = sweep * 80.dp.toPx() }
                            .background(
                                Brush.linearGradient(
                                    listOf(Color.Transparent, Color.White.copy(alpha = 0.35f), Color.Transparent),
                                ),
                            ),
                    )
                    Icon(
                        Icons.Filled.PlayArrow,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.align(Alignment.Center).size(56.dp),
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("封面扫光 + 环境光晕随“节拍”呼吸", style = MaterialTheme.typography.bodyMedium)
    }
}
