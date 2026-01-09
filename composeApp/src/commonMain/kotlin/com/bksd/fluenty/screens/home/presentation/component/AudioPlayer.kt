package com.bksd.fluenty.screens.home.presentation.component

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import com.bksd.core.design_system.theme.FluentyTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.MoodPrimary25
import com.bksd.core.design_system.theme.MoodPrimary35
import com.bksd.core.design_system.theme.MoodPrimary80
import com.bksd.core.presentation.util.formatMMSS
import com.bksd.fluenty.screens.home.presentation.model.MoodUi
import com.bksd.fluenty.screens.home.presentation.model.TrackSizeInfo
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlin.random.Random
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

@Composable
fun AudioPlayer(
    moodUi: com.bksd.fluenty.screens.home.presentation.model.MoodUi?,
    playbackState: com.bksd.fluenty.screens.home.presentation.component.PlaybackState,
    playerProgress: () -> Float,
    durationPlayed: Duration,
    totalPlaybackDuration: Duration,
    powerRatios: ImmutableList<Float>,
    onPlayClick: () -> Unit,
    onPauseClick: () -> Unit,
    modifier: Modifier = Modifier,
    onTrackSizeAvailable: (com.bksd.fluenty.screens.home.presentation.model.TrackSizeInfo) -> Unit,
    amplitudeBarWidth: Dp = 5.dp,
    amplitudeBarSpacing: Dp = 4.dp,
) {
    val iconTint = when (moodUi) {
        null -> MoodPrimary80
        else -> moodUi.colorSet.vivid
    }
    val trackFillColor = when (moodUi) {
        null -> MoodPrimary80
        else -> moodUi.colorSet.vivid
    }
    val backgroundColor = when (moodUi) {
        null -> MoodPrimary25
        else -> moodUi.colorSet.faded
    }
    val trackColor = when (moodUi) {
        null -> MoodPrimary35
        else -> moodUi.colorSet.desaturated
    }

    val formattedDurationText = remember(durationPlayed, totalPlaybackDuration) {
        "${durationPlayed.formatMMSS()}/${totalPlaybackDuration.formatMMSS()}"
    }

    val density = LocalDensity.current

    Surface(
        shape = CircleShape,
        color = backgroundColor,
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .height(IntrinsicSize.Min)
        ) {
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.AudioPlaybackButton(
                playbackState = playbackState,
                onPlayClick = onPlayClick,
                onPauseClick = onPauseClick,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = iconTint
                )
            )

            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.AudioPlayBar(
                amplitudeBarWidth = amplitudeBarWidth,
                amplitudeBarSpacing = amplitudeBarSpacing,
                powerRatios = powerRatios,
                trackColor = trackColor,
                trackFillColor = trackFillColor,
                playerProgress = playerProgress,
                modifier = Modifier
                    .weight(1f)
                    .padding(
                        vertical = 10.dp,
                        horizontal = 8.dp
                    )
                    .fillMaxHeight()
                    .onSizeChanged {
                        if (it.width > 0) {
                            onTrackSizeAvailable(
                                _root_ide_package_.com.bksd.fluenty.screens.home.presentation.model.TrackSizeInfo(
                                    trackWidth = it.width.toFloat(),
                                    barWidth = with(density) { amplitudeBarWidth.toPx() },
                                    spacing = with(density) { amplitudeBarSpacing.toPx() }
                                )
                            )
                        }
                    }
            )
            Text(
                text = formattedDurationText,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontFeatureSettings = "tnum"
                ),
                modifier = Modifier
                    .padding(end = 8.dp)
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
        val ratios = remember { (1..30).map { Random.nextFloat() } }
    FluentyTheme {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.AudioPlayer(
            moodUi = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.model.MoodUi.PEACEFUL,
            playbackState = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PLAYING,
            playerProgress = { 0.5f },
            durationPlayed = 100.seconds,
            totalPlaybackDuration = 250.seconds,
            powerRatios = ratios.toImmutableList(),
            onPlayClick = {},
            onPauseClick = {},
            onTrackSizeAvailable = {},
            modifier = Modifier
                .fillMaxWidth(),
        )
        }
}

@Preview
@Composable
private fun PreviewDark() {
    FluentyTheme(darkTheme = true) {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.AudioPlayer(
            moodUi = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.model.MoodUi.SAD,
            playbackState = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PLAYING,
            playerProgress = { 0.5f },
            durationPlayed = 100.seconds,
            totalPlaybackDuration = 250.seconds,
            powerRatios = (1..30).map { Random.nextFloat() }.toImmutableList(),
            onPlayClick = {},
            onPauseClick = {},
            onTrackSizeAvailable = {},
        )
    }
}