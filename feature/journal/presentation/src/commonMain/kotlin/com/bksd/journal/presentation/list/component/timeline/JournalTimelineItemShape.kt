package com.bksd.journal.presentation.list.component.timeline

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.bksd.journal.presentation.list.component.timeline.model.ArrowDirection

class JournalTimelineItemShape(
    private val arrowDirection: ArrowDirection,
    private val triangleSize: Dp = 16.dp,
    private val cornerRadius: Dp = 8.dp
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val triangleSizePx = with(density) { triangleSize.toPx() }
        val cornerRadiusPx = with(density) { cornerRadius.toPx() }

        val path = Path().apply {
            when (arrowDirection) {
                ArrowDirection.LEFT -> {
                    addRoundRect(
                        roundRect = RoundRect(
                            left = triangleSizePx,
                            top = 0f,
                            right = size.width,
                            bottom = size.height,
                            cornerRadius = CornerRadius(cornerRadiusPx)
                        )
                    )
                    moveTo(triangleSizePx, size.height - cornerRadiusPx)
                    lineTo(0f, size.height)
                    lineTo(triangleSizePx + cornerRadiusPx, size.height)
                }

                ArrowDirection.RIGHT -> {
                    addRoundRect(
                        roundRect = RoundRect(
                            left = 0f,
                            top = 0f,
                            right = size.width - triangleSizePx,
                            bottom = size.height,
                            cornerRadius = CornerRadius(cornerRadiusPx)
                        )
                    )
                    moveTo(size.width, size.height)
                    lineTo(size.width - triangleSizePx, size.height - cornerRadiusPx)
                    lineTo(size.width - triangleSizePx - cornerRadiusPx, size.height)
                }
            }
            close()
        }
        return Outline.Generic(path)
    }
}

@Preview(showBackground = true)
@Composable
private fun JournalTimelineItemShapeLeftPreview() {
    Box(
        modifier = Modifier
            .size(200.dp, 100.dp)
            .padding(16.dp)
            .background(
                color = androidx.compose.ui.graphics.Color.Blue,
                shape = JournalTimelineItemShape(ArrowDirection.LEFT)
            )
    )
}

@Preview(showBackground = true)
@Composable
private fun JournalTimelineItemShapeRightPreview() {
    Box(
        modifier = Modifier
            .size(200.dp, 100.dp)
            .padding(16.dp)
            .background(
                color = androidx.compose.ui.graphics.Color.Blue,
                shape = JournalTimelineItemShape(ArrowDirection.RIGHT)
            )
    )
}