package com.bksd.fluenty.screens.home.presentation.component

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
    playbackState: com.bksd.fluenty.screens.home.presentation.component.PlaybackState,
    onPlayClick: () -> Unit,
    onPauseClick: () -> Unit,
    colors: IconButtonColors,
    modifier: Modifier = Modifier,
) {
    FilledIconButton(
        modifier = modifier
            .defaultShadow(),
        onClick = when (playbackState) {
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PLAYING -> onPauseClick
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PAUSED,
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.STOPPED,
                -> onPlayClick
        },
        colors = colors,

        ) {
        Icon(
            imageVector = when (playbackState) {
                _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PLAYING -> Icons.Filled.Pause
                _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PAUSED,
                _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.STOPPED,
                    -> Icons.Filled.PlayArrow
            },
            contentDescription = when (playbackState) {
                _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PLAYING -> stringResource(Res.string.playing)
                _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PAUSED -> stringResource(Res.string.paused)
                _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.STOPPED -> stringResource(Res.string.stopped)
            }
        )
    }
}

@Preview
@Composable
private fun Preview() {
    FluentyTheme {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.AudioPlaybackButton(
            playbackState = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PLAYING,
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
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.AudioPlaybackButton(
            playbackState = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.PAUSED,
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
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.AudioPlaybackButton(
            playbackState = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.PlaybackState.STOPPED,
            onPlayClick = {},
            onPauseClick = {},
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = Color.Blue
            ),
        )
    }
}