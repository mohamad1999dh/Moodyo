package com.example.moodyo.data.local

import androidx.room.TypeConverter
import com.example.moodyo.data.model.MoodType

class MoodTypeConverter {
    @TypeConverter
    fun fromMoodType(moodType: MoodType): String = moodType.name


    @TypeConverter
    fun toMoodType(value: String): MoodType = MoodType.valueOf(value)
}