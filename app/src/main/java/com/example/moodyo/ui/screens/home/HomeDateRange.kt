package com.example.moodyo.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.moodyo.util.DateUtils
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId


@RequiresApi(Build.VERSION_CODES.O)
enum class HomeDateRange(
    val title: String,
    val description: String,
    private val startResolver: () -> Long,
    private val endResolver: () -> Long
) {
    Today(
        title = "امروز",
        description = "مودهای ثبت‌شده در ۲۴ ساعت اخیر",
        startResolver = { startOfDayMillis(LocalDate.now()) },
        endResolver = { endOfDayMillis(LocalDate.now()) }
    ),
    Last7Days(
        title = "۷ روز اخیر",
        description = "از امروز تا ۶ روز گذشته",
        startResolver = { startOfDayMillis(LocalDate.now().minusDays(6)) },
        endResolver = { endOfDayMillis(LocalDate.now()) }
    ),
    Last30Days(
        title = "۳۰ روز اخیر",
        description = "مرور یک ماه گذشته",
        startResolver = { startOfDayMillis(LocalDate.now().minusDays(29)) },
        endResolver = { endOfDayMillis(LocalDate.now()) }
    ),
    AllTime(
        title = "همه‌ی زمان‌ها",
        description = "تمام مودهای ثبت‌شده",
        startResolver = { 0L },
        endResolver = { endOfDayMillis(LocalDate.now()) }
    );

    fun startProvider(): Long = startResolver.invoke()
    fun endProvider(): Long = endResolver.invoke()

    companion object {
        private val zone: ZoneId
            get() = ZoneId.systemDefault()

        private fun startOfDayMillis(date: LocalDate): Long =
            date.atStartOfDay(zone).toInstant().toEpochMilli()

        private fun endOfDayMillis(date: LocalDate): Long =
            date.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli() - 1
    }
}