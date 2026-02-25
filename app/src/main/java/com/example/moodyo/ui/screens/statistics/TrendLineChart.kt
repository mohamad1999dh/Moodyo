package com.example.moodyo.ui.screens.statistics

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moodyo.R
import com.example.moodyo.data.model.statistics.MoodTrendPoint
import com.example.moodyo.ui.components.EmptyStateView
import kotlin.math.abs

@Composable
fun TrendLineChart(points: List<MoodTrendPoint>) {

    if (points.isEmpty()) {
        EmptyStateView(title = stringResource(R.string.empty_state_statistics))
        return
    }

    // ---------- STATE ----------
    var selectedPoint by remember { mutableStateOf<MoodTrendPoint?>(null) }

    // ---------- ANIMATION ----------
    val progress = remember { Animatable(0f) }
    LaunchedEffect(points) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(1000, easing = FastOutSlowInEasing)
        )
    }

    // ---------- COLORS ----------
    val positiveColor = Color(0xFF4CAF50)
    val negativeColor = Color(0xFFF44336)
    val neutralColor = MaterialTheme.colorScheme.primary
    val axisColor = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.25f)
    val labelColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f)

    // ---------- VALUE RANGE (SYMMETRIC) ----------
    val rawMin = points.minOf { it.value }
    val rawMax = points.maxOf { it.value }

    val maxAbs = maxOf(
        abs(rawMin.toFloat()),
        abs(rawMax.toFloat()),
        1f
    )

    val padding = maxAbs * 0.15f
    val minValue = -(maxAbs + padding)
    val maxValue = +(maxAbs + padding)
    val range = maxValue - minValue

    // ---------- LINE COLOR ----------
    val lineColor = when {
        points.all { it.value > 0f } -> positiveColor
        points.all { it.value < 0f } -> negativeColor
        else -> neutralColor
    }

    // ---------- LAYOUT CONSTANTS (✅ مشترک برای Canvas و Tap) ----------
    val leftPadding = 52f
    val rightPadding = 16f
    val topPadding = 16f
    val bottomPadding = 28f

    Column {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .pointerInput(points, minValue, range) {
                    detectTapGestures { tap ->
                        val width = size.width
                        val height = size.height

                        val usableWidth = width - leftPadding - rightPadding
                        val usableHeight = height - topPadding - bottomPadding

                        points.forEachIndexed { index, point ->
                            val fraction =
                                if (points.size == 1) 0f
                                else index / (points.size - 1f)

                            val x = leftPadding + fraction * usableWidth
                            val normalized = (point.value - minValue) / range
                            val y = topPadding + (1f - normalized) * usableHeight

                            if ((tap - Offset(x, y)).getDistance() < 32f) {
                                selectedPoint = point
                            }
                        }
                    }
                }
        ) {
            val width = size.width
            val height = size.height

            val usableWidth = width - leftPadding - rightPadding
            val usableHeight = height - topPadding - bottomPadding

            // ---------- PATH ----------
            val path = Path()

            points.forEachIndexed { index, point ->
                val fraction =
                    if (points.size == 1) 0f
                    else index / (points.size - 1f)

                val x = leftPadding + fraction * usableWidth
                val normalized = (point.value - minValue) / range
                val y = topPadding + (1f - normalized) * usableHeight

                // ---------- MARKER ----------
                drawCircle(
                    color = when {
                        point.value > 0f -> positiveColor
                        point.value < 0f -> negativeColor
                        else -> neutralColor
                    },
                    radius = 14f,
                    center = Offset(x, y)
                )

                drawContext.canvas.nativeCanvas.drawText(
                    point.emoji,
                    x - 20f,
                    y - 30f,
                    android.graphics.Paint().apply {
                        textSize = 28f
                        isAntiAlias = true
                    }
                )

                val animatedX = leftPadding + progress.value * (x - leftPadding)
                val animatedY = topPadding + progress.value * (y - topPadding)

                if (index == 0) path.moveTo(animatedX, animatedY)
                else path.lineTo(animatedX, animatedY)
            }

            drawPath(
                path = path,
                color = lineColor,
                style = Stroke(width = 4f, cap = StrokeCap.Round)
            )

            // ---------- ZERO AXIS ----------
            val zeroNorm = (0f - minValue) / range
            val zeroY = topPadding + (1f - zeroNorm) * usableHeight

            drawLine(
                color = axisColor,
                start = Offset(leftPadding, zeroY),
                end = Offset(width - rightPadding, zeroY),
                strokeWidth = 2f
            )

            // ---------- Y AXIS LABELS ----------
            fun drawLabel(text: String, y: Float) {
                drawContext.canvas.nativeCanvas.drawText(
                    text,
                    0f,
                    y + 10f,
                    android.graphics.Paint().apply {
                        color = labelColor.toArgb()
                        textSize = 36f
                        isAntiAlias = true
                    }
                )
            }

            drawLabel("Good", topPadding)
            drawLabel("Neutral", zeroY - 4f)
            drawLabel("Bad", topPadding + usableHeight)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ---------- TOOLTIP ----------
        selectedPoint?.let { point ->
            Card(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(text = point.emoji, fontSize = 28.sp)
                    Column {
                        Text(
                            text = point.dayLabel,
                            fontWeight = FontWeight.Bold
                        )
                        Text(text = point.label)
                    }
                }
            }
        }
    }
}