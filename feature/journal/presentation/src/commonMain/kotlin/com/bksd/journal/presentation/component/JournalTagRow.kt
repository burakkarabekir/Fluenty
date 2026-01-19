@file:OptIn(ExperimentalLayoutApi::class)

package com.bksd.journal.presentation.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.bksd.campusechojournal.core.presentation.design_system.selection_list.SelectableOptionExtras
import com.bksd.core.design_system.component.HashtagChip
import com.bksd.core.design_system.component.selection_list.Selectable
import com.bksd.core.design_system.component.selection_list.SelectableOptionsMenu
import com.bksd.core.design_system.component.textfield.TransparentHintTextField
import com.bksd.core.design_system.hashtag
import com.bksd.journal.presentation.Res
import com.bksd.journal.presentation.remove_topic
import com.bksd.journal.presentation.topic
import kotlinx.collections.immutable.ImmutableList
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import com.bksd.core.design_system.Res as DesignSystemR

@Composable
fun JournalTagRow(
    topics: ImmutableList<String>,
    addTopicText: String,
    showCreateTopicOption: Boolean,
    showTopicSuggestions: Boolean,
    searchResults: ImmutableList<Selectable<String>>,
    onTopicClick: (String) -> Unit,
    onDismissTopicSuggestions: () -> Unit,
    onRemoveTopicClick: (String) -> Unit,
    onAddTopicTextChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var topicRowHeight by remember { mutableIntStateOf(0) }
    var chipHeight by remember { mutableIntStateOf(0) }
    val listMaxHeight = 240.dp

    Row(
        modifier = modifier
            .onSizeChanged {
                topicRowHeight = it.height
            }
    ) {
        Icon(
            imageVector = vectorResource(DesignSystemR.drawable.hashtag),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.outlineVariant,
            modifier = Modifier
                .defaultMinSize(
                    minHeight = with(LocalDensity.current) {
                        chipHeight.toDp()
                    }
                )
        )
        FlowRow(
            modifier = Modifier
                .weight(1f)
                .padding(start = 4.dp)
                .height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            topics.forEach { topic ->
                HashtagChip(
                    text = topic,
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = stringResource(Res.string.remove_topic, topic),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .size(14.dp)
                                .clickable {
                                    onRemoveTopicClick(topic)
                                }
                        )
                    },
                    modifier = Modifier
                        .onSizeChanged { chipHeight = it.height }
                )
            }
            TransparentHintTextField(
                text = addTopicText,
                onValueChange = onAddTopicTextChange,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .defaultMinSize(
                        minHeight = with(LocalDensity.current) {
                            chipHeight.toDp()
                        }
                    )
                    .fillMaxHeight(),
                maxLines = 1,
                hintText = if (topics.isEmpty()) {
                    stringResource(Res.string.topic)
                } else null
            )
        }

        if (showTopicSuggestions) {
            SelectableOptionsMenu(
                items = searchResults,
                itemDisplayText = { it },
                onDismiss = onDismissTopicSuggestions,
                key = { it },
                onItemClick = { onTopicClick(it.item) },
                leadingIcon = {
                    Icon(
                        imageVector = vectorResource(DesignSystemR.drawable.hashtag),
                        contentDescription = null,
                        modifier = Modifier
                            .size(14.dp)
                    )
                },
                maxHeight = listMaxHeight,
                offset = IntOffset(
                    x = 0,
                    y = topicRowHeight
                ),
                extras = if (showCreateTopicOption) {
                    SelectableOptionExtras(
                        text = addTopicText,
                        onClick = { onTopicClick(addTopicText) }
                    )
                } else null
            )
        }
    }
}