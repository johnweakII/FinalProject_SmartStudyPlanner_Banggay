package com.example.studysmartplanner.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.studysmartplanner.auth.AuthState
import com.example.studysmartplanner.ui.dashboard.DashboardScreen
import com.example.studysmartplanner.ui.courses.CourseListScreen
import com.example.studysmartplanner.ui.tasks.AddEditTaskScreen
import com.example.studysmartplanner.ui.tasks.TaskListScreen
import com.example.studysmartplanner.ui.calendar.CalendarScreen
import com.example.studysmartplanner.ui.loading.LoadingScreen
import com.example.studysmartplanner.ui.login.LoginScreen
import com.example.studysmartplanner.ui.onboarding.OnboardingScreen
import com.example.studysmartplanner.ui.register.RegisterScreen
import com.example.studysmartplanner.ui.settings.SettingsScreen
import com.example.studysmartplanner.ui.splash.SplashScreen
import com.example.studysmartplanner.ui.tasks.CompletedTasksScreen
import com.example.studysmartplanner.ui.tasks.TaskViewModel
import com.example.studysmartplanner.ui.tasks.OverdueTasksScreen
import com.example.studysmartplanner.ui.courses.CourseTasksScreen
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    authState: AuthState
) {
    val startDestination = NavRoutes.SPLASH

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        composable(NavRoutes.SPLASH) {
            SplashScreen(navController)
        }

        composable(NavRoutes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(NavRoutes.DASHBOARD) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                },
                onRegisterClick = { navController.navigate(NavRoutes.REGISTER) }
            )
        }

        composable(NavRoutes.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(NavRoutes.DASHBOARD) {
                        popUpTo(NavRoutes.REGISTER) { inclusive = true }
                    }
                },
                onLoginClick = { navController.navigate(NavRoutes.LOGIN) }
            )
        }

        composable(NavRoutes.DASHBOARD) {
            val vm: TaskViewModel = viewModel()

            DashboardScreen(
                allTasks = vm.upcoming(),
                onAddTask = { navController.navigate(NavRoutes.ADD_TASK) },
                onCoursesClick = { navController.navigate(NavRoutes.COURSES) },
                onSettingsClick = { navController.navigate(NavRoutes.SETTINGS) },
                onOverdueClick = { navController.navigate(NavRoutes.OVERDUE) },
                onCompletedClick ={navController.navigate(NavRoutes.COMPLETED)}
            )
        }

        composable(NavRoutes.TASKS) {
            TaskListScreen(navController)
        }

        composable(NavRoutes.ADD_TASK) {
            AddEditTaskScreen(navController, taskId = null)
        }

        composable("edit_task/{taskId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("taskId")
            AddEditTaskScreen(navController, taskId = id)
        }

        composable(NavRoutes.CALENDAR) {
            CalendarScreen(navController)
        }

        composable(NavRoutes.COURSES) {
            CourseListScreen(navController)

        }

// View tasks under a specific course
        composable("courseTasks/{courseName}") { backStackEntry ->
            val courseName = backStackEntry.arguments?.getString("courseName") ?: "Unknown"
            CourseTasksScreen(
                navController = navController,
                courseName = courseName
            )
        }


        composable(NavRoutes.LOADING) {
            LoadingScreen(navController)
        }

        composable(NavRoutes.ONBOARDING) {
            OnboardingScreen(navController)
        }

        // 🔥 FIXED — ONLY THIS VERSION REMAINS
        composable(NavRoutes.OVERDUE) {
            OverdueTasksScreen(navController)
        }
        composable("completed") {
            CompletedTasksScreen(navController)
        }

        composable(NavRoutes.SETTINGS) {
            SettingsScreen(navController)
        }
    }
}
