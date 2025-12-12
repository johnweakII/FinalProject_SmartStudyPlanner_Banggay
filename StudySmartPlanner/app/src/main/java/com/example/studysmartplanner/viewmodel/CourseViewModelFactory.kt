package com.example.studysmartplanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.studysmartplanner.RepositoryProvider

class CourseViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CourseViewModel::class.java)) {
            return CourseViewModel(RepositoryProvider.courseRepository()) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
