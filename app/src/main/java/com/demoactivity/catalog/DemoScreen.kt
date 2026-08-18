package com.demoactivity.catalog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.demoactivity.compose.AppEnterExitDemo
import com.demoactivity.compose.ArcRotationDemo
import com.demoactivity.compose.BouncySheetDemo
import com.demoactivity.compose.CardFlipDemo
import com.demoactivity.compose.ClockDemo
import com.demoactivity.compose.ColorMorphDemo
import com.demoactivity.compose.ConfettiDemo
import com.demoactivity.compose.ContentSizeDemo
import com.demoactivity.compose.CounterDemo
import com.demoactivity.compose.CrossfadeDemo
import com.demoactivity.compose.DepthOfFieldDemo
import com.demoactivity.compose.DialogBlurShadowDemo
import com.demoactivity.compose.DynamicIslandDemo
import com.demoactivity.compose.EasingDemo
import com.demoactivity.compose.FabSpringDemo
import com.demoactivity.compose.GaussianBlurDemo
import com.demoactivity.compose.GradientBlurDemo
import com.demoactivity.compose.HeartDemo
import com.demoactivity.compose.LiquidGlassDemo
import com.demoactivity.compose.LottieDemo
import com.demoactivity.compose.MaterialMotionDemo
import com.demoactivity.compose.MediaGlowDemo
import com.demoactivity.compose.MetaballDemo
import com.demoactivity.compose.PacmanDemo
import com.demoactivity.compose.ParticleFieldDemo
import com.demoactivity.compose.PresetDemo
import com.demoactivity.compose.RadialFabDemo
import com.demoactivity.compose.SharedBoundsDemo
import com.demoactivity.compose.SlideConfirmDemo
import com.demoactivity.compose.SpinnerDemo
import com.demoactivity.compose.SpringDragDemo
import com.demoactivity.compose.SwipeCardsDemo
import com.demoactivity.compose.ThreeBounceDemo
import com.demoactivity.compose.TwinCircleDemo
import com.demoactivity.compose.VisibilityDemo
import com.demoactivity.compose.WaterRippleDemo
import com.demoactivity.compose.WaveFieldDemo
import com.demoactivity.compose.WaveRingsDemo
import com.demoactivity.compose.WidgetBlurDemo
import com.demoactivity.xml.XmlHostDemo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoScreen(
    id: DemoId,
    onBack: () -> Unit,
) {
    val meta = DemoIndex.require(id)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(meta.title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "返回")
                    }
                },
            )
        },
    ) { padding ->
        val scrollable = when (id) {
            DemoId.SwipeCards,
            DemoId.SlideConfirm,
            DemoId.SpringDrag,
            DemoId.Confetti,
            DemoId.RadialFab,
            DemoId.WaterRipple,
            DemoId.ParticleField,
            DemoId.Metaball,
            DemoId.LiquidGlass,
            DemoId.DynamicIsland,
            DemoId.AppEnterExit,
            DemoId.BouncySheet,
            -> false
            DemoId.ContentSize,
            DemoId.Visibility,
            DemoId.ColorMorph,
            DemoId.FabSpring,
            DemoId.Counter,
            DemoId.Crossfade,
            DemoId.Heart,
            DemoId.Spinner,
            DemoId.Easing,
            DemoId.SharedBounds,
            DemoId.CardFlip,
            DemoId.WaveRings,
            DemoId.Pacman,
            DemoId.ThreeBounce,
            DemoId.TwinCircle,
            DemoId.Clock,
            DemoId.ArcRotation,
            DemoId.WaveField,
            DemoId.GaussianBlur,
            DemoId.GradientBlur,
            DemoId.WidgetBlur,
            DemoId.DialogBlurShadow,
            DemoId.DepthOfField,
            DemoId.MediaGlow,
            DemoId.Presets,
            DemoId.MaterialMotion,
            DemoId.Lottie,
            DemoId.XmlView,
            -> true
        }
        val columnModifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .then(if (scrollable) Modifier.verticalScroll(rememberScrollState()) else Modifier)
            .padding(16.dp)
        Column(modifier = columnModifier) {
            Text(meta.subtitle, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(4.dp))
            Text(
                text = "来源 ${meta.sourceName}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            Spacer(Modifier.height(16.dp))
            DemoBody(id)
        }
    }
}

@Composable
private fun DemoBody(id: DemoId) {
    when (id) {
        DemoId.ContentSize -> ContentSizeDemo()
        DemoId.Visibility -> VisibilityDemo()
        DemoId.ColorMorph -> ColorMorphDemo()
        DemoId.FabSpring -> FabSpringDemo()
        DemoId.Counter -> CounterDemo()
        DemoId.Crossfade -> CrossfadeDemo()
        DemoId.Heart -> HeartDemo()
        DemoId.Spinner -> SpinnerDemo()
        DemoId.SpringDrag -> SpringDragDemo()
        DemoId.Easing -> EasingDemo()
        DemoId.SharedBounds -> SharedBoundsDemo()
        DemoId.CardFlip -> CardFlipDemo()
        DemoId.WaveRings -> WaveRingsDemo()
        DemoId.Pacman -> PacmanDemo()
        DemoId.ThreeBounce -> ThreeBounceDemo()
        DemoId.TwinCircle -> TwinCircleDemo()
        DemoId.Clock -> ClockDemo()
        DemoId.ArcRotation -> ArcRotationDemo()
        DemoId.SwipeCards -> SwipeCardsDemo()
        DemoId.SlideConfirm -> SlideConfirmDemo()
        DemoId.RadialFab -> RadialFabDemo()
        DemoId.Confetti -> ConfettiDemo()
        DemoId.WaveField -> WaveFieldDemo()
        DemoId.WaterRipple -> WaterRippleDemo()
        DemoId.ParticleField -> ParticleFieldDemo()
        DemoId.GaussianBlur -> GaussianBlurDemo()
        DemoId.Metaball -> MetaballDemo()
        DemoId.LiquidGlass -> LiquidGlassDemo()
        DemoId.GradientBlur -> GradientBlurDemo()
        DemoId.WidgetBlur -> WidgetBlurDemo()
        DemoId.DialogBlurShadow -> DialogBlurShadowDemo()
        DemoId.DynamicIsland -> DynamicIslandDemo()
        DemoId.DepthOfField -> DepthOfFieldDemo()
        DemoId.AppEnterExit -> AppEnterExitDemo()
        DemoId.BouncySheet -> BouncySheetDemo()
        DemoId.MediaGlow -> MediaGlowDemo()
        DemoId.Presets -> PresetDemo()
        DemoId.MaterialMotion -> MaterialMotionDemo()
        DemoId.Lottie -> LottieDemo()
        DemoId.XmlView -> XmlHostDemo()
    }
}
