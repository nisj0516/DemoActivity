package com.demoactivity.compose

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.demoactivity.ui.theme.AccentCyan
import com.demoactivity.ui.theme.AccentMint
import com.demoactivity.ui.theme.AccentPink
import com.demoactivity.ui.theme.AccentViolet

fun Modifier.compatBlur(radius: Dp): Modifier {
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
fun ColorfulScene(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFF1B1340), AccentViolet, AccentPink, AccentCyan),
                ),
            ),
    ) {
        Box(
            Modifier
                .padding(start = 24.dp, top = 28.dp)
                .size(88.dp)
                .clip(RoundedCornerShape(26.dp))
                .background(AccentMint.copy(alpha = 0.9f)),
        )
        Box(
            Modifier
                .align(Alignment.BottomEnd)
                .padding(22.dp)
                .size(110.dp)
                .clip(RoundedCornerShape(56.dp))
                .background(Color(0xFFFFD166)),
        )
        Box(
            Modifier
                .align(Alignment.CenterStart)
                .padding(start = 48.dp, top = 72.dp)
                .size(64.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(AccentPink.copy(alpha = 0.85f)),
        )
    }
}
