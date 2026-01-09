package com.bksd.fluenty.screens.home.presentation.component.recording

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.ErrorRed
import com.bksd.fluenty.screens.home.presentation.component.recording.RecordButtonDefaults.recordButtonIconSize
import com.bksd.fluenty.screens.home.presentation.component.recording.RecordButtonDefaults.recordButtonSize
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.ic_mic
import org.jetbrains.compose.resources.vectorResource

private object RecordButtonDefaults {
    val recordButtonSize = 72.dp
    val recordButtonIconSize = 32.dp
}

@Composable
internal fun RecordButton(
    isRecording: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    // Button color animation
    val buttonColor by animateColorAsState(
        targetValue = if (isRecording) ErrorRed.copy(alpha = 0.9f) else ErrorRed,
        animationSpec = tween(durationMillis = 200),
        label = "buttonColorAnimation"
    )

    // Scale animation for press feedback
    val scale by animateFloatAsState(
        targetValue = when {
            isPressed -> 0.92f
            isRecording -> 1.05f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "scaleAnimation"
    )

    // Pulsing animation when recording
    val infiniteTransition = rememberInfiniteTransition(label = "pulseTransition")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(recordButtonSize)
            .scale(scale)
            .then(
                if (isRecording) {
                    Modifier
                        .background(
                            color = ErrorRed.copy(alpha = pulseAlpha * 0.3f),
                            shape = CircleShape
                        )
                        .padding(8.dp)
                } else {
                    Modifier
                }
            )
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(recordButtonSize)
                .clip(CircleShape)
                .background(buttonColor)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
        ) {
            Icon(
                imageVector = vectorResource(Res.drawable.ic_mic),
                contentDescription = if (isRecording) "Stop recording" else "Start recording",
                tint = Color.White,
                modifier = Modifier.size(recordButtonIconSize)
            )
        }
    }
}

@Preview
@Composable
fun RecordButtonPreview() {
    _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordButton(
        isRecording = false,
        onClick = {}
    )
}

@Preview
@Composable
fun RecordButtonRecordingPreview() {
    _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordButton(
        isRecording = true,
        onClick = {}
    )
}
