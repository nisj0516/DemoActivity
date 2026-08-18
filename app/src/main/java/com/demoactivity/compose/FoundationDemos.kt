package com.demoactivity.compose

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.rememberSharedContentState
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateColorAsState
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
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demoactivity.catalog.DemoStage
import com.demoactivity.ui.theme.AccentCyan
import com.demoactivity.ui.theme.AccentPink
import com.demoactivity.ui.theme.AccentViolet
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun ContentSizeDemo() {
    var expanded by remember { mutableStateOf(false) }
    val height by animateDpAsState(
        targetValue = if (expanded) 280.dp else 140.dp,
        animationSpec = tween(420, easing = FastOutSlowInEasing),
        label = "cardHeight",
    )
    DemoStage {
        Card(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .height(height)
                .clickable { expanded = !expanded },
            colors = CardDefaults.cardColors(containerColor = AccentViolet),
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("点我展开", color = Color.White, fontWeight = FontWeight.SemiBold)
                if (expanded) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "animateDpAsState 让高度在 140dp 与 280dp 之间过渡。也可以换成 Modifier.animateContentSize()。",
                        color = Color.White.copy(alpha = 0.9f),
                    )
                }
            }
        }
    }
}

@Composable
fun VisibilityDemo() {
    var visible by remember { mutableStateOf(true) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        DemoStage {
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn() + slideInVertically { it / 2 } + scaleIn(initialScale = 0.85f),
                exit = fadeOut() + slideOutVertically { it / 2 },
            ) {
                Box(
                    Modifier
                        .size(140.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .background(AccentPink),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("Hello", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = { visible = !visible }) {
            Text(if (visible) "隐藏" else "显示")
        }
    }
}

@Composable
fun ColorMorphDemo() {
    var dark by remember { mutableStateOf(false) }
    val color by animateColorAsState(
        targetValue = if (dark) Color(0xFF1B1328) else AccentCyan,
        animationSpec = tween(600),
        label = "panel",
    )
    val text by animateColorAsState(
        targetValue = if (dark) AccentCyan else Color(0xFF082026),
        animationSpec = tween(600),
        label = "text",
    )
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        DemoStage {
            Box(
                Modifier
                    .size(180.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(color)
                    .clickable { dark = !dark },
                contentAlignment = Alignment.Center,
            ) {
                Text(if (dark) "夜" else "昼", color = text, fontSize = 36.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("点击色块切换", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun FabSpringDemo() {
    var extended by remember { mutableStateOf(false) }
    val width by animateDpAsState(
        targetValue = if (extended) 168.dp else 64.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "fabW",
    )
    val radius by animateDpAsState(
        targetValue = if (extended) 18.dp else 32.dp,
        animationSpec = spring(),
        label = "fabR",
    )
    DemoStage {
        Box(
            Modifier
                .width(width)
                .height(64.dp)
                .clip(RoundedCornerShape(radius))
                .background(AccentViolet)
                .clickable { extended = !extended },
            contentAlignment = Alignment.Center,
        ) {
            Text(if (extended) "开始创作" else "+", color = Color.White, fontSize = 20.sp)
        }
    }
}

@Composable
fun CounterDemo() {
    var count by remember { mutableIntStateOf(0) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        DemoStage {
            AnimatedContent(
                targetState = count,
                transitionSpec = {
                    val dir = if (targetState > initialState) 1 else -1
                    (slideInVertically { it * dir } + fadeIn()) togetherWith
                        (slideOutVertically { -it * dir } + fadeOut())
                },
                label = "counter",
            ) { value ->
                Text(
                    text = value.toString(),
                    fontSize = 72.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { count-- }) { Text("-") }
            Button(onClick = { count++ }) { Text("+") }
        }
    }
}

private enum class Panel { A, B, C }

@Composable
fun CrossfadeDemo() {
    var panel by remember { mutableStateOf(Panel.A) }
    Column {
        DemoStage {
            Crossfade(targetState = panel, animationSpec = tween(450), label = "panel") { current ->
                val color = when (current) {
                    Panel.A -> AccentViolet
                    Panel.B -> AccentPink
                    Panel.C -> AccentCyan
                }
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(28.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(color),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(current.name, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Row(
            Modifier.fillMaxWidth().padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            Panel.entries.forEach { item ->
                FilterChip(
                    selected = panel == item,
                    onClick = { panel = item },
                    label = { Text(item.name) },
                )
            }
        }
    }
}

@Composable
fun HeartDemo() {
    val infinite = rememberInfiniteTransition(label = "heart")
    val dy by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "dy",
    )
    val travel = with(LocalDensity.current) { 28.dp.toPx() }
    DemoStage {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Filled.Favorite,
                contentDescription = null,
                tint = AccentPink,
                modifier = Modifier
                    .size(96.dp)
                    .graphicsLayer { translationY = dy * travel },
            )
            Spacer(Modifier.height(18.dp))
            Box(
                Modifier
                    .width(48.dp)
                    .height(10.dp)
                    .graphicsLayer {
                        scaleX = 0.45f + dy / 2f
                        alpha = 0.25f + dy / 2f
                    }
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.7f)),
            )
        }
    }
}

@Composable
fun SpinnerDemo() {
    val infinite = rememberInfiniteTransition(label = "spin")
    val angle by infinite.animateFloat(
        0f,
        360f,
        infiniteRepeatable(tween(1100, easing = LinearEasing)),
        label = "angle",
    )
    val hue by infinite.animateFloat(
        0f,
        360f,
        infiniteRepeatable(tween(2400, easing = LinearEasing)),
        label = "hue",
    )
    DemoStage {
        Canvas(Modifier.size(120.dp).graphicsLayer { rotationZ = angle }) {
            drawArc(
                color = Color.hsv(hue % 360f, 0.65f, 1f),
                startAngle = 20f,
                sweepAngle = 250f,
                useCenter = false,
                style = Stroke(width = 14.dp.toPx(), cap = StrokeCap.Round),
            )
        }
    }
}

@Composable
fun SpringDragDemo() {
    val offsetX = remember { Animatable(0f) }
    val offsetY = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    DemoStage {
        Box(
            Modifier
                .offset { IntOffset(offsetX.value.roundToInt(), offsetY.value.roundToInt()) }
                .size(88.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(AccentViolet)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragEnd = {
                            scope.launch {
                                launch { offsetX.animateTo(0f, spring(stiffness = Spring.StiffnessLow)) }
                                launch { offsetY.animateTo(0f, spring(stiffness = Spring.StiffnessLow)) }
                            }
                        },
                        onDrag = { change, drag ->
                            change.consume()
                            scope.launch {
                                offsetX.snapTo(offsetX.value + drag.x)
                                offsetY.snapTo(offsetY.value + drag.y)
                            }
                        },
                    )
                },
            contentAlignment = Alignment.Center,
        ) {
            Text("拖我", color = Color.White, fontWeight = FontWeight.SemiBold)
        }
    }
}

private data class EasingLane(val name: String, val easing: Easing)

@Composable
fun EasingDemo() {
    var playToken by remember { mutableIntStateOf(0) }
    val lanes = listOf(
        EasingLane("Linear", LinearEasing),
        EasingLane("FastOutSlowIn", FastOutSlowInEasing),
        EasingLane("LinearOutSlowIn", LinearOutSlowInEasing),
        EasingLane("FastOutLinearIn", FastOutLinearInEasing),
    )
    Column {
        DemoStage {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceEvenly,
            ) {
                lanes.forEach { lane ->
                    EasingRow(lane, playToken)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = { playToken++ }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
            Text("再跑一次")
        }
    }
}

@Composable
private fun EasingRow(lane: EasingLane, playToken: Int) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(playToken) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(1200, easing = lane.easing))
    }
    Column {
        Text(lane.name, style = MaterialTheme.typography.labelLarge)
        Box(
            Modifier
                .fillMaxWidth()
                .height(18.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surface),
        ) {
            Box(
                Modifier
                    .fillMaxWidth(0.12f + progress.value * 0.88f)
                    .height(18.dp)
                    .clip(CircleShape)
                    .background(AccentCyan),
            )
        }
    }
}

@Composable
fun SharedBoundsDemo() {
    var expanded by remember { mutableStateOf(false) }
    SharedTransitionLayout {
        val sharedScope = this
        DemoStage {
            AnimatedContent(targetState = expanded, label = "shared-card") { isExpanded ->
                val visibility = this
                with(sharedScope) {
                    if (!isExpanded) {
                        Box(
                            Modifier
                                .sharedBounds(
                                    sharedContentState = rememberSharedContentState(key = "card"),
                                    animatedVisibilityScope = visibility,
                                )
                                .size(120.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .background(AccentViolet)
                                .clickable { expanded = true },
                            contentAlignment = Alignment.Center,
                        ) {
                            Text("打开", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Box(
                            Modifier
                                .sharedBounds(
                                    sharedContentState = rememberSharedContentState(key = "card"),
                                    animatedVisibilityScope = visibility,
                                )
                                .fillMaxSize()
                                .padding(16.dp)
                                .clip(RoundedCornerShape(28.dp))
                                .background(
                                    Brush.linearGradient(listOf(AccentViolet, AccentPink)),
                                )
                                .clickable { expanded = false },
                            contentAlignment = Alignment.Center,
                        ) {
                            Text("共享边界展开\n点空白收回", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CardFlipDemo() {
    var flipped by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = tween(520, easing = FastOutSlowInEasing),
        label = "flip",
    )
    DemoStage {
        Box(
            Modifier
                .size(width = 200.dp, height = 260.dp)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .clip(RoundedCornerShape(24.dp))
                .background(if (rotation <= 90f) AccentViolet else AccentCyan)
                .clickable { flipped = !flipped },
            contentAlignment = Alignment.Center,
        ) {
            val face = if (rotation <= 90f) "正面" else "背面"
            Text(
                text = face,
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.graphicsLayer {
                    if (rotation > 90f) rotationY = 180f
                },
            )
        }
    }
}
