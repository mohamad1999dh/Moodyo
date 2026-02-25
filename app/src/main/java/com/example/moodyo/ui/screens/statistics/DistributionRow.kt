package com.example.moodyo.ui.screens.statistics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.moodyo.data.model.statistics.MoodDistributionSlice
import com.example.moodyo.ui.theme.Typography

@Composable
fun DistributionRow(slice: MoodDistributionSlice) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = slice.mood.emoji, style = Typography.h2)
                Text(text = slice.mood.name, style = Typography.h2)
            }
            Text("${slice.percent}%", style = Typography.h2)
        }
        LinearProgressIndicator(
            progress = { (slice.percent / 100f).coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxWidth(),
            color = Color(android.graphics.Color.parseColor(slice.mood.colorHex))
        )
    }
}