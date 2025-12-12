package com.example.studysmartplanner.ui.courses

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.studysmartplanner.ui.tasks.TaskViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CourseListScreen(navController: NavController) {
    val vm: TaskViewModel = viewModel()
    val tasks by vm.tasks.collectAsState()

    // Group tasks by courseName (use "Uncategorized" if null or blank)
    val grouped = tasks
        .groupBy { it.courseName?.trim().takeIf { it?.isNotEmpty() == true } ?: "Uncategorized" }
        .toSortedMap(compareBy { it.lowercase(Locale.getDefault()) })

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Courses") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .padding(16.dp)
        ) {
            if (grouped.isEmpty()) {
                Text(
                    text = "No courses yet.\nAdd tasks and assign course names!",
                    style = MaterialTheme.typography.bodyLarge
                )
                return@Column
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(grouped.keys.toList()) { courseName ->
                    val courseTasks = grouped[courseName] ?: emptyList()
                    CourseItemCard(
                        courseName = courseName,
                        taskCount = courseTasks.size,
                        onClick = {
                            // Navigate to CourseTasksScreen with courseName
                            navController.navigate("courseTasks/$courseName")
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CourseItemCard(
    courseName: String,
    taskCount: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = courseName,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "$taskCount tasks",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
