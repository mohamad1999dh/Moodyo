package com.example.moodyo.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [MoodEntry::class], version = 1, exportSchema = false)
@TypeConverters(MoodTypeConverter::class)
abstract class AppDataBase : RoomDatabase() {
    abstract fun moodDao(): MoodDao
}