package com.shihab.studytracker.ui.studylog

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.shihab.studytracker.data.AppDatabase
import com.shihab.studytracker.data.StudyLog
import com.shihab.studytracker.data.StudyLogRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class StudyLogViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = StudyLogRepository(
        AppDatabase.getInstance(application).studyLogDao()
    )

    val logs: StateFlow<List<StudyLog>> = repository.logs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addLog(
        skill: String,
        minutes: Int,
        note: String
    ) {
        viewModelScope.launch {
            repository.add(
                StudyLog(
                    skill = skill,
                    minutes = minutes,
                    dateEpochDay = LocalDate.now().toEpochDay(),
                    note = note
                )
            )
        }
    }

    fun deleteLog(log: StudyLog) {
        viewModelScope.launch { repository.delete(log) }
    }
}