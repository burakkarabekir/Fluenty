package com.bksd.journal.presentation.component.audio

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
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.journal.presentation.model.MoodUi
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlin.random.Random

@Composable
fun AudioLevelBar(
    amplitudeBarWidth: Dp,
    amplitudeBarSpacing: Dp,
    powerRatios: ImmutableList<Float>,
    trackColor: Color,
    trackFillColor: Color,
    cornerRadius: Dp,
    playerProgress: () -> Float,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current

    val barWidthPx = remember(density) { with(density) { amplitudeBarWidth.toPx() } }
    val spacingPx = remember(density) { with(density) { amplitudeBarSpacing.toPx() } }
    val cornerRadiusPx = remember(density) {
        with(density) { CornerRadius(cornerRadius.toPx()) }
    }

    val clipPath = remember { Path() }

    Canvas(modifier = modifier) {
        clipPath.reset()

        val barData = calculateBarPositions(
            powerRatios = powerRatios,
            amplitudeBarWidth = barWidthPx,
            amplitudeBarSpacing = spacingPx
        )

        drawAmplitudeBars(
            barData = barData,
            trackColor = trackColor,
            cornerRadius = cornerRadiusPx,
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
): List<BarData> {
    return powerRatios.mapIndexed { index, ratio ->
        val height = ratio * size.height
        val xOffset = index * (amplitudeBarWidth + amplitudeBarSpacing)
        val yOffset = center.y - height / 2f

        BarData(
            topLeft = Offset(xOffset, yOffset),
            size = Size(amplitudeBarWidth, height)
        )
    }
}

private fun DrawScope.drawAmplitudeBars(
    barData: List<BarData>,
    trackColor: Color,
    clipPath: Path,
    cornerRadius: CornerRadius
) {
    barData.forEach { bar ->
        val roundRect = RoundRect(
            rect = Rect(offset = bar.topLeft, size = bar.size),
            cornerRadius = cornerRadius
        )

        clipPath.addRoundRect(roundRect)

        drawRoundRect(
            color = trackColor,
            topLeft = bar.topLeft,
            size = bar.size,
            cornerRadius = cornerRadius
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
    val barCount = 15
    val progress = 0.2f

    val ratios = remember {
        List(barCount) { Random.nextFloat() }
            .toImmutableList()
    }

    FluentyTheme {
        AudioLevelBar(
            amplitudeBarWidth = 3.dp,
            amplitudeBarSpacing = 4.dp,
            cornerRadius = 100.dp,
            powerRatios = ratios,
            trackColor = MoodUi.SAD.colorSet.desaturated,
            trackFillColor = MoodUi.SAD.colorSet.vivid,
            playerProgress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        )
    }
}