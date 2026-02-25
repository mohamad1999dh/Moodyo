package com.example.moodyo.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.graphics.ColorUtils
import com.example.moodyo.R
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.ui.theme.roundedShape

@Composable
fun TodayMoodCard(
    mood: MoodEntry,
    modifier: Modifier = Modifier
) {
    val baseColor = Color(android.graphics.Color.parseColor(mood.moodType.colorHex))
    val gradient = Brush.verticalGradient(
        listOf(baseColor.copy(alpha = 0.22f), baseColor.copy(alpha = 0.08f))
    )

    val chipBackground = Color(
        ColorUtils.blendARGB(baseColor.toArgb(), Color.White.toArgb(), 0.35f)
    )
    val noteBackground = Color(
        ColorUtils.blendARGB(baseColor.toArgb(), Color.White.toArgb(), 0.22f)
    )
    val noteStroke = baseColor.copy(alpha = 0.24f)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .shadow(14.dp, RoundedCornerShape(32.dp), clip = false),
        shape = RoundedCornerShape(32.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        colors = CardDefaults.cardColors(containerColor = baseColor)
    ) {
        Box(
            modifier = Modifier
                .background(gradient)
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = stringResource(R.string.today_mood),
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier
                            .background(chipBackground, RoundedCornerShape(16.dp))
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )

                    Text(
                        text = mood.note.takeIf { it.isNotBlank() }
                            ?: stringResource(R.string.no_note_label),
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.End,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(noteBackground, RoundedCornerShape(20.dp))
                            .border(
                                width = 1.dp,
                                color = noteStroke,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .padding(horizontal = 18.dp, vertical = 12.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .size(86.dp)
                        .clip(CircleShape)
                        .background(
                            Color(
                                ColorUtils.blendARGB(
                                    baseColor.toArgb(),
                                    Color.White.toArgb(),
                                    0.6f
                                )
                            )
                        )
                        .border(
                            width = 3.dp,
                            color = baseColor.copy(alpha = 0.85f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = mood.moodType.emoji,
                        style = MaterialTheme.typography.displayMedium
                    )
                }
            }
        }
    }
}