package com.example.studysmartplanner.data.mapper

import com.example.studysmartplanner.data.local.TaskEntity
import com.example.studysmartplanner.domain.models.Task

fun TaskEntity.toDomain() = Task(
    id = id,
    title = title,
    description = description,
    dueAt = dueAt,
    completed = completed,
    importance = importance,
    userId = userId,
    dueDate=dueDate,
    courseId = courseId
)

fun Task.toEntity() = TaskEntity(
    id = id,
    title = title,
    description = description,
    dueAt = dueAt,
    completed = completed,
    importance = importance,
    userId = userId,
    dueDate = dueDate,
    courseId = courseId
)
