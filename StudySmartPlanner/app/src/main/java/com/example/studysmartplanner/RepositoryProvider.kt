package com.example.studysmartplanner

object RepositoryProvider {

    private val firestoreRepo by lazy {
        FirestoreCourseRepository()
    }

    fun courseRepository(): ICourseRepository = firestoreRepo
}
