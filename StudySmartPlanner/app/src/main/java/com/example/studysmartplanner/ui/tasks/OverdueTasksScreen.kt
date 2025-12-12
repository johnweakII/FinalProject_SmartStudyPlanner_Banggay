package com.example.studysmartplanner.ui.tasks

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.studysmartplanner.domain.models.Task

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun OverdueTasksScreen(navController: NavController) {
    val vm: TaskViewModel = viewModel()
    val tasks by vm.tasks.collectAsState()

    val overdue = tasks.filter { t ->
        t.dueAt != null && t.dueAt!! < System.currentTimeMillis() && !t.completed
    }.sortedWith(
        compareByDescending<Task> { it.importance }.thenBy { it.dueAt ?: Long.MAX_VALUE }
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Overdue Tasks") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { pad ->
        Column(modifier = Modifier.padding(pad).padding(16.dp)) {

            if (overdue.isEmpty()) {
                Text("No overdue tasks 🎉")
                return@Column
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(overdue.size) { i ->
                    val task = overdue[i]
                    OverdueTaskItem(
                        task = task,
                        onDelete = { vm.deleteTask(task.id) }

                    )
                }
            }
        }
    }
}
