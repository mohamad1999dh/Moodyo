package com.example.moodyo.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.moodyo.R
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.model.MoodType
import com.example.moodyo.ui.components.MoodCard
import java.time.Instant
import java.time.ZoneId

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeContent(
    modifier: Modifier = Modifier,
    allMoods: List<MoodEntry>,
    filteredMoods: List<MoodEntry>,
    selectedRange: HomeDateRange,
    streak: Int,
    favoriteMood: MoodType?,
    onRangeSelected: (HomeDateRange) -> Unit,
    onDeleteMood: (MoodEntry) -> Unit,
    listState: LazyListState = rememberLazyListState()
) {
    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxSize().navigationBarsPadding(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp)
    ) {
        item {
            HeroHeader(
                modifier = Modifier.padding(bottom = 18.dp),
                moods = filteredMoods,
                selectedRange = selectedRange,
                streak = streak,
                favoriteMood = favoriteMood
            )
        }

        item {
            RangeCard(
                modifier = Modifier.padding(bottom = 20.dp),
                selectedRange = selectedRange,
                onRangeSelected = onRangeSelected
            )
        }

        item {
            MoodMetricsRow(
                modifier = Modifier.padding(bottom = 20.dp),
                totalMoods = filteredMoods.size,
                streak = streak,
                favoriteMood = favoriteMood
            )
        }

        item { Divider() }
        item { Spacer(modifier = Modifier.height(20.dp)) }


        if (filteredMoods.isNotEmpty()) {
            item {
                SectionHeader(
                    title = stringResource(R.string.recent_moods),
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }
        }

        items(
            items = filteredMoods,
            key = { it.id }
        ) { mood ->
            MoodCard(
                mood = mood,
                onDeleteClick = onDeleteMood,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}

/*private fun findFavoriteMood(moods: List<MoodEntry>): MoodType? {
    if (moods.isEmpty()) return null
    val favoriteEntry = moods
        .groupingBy { it.moodType }
        .eachCount()
        .maxByOrNull { (_, count) -> count }
        ?: return null
    return favoriteEntry.key
}

@RequiresApi(Build.VERSION_CODES.O)
private fun calculateStreak(moods: List<MoodEntry>): Int {
    if (moods.isEmpty()) return 0

    val zone = ZoneId.systemDefault()
    val distinctDates = moods
        .map { Instant.ofEpochMilli(it.date).atZone(zone).toLocalDate() }
        .distinct()
        .sortedDescending()

    if (distinctDates.isEmpty()) return 0

    var streak = 1
    var previous = distinctDates.first()

    for (index in 1 until distinctDates.size) {
        val current = distinctDates[index]
        if (current == previous) continue
        if (current == previous.minusDays(1)) {
            streak++
            previous = current
        } else {
            break
        }
    }
    return streak
}*/