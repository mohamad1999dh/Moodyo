package com.example.moodyo.util

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.ZonedDateTime

@RequiresApi(Build.VERSION_CODES.O)
object DateUtils {

    private val zoneId: ZoneId = ZoneId.systemDefault()

    fun startOfDayMillis(date: LocalDate): Long =
        date.atStartOfDay(zoneId).toInstant().toEpochMilli()

    fun todayStartMillis(): Long = startOfDayMillis(LocalDate.now())


}