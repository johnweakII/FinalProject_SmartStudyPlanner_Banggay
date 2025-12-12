package com.example.studysmartplanner.di

import android.content.Context
import com.example.studysmartplanner.data.DataStoreManager

object AppModule {
    lateinit var dataStore: DataStoreManager

    fun initialize(context: Context) {
        dataStore = DataStoreManager(context)
    }
}
