package com.example.studysmartplanner.navigation

import androidx.navigation.NavController

fun NavController.navigateSingleTop(route: String) {
    this.navigate(route) {
        popUpTo(graph.startDestinationId)
        launchSingleTop = true
    }
}
