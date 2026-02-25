package com.example.moodyo.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.ui.components.MoodChart
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun MoodChartCard(moods: List<MoodEntry>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("نمودار مودها", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = SimpleDateFormat("d MMM", Locale("fa")).format(moods.first().date),
                    style = MaterialTheme.typography.labelSmall
                )
            }
            Spacer(Modifier.height(20.dp))
            MoodChart(moodList = moods)
        }
    }
}