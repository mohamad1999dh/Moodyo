package com.example.moodyo.ui.screens.statistics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.moodyo.data.model.MoodType
import com.example.moodyo.data.model.statistics.MoodDistributionSlice
import com.example.moodyo.ui.theme.Typography
import kotlin.collections.forEach

@Composable
fun MoodDistributionLegend(
    slices: List<MoodDistributionSlice>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        slices.forEach { slice ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    color = Color(android.graphics.Color.parseColor(slice.mood.colorHex)),
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.size(16.dp)
                ) {}
                Spacer(Modifier.width(12.dp))
                Text(
                    text = "${slice.mood.emoji} ${slice.mood.displayName}",
                    modifier = Modifier.weight(1f),
                    style = Typography.h2
                )
                Text(
                    text = "${slice.percent}%",
                    style = Typography.h2,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private val MoodType.displayName: String
    get() = name // یا هر پراپرتی متناظر موجود در مدل شما

private val MoodType.emoji: String
    get() = emoji // اگر فیلدی برای ایموجی دارید، اینجا نگاشت کنید

private val MoodType.pieColor
    get() = colorHex// اگر برای هر مود رنگ مشخص کرده‌اید، از همان استفاده کنید