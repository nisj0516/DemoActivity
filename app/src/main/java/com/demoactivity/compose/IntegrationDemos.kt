package com.demoactivity.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.demoactivity.R
import com.demoactivity.catalog.DemoStage
import com.demoactivity.ui.theme.AccentCyan
import com.demoactivity.ui.theme.AccentPink
import com.demoactivity.ui.theme.AccentViolet
import soup.compose.material.motion.MaterialFadeThrough
import soup.compose.material.motion.MaterialSharedAxisX
import soup.compose.material.motion.MaterialSharedAxisY
import soup.compose.material.motion.MaterialSharedAxisZ

private enum class MotionPattern {
    SharedX,
    SharedY,
    SharedZ,
    FadeThrough,
}

@Composable
fun MaterialMotionDemo() {
    var pattern by remember { mutableStateOf(MotionPattern.SharedX) }
    var page by remember { mutableIntStateOf(0) }
    val forward = page % 2 == 0
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        DemoStage {
            when (pattern) {
                MotionPattern.SharedX -> MaterialSharedAxisX(targetState = page, forward = forward) { state ->
                    MotionPage(state)
                }
                MotionPattern.SharedY -> MaterialSharedAxisY(targetState = page, forward = forward) { state ->
                    MotionPage(state)
                }
                MotionPattern.SharedZ -> MaterialSharedAxisZ(targetState = page, forward = forward) { state ->
                    MotionPage(state)
                }
                MotionPattern.FadeThrough -> MaterialFadeThrough(targetState = page) { state ->
                    MotionPage(state)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MotionPattern.entries.forEach { item ->
                FilterChip(
                    selected = pattern == item,
                    onClick = { pattern = item },
                    label = { Text(item.name) },
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { page++ }) { Text("切换页面") }
    }
}

@Composable
private fun MotionPage(state: Int) {
    val colors = listOf(AccentViolet, AccentPink, AccentCyan)
    Box(
        Modifier
            .fillMaxSize()
            .padding(28.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(colors[state % colors.size]),
        contentAlignment = Alignment.Center,
    ) {
        Text("Page ${state + 1}", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun LottieDemo() {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = LottieConstants.IterateForever,
    )
    DemoStage {
        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier.size(220.dp),
        )
    }
}
