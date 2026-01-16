package com.bksd.journal.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.design_system.theme.MoodPrimary25
import com.bksd.core.design_system.theme.MoodPrimary80
import com.bksd.core.presentation.AudioPlaybackButton
import com.bksd.core.presentation.model.PlaybackState
import com.bksd.core.presentation.util.formatMMSS
import com.bksd.journal.presentation.model.MoodUi
import kotlin.time.Duration
import kotlin.time.DurationUnit
import kotlin.time.toDuration

@Composable
fun AudioPlaybackInline(
    moodUi: MoodUi?,
    playbackState: PlaybackState = PlaybackState.STOPPED,
    duration: Duration,
    onPlayClick: () -> Unit,
    onPauseClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val formattedDuration = remember(duration) {
        duration.formatMMSS()
    }

    val contentColor = when (moodUi) {
        null -> MoodPrimary80
        else -> moodUi.colorSet.vivid
    }

    val containerColor = MaterialTheme.colorScheme.surface

    Surface(
        shape = CircleShape,
        color = containerColor,
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .padding(horizontal = 6.dp, vertical = 2.dp)
        ) {
            AudioPlaybackButton(
                playbackState = playbackState,
                onPlayClick = onPlayClick,
                onPauseClick = onPauseClick,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = containerColor,
                    contentColor = contentColor
                )
            )
            Text(
                text = formattedDuration,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontFeatureSettings = "tnum"
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(end = 8.dp)
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    FluentyTheme {
        AudioPlaybackInline(
            playbackState = PlaybackState.PAUSED,
            duration = Duration.ZERO,
            onPlayClick = {},
            onPauseClick = {},
            moodUi = MoodUi.SAD
        )
    }
}

@Preview
@Composable
private fun PreviewDark() {
    FluentyTheme(darkTheme = true) {
        AudioPlaybackInline(
            playbackState = PlaybackState.PLAYING,
            duration = 10.toDuration(DurationUnit.SECONDS),
            onPlayClick = {},
            onPauseClick = {},
            moodUi = MoodUi.PEACEFUL
        )
    }
}