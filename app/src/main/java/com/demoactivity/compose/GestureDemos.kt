package com.demoactivity.compose

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demoactivity.catalog.DemoStage
import com.demoactivity.ui.theme.AccentMint
import com.demoactivity.ui.theme.AccentPink
import com.demoactivity.ui.theme.AccentViolet
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun SwipeCardsDemo() {
    val colors = listOf(AccentPink, AccentViolet, AccentMint, Color(0xFFFFD166))
    var topIndex by remember { mutableIntStateOf(0) }
    val offsetX = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    DemoStage {
        BoxWithConstraints(
            Modifier
                .fillMaxWidth()
                .height(300.dp),
            contentAlignment = Alignment.Center,
        ) {
            val threshold = constraints.maxWidth * 0.28f
            colors.forEachIndexed { index, color ->
                val relative = index - (topIndex % colors.size)
                if (relative in 0..2) {
                    val isTop = relative == 0
                    Card(
                        modifier = Modifier
                            .width(220.dp)
                            .height(260.dp)
                            .graphicsLayer {
                                translationY = relative * 14f
                                scaleX = 1f - relative * 0.05f
                                scaleY = 1f - relative * 0.05f
                                if (isTop) {
                                    translationX = offsetX.value
                                    rotationZ = offsetX.value * 0.08f
                                }
                            }
                            .then(
                                if (isTop) {
                                    Modifier.pointerInput(topIndex) {
                                        detectDragGestures(
                                            onDragEnd = {
                                                scope.launch {
                                                    if (abs(offsetX.value) > threshold) {
                                                        val target = if (offsetX.value > 0) {
                                                            constraints.maxWidth.toFloat()
                                                        } else {
                                                            -constraints.maxWidth.toFloat()
                                                        }
                                                        offsetX.animateTo(target, tween(240))
                                                        topIndex++
                                                        offsetX.snapTo(0f)
                                                    } else {
                                                        offsetX.animateTo(0f, spring(stiffness = Spring.StiffnessMedium))
                                                    }
                                                }
                                            },
                                            onDrag = { change, drag ->
                                                change.consume()
                                                scope.launch { offsetX.snapTo(offsetX.value + drag.x) }
                                            },
                                        )
                                    }
                                } else {
                                    Modifier
                                },
                            ),
                        colors = CardDefaults.cardColors(containerColor = color),
                        shape = RoundedCornerShape(24.dp),
                    ) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Card ${index + 1}", color = Color.White, fontSize = 22.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SlideConfirmDemo() {
    val width = 280.dp
    val knob = 52.dp
    val maxPx = with(LocalDensity.current) { (width - knob).toPx() }
    val offset = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val confirmed = offset.value > maxPx * 0.92f
    val progress = (offset.value / maxPx).coerceIn(0f, 1f)
    DemoStage {
        Box(
            Modifier
                .width(width)
                .height(knob)
                .clip(RoundedCornerShape(knob))
                .background(if (confirmed) AccentMint else AccentViolet),
        ) {
            Text(
                text = if (confirmed) "已确认" else "滑动确认 →",
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.Center)
                    .alpha(1f - progress),
            )
            Box(
                Modifier
                    .offset { IntOffset(offset.value.roundToInt(), 0) }
                    .size(knob)
                    .padding(4.dp)
                    .shadow(6.dp, CircleShape)
                    .clip(CircleShape)
                    .background(Color.White)
                    .pointerInput(maxPx) {
                        detectHorizontalDragGestures(
                            onDragEnd = {
                                scope.launch {
                                    if (offset.value > maxPx * 0.72f) {
                                        offset.animateTo(maxPx, spring())
                                    } else {
                                        offset.animateTo(0f, spring())
                                    }
                                }
                            },
                            onHorizontalDrag = { change, drag ->
                                change.consume()
                                scope.launch {
                                    offset.snapTo((offset.value + drag).coerceIn(0f, maxPx))
                                }
                            },
                        )
                    },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = if (confirmed) Icons.Filled.Done else Icons.Filled.ArrowForward,
                    contentDescription = null,
                    tint = AccentViolet,
                )
            }
        }
    }
}

private data class FabAction(val icon: ImageVector, val color: Color)

@Composable
fun RadialFabDemo() {
    var open by remember { mutableStateOf(false) }
    val progress by animateFloatAsState(
        targetValue = if (open) 1f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "radial",
    )
    val actions = listOf(
        FabAction(Icons.Filled.Edit, AccentPink),
        FabAction(Icons.Filled.Share, AccentMint),
        FabAction(Icons.Filled.Call, Color(0xFFFFD166)),
    )
    DemoStage {
        Box(Modifier.size(240.dp), contentAlignment = Alignment.Center) {
            actions.forEachIndexed { index, action ->
                val angle = Math.toRadians((-90 + index * 60).toDouble())
                val radius = 88.dp * progress
                Box(
                    Modifier
                        .offset {
                            IntOffset(
                                x = (cos(angle) * radius.toPx()).roundToInt(),
                                y = (sin(angle) * radius.toPx()).roundToInt(),
                            )
                        }
                        .size(48.dp)
                        .graphicsLayer { alpha = progress }
                        .clip(CircleShape)
                        .background(action.color),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(action.icon, contentDescription = null, tint = Color.White)
                }
            }
            Box(
                Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(AccentViolet)
                    .clickable { open = !open },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    Icons.Filled.Add,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.graphicsLayer { rotationZ = 45f * progress },
                )
            }
        }
    }
}
