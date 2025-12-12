package com.example.studysmartplanner.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import com.example.studysmartplanner.navigation.BottomNavItem

@Composable
fun BottomNavigationBar(navController: NavHostController, currentDestination: NavDestination?) {

    val items = listOf(
        BottomNavItem.Dashboard,
        BottomNavItem.Courses,
        BottomNavItem.Tasks,
        BottomNavItem.Calendar,
        BottomNavItem.Settings
    )

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentDestination?.route == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        launchSingleTop = true
                    }
                },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) }
            )
        }
    }
}
