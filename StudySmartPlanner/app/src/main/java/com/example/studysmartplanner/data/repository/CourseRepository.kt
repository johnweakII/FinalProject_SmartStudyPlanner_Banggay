package com.example.studysmartplanner.data.repository


import com.example.studysmartplanner.data.remote.FirestoreService
import com.example.studysmartplanner.domain.models.Course

class CourseRepository(private val service: FirestoreService) {
    suspend fun addCourse(course: Course) = service.addCourse(course)
    suspend fun updateCourse(course: Course) = service.updateCourse(course)
    suspend fun deleteCourse(courseId: String) = service.deleteCourse(courseId)
    suspend fun getCourses(): List<Course> = service.getCourses()
    fun observeCourses(onChange: (List<Course>) -> Unit, onError: (Exception) -> Unit) = service.observeCourses(onChange, onError)
}
