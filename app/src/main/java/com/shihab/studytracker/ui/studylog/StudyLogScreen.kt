package com.shihab.studytracker.ui.studylog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.shihab.studytracker.data.StudyLog
import java.time.LocalDate


private val skills = listOf("Listening", "Reading", "Writing", "Speaking")

@Composable
fun StudyLogScreen(
    modifier: Modifier = Modifier,
    viewModel: StudyLogViewModel = hiltViewModel()
) {
    val logs by viewModel.logs.collectAsState()

    var selectedSkill by remember { mutableStateOf(skills.first()) }
    var minutes by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(16.dp)) {
        Text("Add Study Log", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            skills.forEach { skill ->
                FilterChip(
                    selected = selectedSkill == skill,
                    onClick = { selectedSkill = skill },
                    label = { Text(skill) }
                )
            }
        }

        OutlinedTextField(
            value = minutes,
            onValueChange = { minutes = it.filter { c -> c.isDigit() } },
            label = { Text("Minutes") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("Note (optional)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))
        Button(
            onClick = {
                val m = minutes.toIntOrNull()
                if (m != null && m > 0) {
                    viewModel.addLog(selectedSkill, m, note.trim())
                    minutes = ""
                    note = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Save") }

        Spacer(Modifier.height(16.dp))
        Text("History", style = MaterialTheme.typography.titleLarge)

        if (logs.isEmpty()) {
            Text("No logs yet. Add your first study session!")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(logs, key = { it.id }) { log ->
                    StudyLogItem(log = log, onDelete = { viewModel.deleteLog(log) })
                }
            }
        }
    }
}

@Composable
private fun StudyLogItem(log: StudyLog, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("${log.skill} - ${log.minutes} min", style = MaterialTheme.typography.titleMedium)
                Text(LocalDate.ofEpochDay(log.dateEpochDay).toString())
                if (log.note.isNotBlank()) Text(log.note)
            }
            TextButton(onClick = onDelete) { Text("Delete") }
        }
    }
}