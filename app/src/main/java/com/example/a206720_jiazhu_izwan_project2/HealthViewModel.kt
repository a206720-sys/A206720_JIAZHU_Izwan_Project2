package com.example.a206720_jiazhu_izwan_project2

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HealthViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = HealthDatabase.getDatabase(application).healthRecordDao()
    private val repository = HealthRepository(dao)

    val records = repository.allRecords.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    var currentName by mutableStateOf("")
    var currentWater by mutableStateOf("")
    var currentSleep by mutableStateOf("")
    var currentExercise by mutableStateOf("")

    fun updateCurrentInput(name: String, water: String, sleep: String, exercise: String) {
        currentName = name
        currentWater = water
        currentSleep = sleep
        currentExercise = exercise
    }

    fun calculateHealthStatus(): String {
        val waterValue = currentWater.toIntOrNull() ?: 0
        val sleepValue = currentSleep.toIntOrNull() ?: 0
        val exerciseValue = currentExercise.toIntOrNull() ?: 0

        return when {
            waterValue >= 8 && sleepValue >= 7 && exerciseValue >= 30 -> "Healthy"
            waterValue >= 5 && sleepValue >= 6 && exerciseValue >= 15 -> "Moderate"
            else -> "Needs Improvement"
        }
    }

    fun addRecord() {
        val record = HealthRecord(
            name = if (currentName.isBlank()) "-" else currentName,
            water = if (currentWater.isBlank()) "-" else currentWater,
            sleep = if (currentSleep.isBlank()) "-" else currentSleep,
            exercise = if (currentExercise.isBlank()) "-" else currentExercise
        )

        viewModelScope.launch {
            repository.insert(record)
        }
    }
}