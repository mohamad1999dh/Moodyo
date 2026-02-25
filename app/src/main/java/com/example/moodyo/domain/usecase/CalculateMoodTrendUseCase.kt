package com.example.moodyo.domain.usecase

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.moodyo.data.model.statistics.MoodTrendPoint
import com.example.moodyo.data.repository.MoodRepository
import java.time.Instant
import java.time.ZoneId
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
class CalculateMoodTrendUseCase @Inject constructor(
    private val repository: MoodRepository
) {
    suspend operator fun invoke(range: ClosedRange<Long>): List<MoodTrendPoint> {
        val data = repository.getMoodsBetweenSnapshot(range.start, range.endInclusive)
        if (data.isEmpty()) return emptyList()

        val zone = ZoneId.systemDefault()


        return data
            .sortedBy { it.date }
            .map {
                val localDate =
                    Instant.ofEpochMilli(it.date)
                        .atZone(zone)
                        .toLocalDate()


                MoodTrendPoint(
                    dayLabel = localDate.dayOfWeek.name.take(3),
                    value = it.moodType.trendScore,
                    emoji = it.moodType.emoji,
                    label = labelForScore(it.moodType.trendScore)
                )
            }

    }

   private fun labelForScore(score: Int): String =
        when (score) {
            2 -> "Great"
            1 -> "Good"
            0 -> "Neutral"
            -1 -> "Bad"
            -2 -> "Terrible"
            else -> "Unknown"
        }
}