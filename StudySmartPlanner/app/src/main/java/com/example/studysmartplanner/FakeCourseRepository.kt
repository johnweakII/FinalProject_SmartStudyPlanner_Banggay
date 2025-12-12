package com.example.studysmartplanner

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class FakeCourseRepository : ICourseRepository {

    private var nextId = 1
    private val courses = mutableListOf<Course>()
    private val mutex = Mutex()   // thread safety

    override suspend fun addCourse(course: Course): Course = mutex.withLock {
        val id = nextId.toString()
        nextId++

        val saved = course.copy(id = id,)
        courses.add(saved)
        saved
    }

    override suspend fun getCourses(): List<Course> = mutex.withLock {
        courses.toList()   // return a copy
    }
}
