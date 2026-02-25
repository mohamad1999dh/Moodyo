package com.example.moodyo.ui.screens.addmood

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import com.example.moodyo.data.model.MoodType
import com.example.moodyo.ui.theme.Typography

@Composable
fun MoodSelectorGrid(
    selectedMood: MoodType?,
    onMoodSelected: (MoodType) -> Unit,
    modifier: Modifier = Modifier,
    userScrollEnabled: Boolean = true
) {
    val haptics = LocalHapticFeedback.current


    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier.height(430.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
        userScrollEnabled = userScrollEnabled
    ) {
        items(MoodType.values()) { mood ->

            val isSelected = mood == selectedMood
            val baseColor = Color(android.graphics.Color.parseColor(mood.colorHex))

            val bgColor by animateColorAsState(
                targetValue = if (isSelected) baseColor.copy(alpha = 0.25f) else MaterialTheme.colorScheme.surfaceVariant,
                label = "bgAnim"
            )

            val scale by animateFloatAsState(
                targetValue = if (isSelected) 1.12f else 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow
                ),
                label = "scaleAnim"
            )

            val glowAlpha by animateFloatAsState(
                targetValue = if (isSelected) 0.4f else 0f,
                label = "glowAnim"
            )

            Surface(
                shape = CircleShape,
                shadowElevation = if (isSelected) 12.dp else 2.dp,
                modifier = Modifier
                    .size(90.dp)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        shadowElevation = if (isSelected) 20f else 4f
                        alpha = 1f
                    }
                    .clickable {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onMoodSelected(mood)
                    }
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(bgColor)
                        .border(
                            width = if (isSelected) 2.dp else 0.dp,
                            color = baseColor.copy(alpha = glowAlpha),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = mood.emoji, style = MaterialTheme.typography.headlineMedium)
                        Text(text = mood.name, style = Typography.h6)
                    }
                }
            }
        }
    }
}