package com.example.moodyo.domain.usecase

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.repository.MoodRepository
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject

class CalculateStreakUseCase @Inject constructor(
    private val repository: MoodRepository,
) {

    suspend operator fun invoke(
        referenceTime: Long = System.currentTimeMillis(),
        range: ClosedRange<Long>? = null
    ): Int {
        val moods = if (range == null) {
            repository.getAllMoodsSnapshot()
        } else {
            repository.getMoodsBetweenSnapshot(range.start, range.endInclusive)
        }.sortedByDescending { it.date }

        if (moods.isEmpty()) return 0

        val dayMillis = 86_400_000L
        val todayStart = referenceTime - (referenceTime % dayMillis)

        var streak = 0
        var expectedDay = todayStart

        for (entry in moods) {
            val entryDay = entry.date - (entry.date % dayMillis)
            when {
                entryDay == expectedDay -> {
                    streak++
                    expectedDay -= dayMillis
                }
                entryDay > expectedDay -> continue   // چند رکورد در یک روز
                else -> break
            }
        }
        return streak
    }
}