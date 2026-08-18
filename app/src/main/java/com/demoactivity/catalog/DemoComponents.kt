package com.demoactivity.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun DemoStage(
    modifier: Modifier = Modifier,
    height: Dp = 340.dp,
    contentAlignment: Alignment = Alignment.Center,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = contentAlignment,
        content = content,
    )
}

fun DemoCategory.label(): String {
    return when (this) {
        DemoCategory.Foundation -> "Compose 基础 API"
        DemoCategory.Loader -> "加载器 / Canvas"
        DemoCategory.Gesture -> "手势交互"
        DemoCategory.Canvas -> "粒子与场域"
        DemoCategory.Advanced -> "高级效果"
        DemoCategory.System -> "系统级特效"
        DemoCategory.Preset -> "预设动效"
        DemoCategory.Integration -> "第三方库"
        DemoCategory.Xml -> "Java / XML"
    }
}
