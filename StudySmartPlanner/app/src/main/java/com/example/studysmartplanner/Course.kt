package com.example.studysmartplanner


import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class Course(
    @DocumentId
    var id: String = "",
    var name: String = "",
    var importance: Int = 30,
    var difficulty: Int = 50,
    var icon: String = "", // e.g. "math", "physics"
    var createdAt: Timestamp? = null,
    val units: Int
)