package com.demoactivity.compose

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demoactivity.catalog.DemoStage
import com.demoactivity.ui.theme.AccentCyan
import com.demoactivity.ui.theme.AccentViolet

@Composable
fun LiquidGlassDemo() {
    var light by remember { mutableStateOf(Offset(0.62f, 0.28f)) }
    val shine = rememberInfiniteTransition(label = "shine")
    val sweep by shine.animateFloat(
        0f,
        1f,
        infiniteRepeatable(tween(2800, easing = LinearEasing)),
        label = "sweep",
    )
    Column {
        DemoStage {
            Box(
                Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectDragGestures { change, _ ->
                            change.consume()
                            light = Offset(
                                (change.position.x / size.width).coerceIn(0.08f, 0.92f),
                                (change.position.y / size.height).coerceIn(0.08f, 0.92f),
                            )
                        }
                    },
            ) {
                ColorfulScene()
                Box(
                    Modifier
                        .align(Alignment.Center)
                        .size(230.dp, 148.dp)
                        .shadow(18.dp, RoundedCornerShape(28.dp), spotColor = Color.Black.copy(alpha = 0.45f))
                        .clip(RoundedCornerShape(28.dp))
                        .background(Color.White.copy(alpha = 0.12f))
                        .border(1.dp, Color.White.copy(alpha = 0.38f), RoundedCornerShape(28.dp)),
                ) {
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(Color.White.copy(alpha = 0.38f), Color.Transparent),
                                    center = Offset(light.x * 800f, light.y * 500f),
                                    radius = 340f,
                                ),
                            ),
                    )
                    Box(
                        Modifier
                            .fillMaxSize()
                            .graphicsLayer { translationX = (sweep - 0.5f) * 220f }
                            .background(
                                Brush.linearGradient(
                                    listOf(Color.Transparent, Color.White.copy(alpha = 0.22f), Color.Transparent),
                                ),
                            ),
                    )
                    Column(
                        Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text("Liquid Glass", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text("拖动改变高光位置\n拟液态折射与扫光", color = Color.White.copy(alpha = 0.86f), fontSize = 13.sp)
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("控件上的液态玻璃，不是系统窗口模糊", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun GradientBlurDemo() {
    var amount by remember { mutableFloatStateOf(22f) }
    Column {
        DemoStage {
            Box(Modifier.fillMaxSize()) {
                ColorfulScene()
                ColorfulScene(
                    Modifier
                        .compatBlur(amount.dp)
                        .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                        .drawWithContent {
                            drawContent()
                            drawRect(
                                brush = Brush.verticalGradient(
                                    0f to Color.Transparent,
                                    0.35f to Color.Transparent,
                                    1f to Color.Black,
                                ),
                                blendMode = BlendMode.DstIn,
                            )
                        },
                )
                Text(
                    "上清晰 · 下渐变虚化",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp),
                )
            }
        }
        Slider(value = amount, onValueChange = { amount = it }, valueRange = 4f..36f)
    }
}

@Composable
fun WidgetBlurDemo() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        DemoStage {
            Box(Modifier.fillMaxSize()) {
                ColorfulScene()
                Row(
                    Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    WidgetChip(blurred = false, label = "清晰")
                    Box(Modifier.compatBlur(7.dp)) { WidgetChip(blurred = false, label = "整控件") }
                    WidgetChip(blurred = true, label = "仅图标")
                }
            }
        }
        Text("中间整颗芯片模糊，右侧只模糊图标。都是 Modifier 作用在控件上，不是 WindowManager.blur。")
    }
}

@Composable
private fun WidgetChip(blurred: Boolean, label: String) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White.copy(alpha = 0.18f))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            imageVector = if (label == "仅图标") Icons.Filled.Search else Icons.Filled.Star,
            contentDescription = null,
            tint = Color.White,
            modifier = if (blurred) Modifier.compatBlur(8.dp) else Modifier,
        )
        Text(label, color = Color.White, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun DialogBlurShadowDemo() {
    var open by remember { mutableStateOf(false) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        DemoStage {
            Box(Modifier.fillMaxSize()) {
                ColorfulScene()
                if (open) {
                    ColorfulScene(Modifier.compatBlur(18.dp))
                    Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.28f)))
                    Card(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .width(230.dp)
                            .shadow(28.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.7f)),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1B22)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                    ) {
                        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("弹框保持投影", color = Color.White, fontWeight = FontWeight.Bold)
                            Text("背后是场景模糊，卡片本身清晰并带阴影。", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
                            Button(onClick = { open = false }, modifier = Modifier.fillMaxWidth()) {
                                Text("关闭")
                            }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { open = true }, enabled = !open) { Text("打开弹框") }
        Text("Compose 层叠实现，不是系统 Dialog 窗口模糊", style = MaterialTheme.typography.bodyMedium)
    }
}
