package com.example.moodyo.ui.screens.statistics

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.ui.theme.Typography
import saman.zamani.persiandate.PersianDate
import saman.zamani.persiandate.PersianDateFormat
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun RecentMoodCard(
    mood: MoodEntry,
    modifier: Modifier = Modifier
) {



    val dateText = remember(mood.date) {
        val persianDate = PersianDate(mood.date)        // timestamp قبلی
        PersianDateFormat("j F Y").format(persianDate)  // مثل «۲۹ آذر ۱۴۰۴»
    }


    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = mood.moodType.emoji,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = mood.moodType.name,
                    style = Typography.body1
                )
            }
            Text(
                text = dateText,
                style = Typography.h2.copy(textDirection = TextDirection.ContentOrRtl),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (mood.note.isNotBlank()) {
                Text(
                    text = mood.note,
                    style = Typography.h4
                )
            }
        }
    }
}

