package com.example.studysmartplanner.data.repository

import com.example.studysmartplanner.data.local.dao.TaskDao


import com.example.studysmartplanner.data.mapper.toDomain
import com.example.studysmartplanner.data.mapper.toEntity
import com.example.studysmartplanner.domain.models.Task
import com.example.studysmartplanner.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TaskRepositoryImpl(
    private val dao: TaskDao
) : TaskRepository {

    override fun getTasks(): Flow<List<Task>> =
        dao.getAllTasks().map { list ->
            list.map { it.toDomain() }
        }

    override suspend fun addTask(task: Task) {
        dao.insertTask(task.toEntity())
    }

    override suspend fun updateTask(task: Task) {
        dao.updateTask(task.toEntity())
    }

    override suspend fun deleteTask(task: Task) {
        dao.deleteTask(task.toEntity())
    }

    override suspend fun setCompleted(taskId: Int, completed: Boolean) {
        dao.setTaskCompleted(taskId, completed)
    }
}
