package com.example.studysmartplanner.domain.models

data class Course(
    var id: String = "",
    val name: String = "",
    var createdAt: com.google.firebase.Timestamp? = null
)
