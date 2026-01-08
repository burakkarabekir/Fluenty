package com.bksd.fluenty.home.presentation.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.bksd.core.design_system.theme.FluentyTheme
import androidx.compose.ui.tooling.preview.Preview
import com.bksd.core.design_system.util.defaultShadow
import fluenty.core.design_system.generated.resources.Res
import fluenty.core.design_system.generated.resources.paused
import fluenty.core.design_system.generated.resources.playing
import fluenty.core.design_system.generated.resources.stopped
import org.jetbrains.compose.resources.stringResource

enum class PlaybackState { PLAYING, PAUSED, STOPPED }

@Composable
fun AudioPlaybackButton(
    playbackState: PlaybackState,
    onPlayClick: () -> Unit,
    onPauseClick: () -> Unit,
    colors: IconButtonColors,
    modifier: Modifier = Modifier,
) {
    FilledIconButton(
        modifier = modifier
            .defaultShadow(),
        onClick = when (playbackState) {
            PlaybackState.PLAYING -> onPauseClick
            PlaybackState.PAUSED,
            PlaybackState.STOPPED,
                -> onPlayClick
        },
        colors = colors,

        ) {
        Icon(
            imageVector = when (playbackState) {
                PlaybackState.PLAYING -> Icons.Filled.Pause
                PlaybackState.PAUSED,
                PlaybackState.STOPPED,
                    -> Icons.Filled.PlayArrow
            },
            contentDescription = when (playbackState) {
                PlaybackState.PLAYING -> stringResource(Res.string.playing)
                PlaybackState.PAUSED -> stringResource(Res.string.paused)
                PlaybackState.STOPPED -> stringResource(Res.string.stopped)
            }
        )
    }
}

@Preview
@Composable
private fun Preview() {
    FluentyTheme {
        AudioPlaybackButton(
            playbackState = PlaybackState.PLAYING,
            onPlayClick = {},
            onPauseClick = {},
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = Color.Magenta
            ),
        )
    }
}

@Preview
@Composable
private fun PreviewDark() {
    FluentyTheme(darkTheme = true) {
        AudioPlaybackButton(
            playbackState = PlaybackState.PAUSED,
            onPlayClick = {},
            onPauseClick = {},
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = Color.Red
            ),
        )
    }
}

@Preview
@Composable
private fun PreviewStoppedDark() {
    FluentyTheme(darkTheme = true) {
        AudioPlaybackButton(
            playbackState = PlaybackState.STOPPED,
            onPlayClick = {},
            onPauseClick = {},
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = Color.Blue
            ),
        )
    }
}