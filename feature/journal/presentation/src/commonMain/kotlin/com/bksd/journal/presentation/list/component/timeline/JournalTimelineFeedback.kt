package com.bksd.journal.presentation.list.component.timeline

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.bksd.core.design_system.theme.FluentyTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.labelXSmall
import com.bksd.journal.presentation.model.MoodUi

@Composable
fun JournalTimelineFeedback(
    modifier: Modifier = Modifier,
    feedbackText: String,
    color: Color
) {
    Text(
        text = feedbackText.uppercase(),
        style = MaterialTheme.typography.labelXSmall,
        color = color,
        modifier = modifier
            .clip(CircleShape)
            .background(color.copy(alpha = 0.1f))
            .padding(8.dp)
    )
}

@Preview
@Composable
private fun Preview() {
    FluentyTheme {
        JournalTimelineFeedback(
            feedbackText = "Grammar 95 %",
            color = MoodUi.NEUTRAL.colorSet.vivid
        )
    }
}

@Preview
@Composable
private fun PreviewDark() {
    FluentyTheme(darkTheme = true) {
        JournalTimelineFeedback(
            feedbackText = "Grammar 95 %",
            color = MoodUi.NEUTRAL.colorSet.vivid
        )
    }
}