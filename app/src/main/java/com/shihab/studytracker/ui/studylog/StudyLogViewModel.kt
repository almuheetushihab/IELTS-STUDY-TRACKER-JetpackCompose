package com.shihab.studytracker.ui.studylog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shihab.studytracker.data.StudyLog
import com.shihab.studytracker.data.StudyLogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class StudyLogViewModel @Inject constructor(
    private val repository: StudyLogRepository
) : ViewModel() {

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
