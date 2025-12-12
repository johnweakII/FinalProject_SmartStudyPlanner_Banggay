package com.example.studysmartplanner


import android.app.Application
import com.google.firebase.FirebaseApp

class StudySmartPlannerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}
