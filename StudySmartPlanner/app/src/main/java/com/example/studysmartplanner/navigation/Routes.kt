package com.example.studysmartplanner.navigation

sealed class Routes(val route: String) {
    object Splash : Routes("splash")
    object Onboarding : Routes("onboarding")
    object Login : Routes("login")
    object Dashboard : Routes("dashboard")
}
