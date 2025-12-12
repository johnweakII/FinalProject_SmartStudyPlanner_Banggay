package com.example.studysmartplanner.ui.main

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.app.ActivityCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.studysmartplanner.auth.AuthState
import com.example.studysmartplanner.auth.AuthViewModel
import com.example.studysmartplanner.di.AppModule
import com.example.studysmartplanner.navigation.AppNavGraph
import com.example.studysmartplanner.navigation.BottomNavBar
import com.example.studysmartplanner.navigation.NavRoutes
import com.example.studysmartplanner.util.TaskAlarmReceiver

class MainActivity : ComponentActivity() {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔔 Create Notification Channel
        createTaskNotificationChannel()

        // 🔔 Ask Notification Permission for Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(android.Manifest.permission.POST_NOTIFICATIONS),
                1001
            )
        }

        AppModule.initialize(applicationContext)
        setContent { StudySmartPlannerApp() }
    }

    // ----------------------------------------------------------------------
    // 🔔 CREATE THE NOTIFICATION CHANNEL (correct version)
    // ----------------------------------------------------------------------
    private fun createTaskNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                TaskAlarmReceiver.CHANNEL_ID,    // MUST match your receiver!
                "Task Deadline Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Alerts you when a task is due or overdue"
                enableLights(true)
                enableVibration(true)
            }

            val manager = getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }
    }
}

// ----------------------------------------------------------------------
// UI
// ----------------------------------------------------------------------
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun StudySmartPlannerApp() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val authState by authViewModel.authState.collectAsState()

    val noBottomBarRoutes = listOf(
        NavRoutes.LOGIN,
        NavRoutes.REGISTER,
        NavRoutes.LOADING,
        NavRoutes.SPLASH,
        NavRoutes.ONBOARDING
    )

    MaterialTheme {
        Scaffold(
            bottomBar = {
                if (authState == AuthState.Authenticated &&
                    currentRoute != null &&
                    currentRoute !in noBottomBarRoutes
                ) {
                    BottomNavBar(navController)
                }
            }
        ) { padding ->
            AppNavGraph(
                navController = navController,
                authState = authState,
                modifier = Modifier.padding(padding)
            )
        }
    }
}
