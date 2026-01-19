package com.bksd.journal.presentation.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.journal.presentation.model.MoodUi
import org.jetbrains.compose.resources.vectorResource

@Composable
fun MoodSelectorRow(
    selectedMood: MoodUi?,
    onMoodClick: (MoodUi) -> Unit,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        maxItemsInEachRow = 2,
    ) {
        MoodUi.entries.forEach { mood ->
            Image(
                imageVector = if (mood == selectedMood) {
                    vectorResource(mood.iconSet.fill)
                } else {
                    vectorResource(mood.iconSet.outline)
                },
                contentDescription = mood.title.asString(),
                modifier = Modifier
                    .size(72.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        onMoodClick(mood)
                    },
                contentScale = ContentScale.Crop
            )
        }
    }
}


@Preview
@Composable
fun PreviewMoodSelectorRow() {
    FluentyTheme {
        MoodSelectorRow(
            selectedMood = MoodUi.SAD,
            onMoodClick = {}
        )
    }
}