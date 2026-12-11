package com.shihab.studytracker.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyLogDao {
    @Insert
    suspend fun insert(studyLog: StudyLog)

    @Delete
    suspend fun delete(studyLog: StudyLog)

    @Query("SELECT * FROM study_logs ORDER BY dateEpochDay DESC, id DESC")

    fun getAll(): Flow<List<StudyLog>>
}
