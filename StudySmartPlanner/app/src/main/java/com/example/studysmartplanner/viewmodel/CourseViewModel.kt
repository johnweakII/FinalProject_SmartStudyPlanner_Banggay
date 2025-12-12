package com.example.studysmartplanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studysmartplanner.Course
import com.example.studysmartplanner.ICourseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CourseViewModel(
    private val repo: ICourseRepository
) : ViewModel() {

    private val _courses = MutableStateFlow<List<Course>>(emptyList())
    val courses: StateFlow<List<Course>> = _courses

    fun loadCourses() {
        viewModelScope.launch {
            _courses.value = repo.getCourses()
        }
    }

    fun addCourse(name: String, units: Int) {
        viewModelScope.launch {
            repo.addCourse(Course(name = name, units = units))
            _courses.value = repo.getCourses() // refresh list
        }
    }
}
