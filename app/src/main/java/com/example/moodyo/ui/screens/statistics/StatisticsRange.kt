package com.example.moodyo.ui.screens.statistics

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.StringRes
import com.example.moodyo.R
import java.time.ZoneId
import java.time.LocalDate
import java.time.temporal.ChronoUnit

    enum class StatisticsRange(
        val days: Long?,
        @StringRes val titleRes: Int
// در صورت نیاز می‌توانی یک descriptionRes هم اضافه کنی
    ) {
        Last7Days(7, R.string.statistics_range_last_7_days),
        Last14Days(14, R.string.statistics_range_last_14_days),
        Last30Days(30, R.string.statistics_range_last_30_days),
        Last90Days(90, R.string.statistics_range_last_90_days),
        Last365Days(365, R.string.statistics_range_last_365_days),
        AllTime(null, R.string.statistics_range_all_time);

        companion object {
            val presets = listOf(
                Last7Days,
                Last14Days,
                Last30Days,
                Last90Days,
                Last365Days,
                AllTime
            )
        }

        @RequiresApi(Build.VERSION_CODES.O)
        fun startDate(now: LocalDate): LocalDate? =
            days?.let { now.minusDays(it - 1) } // بازه شامل امروز

        @RequiresApi(Build.VERSION_CODES.O)
        fun startEpochMillis(zoneId: ZoneId): Long? =
            startDate(LocalDate.now(zoneId))
                ?.atStartOfDay(zoneId)
                ?.toInstant()
                ?.toEpochMilli()

        @RequiresApi(Build.VERSION_CODES.O)
        fun endEpochMillis(zoneId: ZoneId): Long =
            LocalDate.now(zoneId)
                .plus(1, ChronoUnit.DAYS)
                .atStartOfDay(zoneId)
                .toInstant()
                .toEpochMilli() - 1

        @RequiresApi(Build.VERSION_CODES.O)
        fun toEpochRange(zoneId: ZoneId): ClosedRange<Long>? {
            val start = startEpochMillis(zoneId) ?: return null
            val end = endEpochMillis(zoneId)
            return start..end
        }
    }

