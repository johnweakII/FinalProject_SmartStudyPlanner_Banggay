package com.example.studysmartplanner.ui.calendar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.DatePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(
    navController: NavController,
    viewModel: CalendarViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val tasks by viewModel.tasks.collectAsState()

    val datePickerState = rememberDatePickerState()
    val selectedDate = datePickerState.selectedDateMillis

    val tasksForDay = remember(selectedDate, tasks) {
        if (selectedDate != null) viewModel.getTasksForDate(selectedDate)
        else emptyList()
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Calendar") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("add_task") }) {
                Text("+")
            }
        }
    ) { padding ->

        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            DatePicker(
                state = datePickerState,
                showModeToggle = true
            )

            Spacer(Modifier.height(20.dp))

            Text(
                "Tasks for selected day",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(10.dp))

            if (tasksForDay.isEmpty()) {
                Text("No tasks due on this day.")
            } else {
                LazyColumn {
                    items(tasksForDay.size) { index ->
                        val task = tasksForDay[index]
                        TaskCalendarItem(task)
                    }
                }
            }
        }
    }
}
