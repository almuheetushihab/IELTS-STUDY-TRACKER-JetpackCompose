package com.shihab.studytracker.data

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class StudyLogRepository @Inject constructor(private val dao: StudyLogDao) {
    val logs: Flow<List<StudyLog>> = dao.getAll()
    suspend fun add(log: StudyLog) = dao.insert(log)
    suspend fun delete(log: StudyLog) = dao.delete(log)
}
