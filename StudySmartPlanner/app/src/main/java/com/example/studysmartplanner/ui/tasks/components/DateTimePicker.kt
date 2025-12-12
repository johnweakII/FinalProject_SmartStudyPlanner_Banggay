package com.example.studysmartplanner.ui.tasks.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp
import java.time.*

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DateTimePicker(
    initialMillis: Long?,
    onDateTimeSelected: (Long) -> Unit
) {
    var showTimePicker by remember { mutableStateOf(false) }

    // ---------------------------
    // DATE PICKER STATE
    // ---------------------------
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialMillis ?: System.currentTimeMillis()
    )

    // ---------------------------
    // TIME PICKER STATE (REAL FIX)
    // ---------------------------
    val timePickerState = remember {
        TimePickerState(
            initialHour = LocalTime.now().hour,
            initialMinute = LocalTime.now().minute,
            is24Hour = true
        )
    }

    // ---------------------------
    // DATE PICKER DIALOG
    // ---------------------------
    if (!showTimePicker) {
        DatePickerDialog(
            onDismissRequest = { },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (datePickerState.selectedDateMillis != null) {
                            showTimePicker = true
                        }
                    }
                ) {
                    Text("Next")
                }
            },
            dismissButton = {
                TextButton(onClick = {}) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    // ---------------------------
    // TIME PICKER DIALOG
    // ---------------------------
    if (showTimePicker) {
        Dialog(onDismissRequest = { }) {
            Surface(
                shape = MaterialTheme.shapes.medium
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        text = "Select Time",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // ✔ Correct usage for your Material3 version
                    TimeInput(state = timePickerState)

                    Spacer(modifier = Modifier.height(16.dp))

                    Row {
                        TextButton(onClick = { showTimePicker = false }) {
                            Text("Back")
                        }

                        Spacer(modifier = Modifier.weight(1f))

                        TextButton(onClick = {

                            val dateMillis = datePickerState.selectedDateMillis
                                ?: System.currentTimeMillis()

                            val selectedDate = Instant.ofEpochMilli(dateMillis)
                                .atZone(ZoneId.systemDefault())
                                .toLocalDate()

                            val selectedTime = LocalTime.of(
                                timePickerState.hour,
                                timePickerState.minute
                            )

                            val finalDateTime = LocalDateTime.of(
                                selectedDate,
                                selectedTime
                            )

                            val finalMillis = finalDateTime
                                .atZone(ZoneId.systemDefault())
                                .toInstant()
                                .toEpochMilli()

                            onDateTimeSelected(finalMillis)

                        }) {
                            Text("Confirm")
                        }
                    }
                }
            }
        }
    }
}
