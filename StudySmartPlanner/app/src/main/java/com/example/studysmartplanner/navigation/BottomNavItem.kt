package com.example.studysmartplanner.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
) {
    object Dashboard : BottomNavItem(NavRoutes.DASHBOARD, Icons.Filled.Home, "Home")
    object Courses : BottomNavItem(NavRoutes.COURSES, Icons.Filled.MenuBook, "Courses")
    object Tasks : BottomNavItem(NavRoutes.TASKS, Icons.Filled.List, "Tasks")
    object Calendar : BottomNavItem(NavRoutes.CALENDAR, Icons.Filled.DateRange, "Calendar")
    object Settings : BottomNavItem(NavRoutes.SETTINGS, Icons.Filled.Settings, "Settings")
}
