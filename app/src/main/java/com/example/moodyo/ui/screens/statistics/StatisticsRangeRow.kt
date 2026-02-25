package com.example.moodyo.ui.screens.statistics

import androidx.annotation.StringRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import com.example.moodyo.R
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.ui.theme.font_bold

@Composable
fun StatisticsRangeRow(
    modifier: Modifier = Modifier,
    selected: StatisticsRange,
    onSelect: (StatisticsRange) -> Unit
) {
    Row(
        modifier = modifier
            .padding(top = 12.dp)
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StatisticsRange.presets.forEach { candidate ->
            val isSelected = candidate == selected
            val background by animateColorAsState(
                targetValue = if (isSelected) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                },
                label = "statsRangeBg"
            )
            val textColor by animateColorAsState(
                targetValue = if (isSelected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                label = "statsRangeFg"
            )

            Card(
                onClick = { onSelect(candidate) },
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = background),
                elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 2.dp else 0.dp),
                modifier = Modifier.height(40.dp)
            ) {
                Text(
                    text = stringResource(candidate.titleRes),
                    style = Typography.h5.copy(
                        fontFamily = font_bold,
                        textDirection = TextDirection.ContentOrRtl
                    ),
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    color = textColor
                )
            }
        }
    }
}

