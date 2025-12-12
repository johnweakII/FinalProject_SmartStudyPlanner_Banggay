package com.example.studysmartplanner.ui.tasks

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studysmartplanner.data.repository.TaskRepository
import com.example.studysmartplanner.domain.models.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId
import android.content.Context
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Intent
import androidx.work.*
import com.example.studysmartplanner.util.TaskAlarmReceiver
import com.example.studysmartplanner.util.TaskNotificationWorker
import java.util.concurrent.TimeUnit
import java.util.*

class TaskViewModel(private val repo: TaskRepository = TaskRepository()) : ViewModel() {

    val tasks: StateFlow<List<Task>> = repo.getTasksFlow()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    private var selectedDueAt: Long? = null
    private val now get() = System.currentTimeMillis()
    private val oneDayMs = 24L * 60 * 60 * 1000

    @RequiresApi(Build.VERSION_CODES.O)
    private fun startOfDay() = LocalDate.now()
        .atStartOfDay(ZoneId.systemDefault())
        .toInstant().toEpochMilli()

    fun toggleCompleted(task: Task, isCompleted: Boolean) =
        viewModelScope.launch { repo.updateTask(task.copy(completed = isCompleted)) }

    fun addTask(task: Task) = viewModelScope.launch { repo.addTask(task.copy(dueAt = selectedDueAt)) }
    fun updateTask(task: Task) = viewModelScope.launch { repo.updateTask(task.copy(dueAt = selectedDueAt ?: task.dueAt)) }
    fun deleteTask(id: String) = viewModelScope.launch { repo.deleteTask(id) }
    fun clearCompletedTasks() = viewModelScope.launch { repo.clearCompletedTasks() }

    suspend fun getTaskById(id: String) = repo.getTaskById(id)

    fun updateDueDate(millis: Long?) { selectedDueAt = millis }

    fun overdueTasks() = tasks.value.filter {
        it.dueAt != null && it.dueAt!! < now && !it.completed
    }.sortedByDescending { it.importance }

    @RequiresApi(Build.VERSION_CODES.O)
    fun tasksToday(): List<Task> {
        val start = startOfDay()
        val end = start + oneDayMs
        return tasks.value.filter {
            it.dueAt != null && it.dueAt!! in start until end && !it.completed
        }.sortedByDescending { it.importance }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun tasksTomorrow(): List<Task> {
        val start = startOfDay() + oneDayMs
        val end = start + oneDayMs
        return tasks.value.filter {
            it.dueAt != null && it.dueAt!! in start until end && !it.completed
        }.sortedByDescending { it.importance }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun tasksNext7Days(): List<Task> {
        val start = startOfDay() + oneDayMs
        val end = start + (7 * oneDayMs)
        return tasks.value.filter {
            it.dueAt != null && it.dueAt!! in start until end && !it.completed
        }.sortedByDescending { it.importance }
    }

    fun upcoming() = tasks.value.filter {
        it.dueAt != null && it.dueAt!! > now && !it.completed
    }.sortedByDescending { it.importance }
}

