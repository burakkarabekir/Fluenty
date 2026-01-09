package com.bksd.fluenty.screens.home.presentation.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.fluenty.screens.home.presentation.component.calculateBarPositions
import com.bksd.fluenty.screens.home.presentation.component.drawAmplitudeBars
import com.bksd.fluenty.screens.home.presentation.component.drawProgressOverlay
import com.bksd.fluenty.screens.home.presentation.model.MoodUi
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlin.random.Random

private object EchoPlayBarDefaults {
    val CORNER_RADIUS = CornerRadius(100f)
    const val PREVIEW_PROGRESS = 0.2f
    const val PREVIEW_BAR_COUNT = 15
}

@Composable
fun AudioPlayBar(
    amplitudeBarWidth: Dp,
    amplitudeBarSpacing: Dp,
    powerRatios: ImmutableList<Float>,
    trackColor: Color,
    trackFillColor: Color,
    playerProgress: () -> Float,
    modifier: Modifier = Modifier,
) {
    val clipPath = remember { Path() }
    Canvas(
        modifier = modifier,
    ) {
        clipPath.reset()
        val barData = calculateBarPositions(
            powerRatios = powerRatios,
            amplitudeBarWidth = amplitudeBarWidth.toPx(),
            amplitudeBarSpacing = amplitudeBarSpacing.toPx()
        )
        drawAmplitudeBars(
            barData = barData,
            trackColor = trackColor,
            clipPath = clipPath
        )
        drawProgressOverlay(
            clipPath = clipPath,
            trackFillColor = trackFillColor,
            progress = playerProgress()
        )
    }
}

private fun DrawScope.calculateBarPositions(
    powerRatios: List<Float>,
    amplitudeBarWidth: Float,
    amplitudeBarSpacing: Float,
): List<com.bksd.fluenty.screens.home.presentation.component.BarData> {
    return powerRatios.mapIndexed { index, ratio ->
        val height = ratio * size.height
        val xOffset = index * (amplitudeBarWidth + amplitudeBarSpacing)
        val yOffset = center.y - height / 2f

        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.BarData(
            topLeft = Offset(xOffset, yOffset),
            size = Size(amplitudeBarWidth, height)
        )
    }
}

private fun DrawScope.drawAmplitudeBars(
    barData: List<com.bksd.fluenty.screens.home.presentation.component.BarData>,
    trackColor: Color,
    clipPath: Path,
) {
    barData.forEach { bar ->
        val roundRect = RoundRect(
            rect = Rect(offset = bar.topLeft, size = bar.size),
            cornerRadius = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.EchoPlayBarDefaults.CORNER_RADIUS
        )

        clipPath.addRoundRect(roundRect)

        drawRoundRect(
            color = trackColor,
            topLeft = bar.topLeft,
            size = bar.size,
            cornerRadius = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.EchoPlayBarDefaults.CORNER_RADIUS
        )
    }
}

private fun DrawScope.drawProgressOverlay(
    clipPath: Path,
    trackFillColor: Color,
    progress: Float,
) {
    clipPath(clipPath) {
        drawRect(
            color = trackFillColor,
            size = Size(
                width = size.width * progress.coerceIn(0f, 1f),
                height = size.height
            )
        )
    }
}

private data class BarData(
    val topLeft: Offset,
    val size: Size,
)

@Preview
@Composable
private fun Preview() {
    val ratios = remember {
        (1.._root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.EchoPlayBarDefaults.PREVIEW_BAR_COUNT)
            .map { Random.nextFloat() } }
        .toImmutableList()
    FluentyTheme {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.AudioPlayBar(
            amplitudeBarWidth = 3.dp,
            amplitudeBarSpacing = 4.dp,
            trackColor = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.model.MoodUi.SAD.colorSet.desaturated,
            trackFillColor = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.model.MoodUi.SAD.colorSet.vivid,
            playerProgress = { _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.EchoPlayBarDefaults.PREVIEW_PROGRESS },
            powerRatios = ratios,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        )
    }
}