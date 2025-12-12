package com.example.studysmartplanner


interface ICourseRepository {
    suspend fun addCourse(course: Course): Course
    suspend fun getCourses(): List<Course>   // NEW — DO NOT IMPLEMENT YET
}