package com.example.studysmartplanner.ui.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studysmartplanner.data.repository.TaskRepository
import com.example.studysmartplanner.domain.models.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class CalendarViewModel(
    private val repo: TaskRepository = TaskRepository()
) : ViewModel() {

    // keep a current snapshot of tasks as StateFlow so we can query synchronously
    val tasks: StateFlow<List<Task>> = repo.getTasksFlow()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun getTasksForDate(dateMillis: Long): List<Task> {
        // compare day buckets (simple, reliable)
        val oneDay = 24L * 60 * 60 * 1000
        val dayBucket = dateMillis / oneDay
        return tasks.value.filter { task ->
            task.dueAt != null && (task.dueAt!! / oneDay) == dayBucket
        }
    }
}
