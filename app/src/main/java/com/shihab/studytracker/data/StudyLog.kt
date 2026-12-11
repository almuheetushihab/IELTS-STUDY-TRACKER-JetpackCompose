package com.shihab.studytracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_logs")
data class StudyLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val skill: String,
    val minutes: Int,
    val dateEpochDay: Long,
    val note: String = ""
)