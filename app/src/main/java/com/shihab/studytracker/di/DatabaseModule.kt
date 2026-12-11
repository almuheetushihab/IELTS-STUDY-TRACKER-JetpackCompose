package com.shihab.studytracker.di

import android.content.Context
import androidx.room.Room
import com.shihab.studytracker.data.AppDatabase
import com.shihab.studytracker.data.StudyLogDao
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
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "ielts_tracker.db").build()

    @Provides
    fun provideStudyLogDao(db: AppDatabase): StudyLogDao = db.studyLogDao()
}
