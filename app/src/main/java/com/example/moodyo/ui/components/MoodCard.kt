package com.example.moodyo.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FractionalThreshold
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.rememberDismissState
import androidx.compose.material.rememberSwipeableState
import androidx.compose.material.swipeable
import androidx.compose.material3.*
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.R
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.ui.theme.elevation
import com.example.moodyo.ui.theme.roundedShape
import com.example.moodyo.ui.theme.spacing
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

private enum class SwipeState { Closed, Revealed }

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun MoodCard(
    mood: MoodEntry,
    onDeleteClick: (MoodEntry) -> Unit,
    modifier: Modifier = Modifier
) {
    val actionWidth = 96.dp
    val scope = rememberCoroutineScope()
    val swipeState = rememberSwipeableState(initialValue = SwipeState.Closed)
    val anchors = with(LocalDensity.current) {
        mapOf(
            0f to SwipeState.Closed,
            -actionWidth.toPx() to SwipeState.Revealed
        )
    }

    Box(modifier = modifier.fillMaxWidth()) {
        DeleteAction(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .width(actionWidth)
                .fillMaxHeight(),
            onDelete = {
                onDeleteClick(mood)
                scope.launch { swipeState.animateTo(SwipeState.Closed) }
            }
        )

        val gradient = Brush.horizontalGradient(
            colors = listOf(
                Color(android.graphics.Color.parseColor(mood.moodType.colorHex)),
                Color(android.graphics.Color.parseColor(mood.moodType.colorHex)).copy(alpha = 0.6f)
            )
        )

        Card(
            shape = androidx.compose.material.MaterialTheme.roundedShape.medium,
            elevation = CardDefaults.cardElevation(defaultElevation = androidx.compose.material.MaterialTheme.elevation.extraSmall),
            modifier = Modifier
                .offset { IntOffset(swipeState.offset.value.roundToInt(), 0) }
                .swipeable(
                    state = swipeState,
                    anchors = anchors,
                    thresholds = { _, _ -> FractionalThreshold(0.3f) },
                    orientation = Orientation.Horizontal,
                    enabled = true
                )
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .background(gradient)
                    .padding(androidx.compose.material.MaterialTheme.spacing.medium)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Text(
                        text = mood.moodType.emoji,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = mood.note,
                        style = Typography.h2
                    )
                }

            }
        }
    }
}

@Composable
private fun DeleteAction(
    modifier: Modifier = Modifier,
    onDelete: () -> Unit
) {
    Box(
        modifier = modifier
            .clip(androidx.compose.material.MaterialTheme.roundedShape.medium),
        //.background(MaterialTheme.colorScheme.errorContainer),
        contentAlignment = Alignment.Center
    ) {
        TextButton(onClick = onDelete) {
            Icon(
                painter = painterResource(R.drawable.delete),
                contentDescription = null,
                tint = Color.Unspecified
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = stringResource(R.string.delete),
                style = Typography.h5
            )
        }
    }
}