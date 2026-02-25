package com.example.moodyo.ui.screens.statistics

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.moodyo.R
import com.example.moodyo.data.model.statistics.MoodDistributionSlice
import com.example.moodyo.ui.components.EmptyStateView
import kotlin.collections.forEach
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@Composable
fun MoodDistributionPieChart(
    slices: List<MoodDistributionSlice>,
    modifier: Modifier = Modifier,
    thickness: Dp = 36.dp,
    animate: Boolean = true
) {
    if (slices.isEmpty()) {
        EmptyStateView(
            title = stringResource(R.string.empty_state_statistics),
            subtitle = stringResource(R.string.insight_empty_description)
        )
        return
    }

    val total = slices.sumOf { it.count }
    val animatedProgress by animateFloatAsState(
        targetValue = if (animate) 1f else 0f,
        label = "pie_progress"
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(220.dp)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawDonutChart(
                    slices = slices,
                    total = total,
                    thicknessPx = thickness.toPx(),
                    sweepProgress = animatedProgress
                )
            }
            // مقدار کل وسط
            Text(
                text = "$total",
                style = MaterialTheme.typography.headlineSmall
            )
        }

        Spacer(Modifier.height(16.dp))

        MoodDistributionLegend(slices = slices)
    }
}

private fun DrawScope.drawDonutChart(
    slices: List<MoodDistributionSlice>,
    total: Int,
    thicknessPx: Float,
    sweepProgress: Float
) {
    val diameter = min(size.width, size.height)
    val radius = diameter / 2f
    val innerRadius = radius - thicknessPx
    var startAngle = -90f

    slices.forEach { slice ->
        val sweep = (slice.count.toFloat() / total) * 360f * sweepProgress
        drawSlice(
            color = Color(android.graphics.Color.parseColor(slice.mood.colorHex)),
            startAngle = startAngle,
            sweepAngle = sweep,
            outerRadius = radius,
            innerRadius = innerRadius
        )
        startAngle += sweep
    }
}

private fun DrawScope.drawSlice(
    color: androidx.compose.ui.graphics.Color,
    startAngle: Float,
    sweepAngle: Float,
    outerRadius: Float,
    innerRadius: Float
) {
    // شکل حلقه‌ای: دو آرک بیرونی و داخلی
    val path = Path().apply {
        val center = Offset(size.width / 2, size.height / 2)
        val segments = maxOf(2, (sweepAngle / 12).toInt())

        for (i in 0..segments) {
            val angle = (startAngle + (sweepAngle / segments) * i) * PI / 180f
            val x = center.x + outerRadius * cos(angle).toFloat()
            val y = center.y + outerRadius * sin(angle).toFloat()
            if (i == 0) moveTo(x, y) else lineTo(x, y)
        }

        for (i in segments downTo 0) {
            val angle = (startAngle + (sweepAngle / segments) * i) * PI / 180f
            val x = center.x + innerRadius * cos(angle).toFloat()
            val y = center.y + innerRadius * sin(angle).toFloat()
            lineTo(x, y)
        }

        close()
    }

    drawPath(path = path, color = color)
}
