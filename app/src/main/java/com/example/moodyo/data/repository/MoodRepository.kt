package com.example.moodyo.data.repository

import com.example.moodyo.data.local.MoodDao
import com.example.moodyo.data.local.MoodEntry
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MoodRepository @Inject constructor(private val moodDao: MoodDao) {

    fun getAllMoods(): Flow<List<MoodEntry>> = moodDao.getAllMoods()

    suspend fun getAllMoodsSnapshot(): List<MoodEntry> = moodDao.getAllMoodsSnapshot()


    fun getMoodForDay(dayStart: Long): Flow<MoodEntry?> = moodDao.getMoodForDay(dayStart)

    fun getMoodsBetween(start: Long, end: Long): Flow<List<MoodEntry>> =
        moodDao.getMoodsBetween(start, end)

    suspend fun getMoodsBetweenSnapshot(start: Long, end: Long): List<MoodEntry> =
        moodDao.getMoodsBetweenSnapshot(start, end)

    suspend fun insertMood(mood: MoodEntry) {
        moodDao.insertMood(mood)
    }

    suspend fun deleteMoodById(id: Int) {
        moodDao.deleteMoodById(id)
    }

    suspend fun clearAll() {
        moodDao.clearAll()
    }
}