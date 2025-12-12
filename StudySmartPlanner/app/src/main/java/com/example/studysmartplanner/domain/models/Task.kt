package com.example.studysmartplanner.domain.models

data class Task(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val dueAt: Long? = null,      // epoch millis only
    var completed: Boolean = false,
    val importance: Int = 0,
    val userId: String = "",
    val dueDate:String="",
    val courseId: String? = null,
    val courseName: String? = null
)
