package com.example.moodyo.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.ui.theme.font_bold
import com.example.moodyo.ui.theme.roundedShape

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeDateRangeRow(
    modifier: Modifier = Modifier,
    selectedRange: HomeDateRange,
    onRangeSelected: (HomeDateRange) -> Unit
) {
    val haptics = LocalHapticFeedback.current
    val scrollState = rememberScrollState()
    val shape = androidx.compose.material.MaterialTheme.roundedShape.biggerMedium

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        HomeDateRange.values().forEach { range ->
            val isSelected = range == selectedRange
            val background by animateColorAsState(
                if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                label = "chipBg"
            )
            val borderColor by animateColorAsState(
                if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                else MaterialTheme.colorScheme.outlineVariant,
                label = "chipBorder"
            )
            val textColor by animateColorAsState(
                if (isSelected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant,
                label = "chipText"
            )

            Surface(
                modifier = Modifier
                    .height(40.dp)
                    .clip(shape)
                    .border(BorderStroke(1.dp, borderColor), shape)
                    .indication(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = ripple(bounded = true, radius = 28.dp)
                    )
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        if (!isSelected) {
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onRangeSelected(range)
                        }
                    },
                shape = shape,
                color = background
            ) {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 18.dp)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = range.title,
                        style = Typography.h5.copy(
                            fontFamily = font_bold,
                            textDirection = TextDirection.ContentOrRtl
                        ),
                        color = textColor
                    )
                }
            }
        }
    }
}