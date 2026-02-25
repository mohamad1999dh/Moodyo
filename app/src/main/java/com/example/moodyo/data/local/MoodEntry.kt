package com.example.moodyo.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.moodyo.data.model.MoodType

@Entity(tableName = "mood_entries")
data class MoodEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: Long ,
    val moodType: MoodType,
    val note: String
)