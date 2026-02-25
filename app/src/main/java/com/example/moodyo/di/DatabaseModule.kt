package com.example.moodyo.di

import android.content.Context
import androidx.room.Room
import com.example.moodyo.data.local.AppDataBase
import com.example.moodyo.data.local.MoodDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDataBase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDataBase::class.java,
            "mood_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideMoodDao(db: AppDataBase): MoodDao = db.moodDao()
}