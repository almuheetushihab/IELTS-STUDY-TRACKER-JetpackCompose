package com.shihab.studytracker.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [StudyLog::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studyLogDao(): StudyLogDao
}
