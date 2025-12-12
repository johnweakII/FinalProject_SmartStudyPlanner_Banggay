package com.example.studysmartplanner.ui.loading

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.studysmartplanner.di.AppModule
import com.example.studysmartplanner.navigation.NavRoutes
import kotlinx.coroutines.delay

@Composable
fun LoadingScreen(navController: NavController) {
    val isLoggedInFlow = AppModule.dataStore.isLoggedIn
    val isLoggedIn by isLoggedInFlow.collectAsState(initial = false)

    LaunchedEffect(isLoggedIn) {
        delay(900)
        if (isLoggedIn) {
            navController.navigate(NavRoutes.DASHBOARD) { popUpTo(0) }
        } else {
            navController.navigate(NavRoutes.LOGIN) { popUpTo(0) }
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
    }
}
