package com.example.studysmartplanner.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val uid: Long = 0L,

    @ColumnInfo(name = "task_id")
    val id: String,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "description")
    val description: String,

    @ColumnInfo(name = "dueAt")
    val dueAt: Long?,            // epoch millis ONLY ✔

    @ColumnInfo(name = "dueDate")
    val dueDate: String,
    @ColumnInfo(name = "completed")
    val completed: Boolean,

    @ColumnInfo(name = "importance")
    val importance: Int,

    @ColumnInfo(name = "user_id")
    val userId: String,

    @ColumnInfo(name = "course_id") val courseId: String? = null
)
