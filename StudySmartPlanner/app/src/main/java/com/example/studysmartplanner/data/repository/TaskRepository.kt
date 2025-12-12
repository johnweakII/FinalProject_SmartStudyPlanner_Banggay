package com.example.studysmartplanner.data.repository

import com.example.studysmartplanner.domain.models.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.util.UUID

class TaskRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {

    private fun requireUserId(): String = auth.currentUser?.uid ?: throw IllegalStateException("No user")

    private fun tasksCollection() = firestore.collection("users").document(requireUserId()).collection("tasks")

    fun getTasksFlow(): Flow<List<Task>> = callbackFlow {
        val listener = tasksCollection().addSnapshotListener { snap, err ->
            if (err != null) { close(err); return@addSnapshotListener }
            val list = snap?.documents?.mapNotNull { doc ->
                try {
                    Task(
                        id = doc.id,
                        title = doc.getString("title") ?: "",
                        description = doc.getString("description") ?: "",
                        dueAt = doc.getLong("dueAt"),
                        dueDate = doc.getString("dueDate") ?: "",
                        completed = doc.getBoolean("completed") ?: false,
                        importance = (doc.getLong("importance") ?: 0).toInt(),
                        userId = requireUserId(),
                        courseName = doc.getString("courseName"),
                        courseId = doc.getString("courseId")
                    )
                } catch (_: Throwable) { null }
            } ?: emptyList()
            trySend(list)
        }
        awaitClose { listener.remove() }
    }

    suspend fun addTask(task: Task) {
        val id = UUID.randomUUID().toString()
        val data = mapOf(
            "title" to task.title,
            "description" to task.description,
            "dueAt" to task.dueAt,
            "dueDate" to task.dueDate,
            "completed" to task.completed,
            "importance" to task.importance,
            "courseName" to task.courseName,
            "courseId" to task.courseId
        )
        tasksCollection().document(id).set(data).await()
    }

    suspend fun updateTask(task: Task) {
        if (task.id.isBlank()) throw IllegalArgumentException("Task.id required")
        val data = mapOf(
            "title" to task.title,
            "description" to task.description,
            "dueAt" to task.dueAt,
            "dueDate" to task.dueDate,
            "completed" to task.completed,
            "importance" to task.importance,
            "courseName" to task.courseName,
            "courseId" to task.courseId
        )
        tasksCollection().document(task.id).set(data).await()
    }

    suspend fun deleteTask(taskId: String) { tasksCollection().document(taskId).delete().await() }

    suspend fun getTaskById(taskId: String): Task? {
        val doc = tasksCollection().document(taskId).get().await()
        if (!doc.exists()) return null
        return Task(
            id = doc.id,
            title = doc.getString("title") ?: "",
            description = doc.getString("description") ?: "",
            dueAt = doc.getLong("dueAt"),
            completed = doc.getBoolean("completed") ?: false,
            importance = (doc.getLong("importance") ?: 0).toInt(),
            userId = requireUserId(),
            dueDate = doc.getString("dueDate") ?: "",
            courseName = doc.getString("courseName"),
            courseId = doc.getString("courseId")
        )
    }

    suspend fun clearCompletedTasks() {
        val snap = tasksCollection().whereEqualTo("completed", true).get().await()
        snap.documents.forEach { it.reference.delete().await() }
    }
}
