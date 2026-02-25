package com.example.moodyo.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.moodyo.data.local.MoodEntry
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import kotlin.math.roundToInt

@Composable
fun MoodChart(moodList: List<MoodEntry>) {

    val total = moodList.size.coerceAtLeast(1).toFloat()
    val moodCounts = moodList.groupingBy { it.moodType }.eachCount()

    val progress = remember { Animatable(0f) }
    LaunchedEffect(moodCounts) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1200, easing = FastOutSlowInEasing)
        )
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Canvas(modifier = Modifier.size(220.dp)) {
            var startAngle = -90f
            moodCounts.forEach { (mood, count) ->
                val sweep = (count / total) * 360f * progress.value
                drawArc(
                    color = Color(android.graphics.Color.parseColor(mood.colorHex)),
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = true
                )
                startAngle += sweep
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
            moodCounts.forEach { (mood, count) ->
                val target = ((count / total) * 100).roundToInt()
                val animatedPercent by animateIntAsState(targetValue = target, label = "percent")
                Text("${mood.emoji} $animatedPercent%", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}