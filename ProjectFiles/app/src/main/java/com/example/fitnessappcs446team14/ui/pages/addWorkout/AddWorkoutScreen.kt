package com.example.fitnessappcs446team14.ui.pages.addWorkout

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.ui.pages.addWorkout.userActions.AddWorkoutEvent
import com.example.fitnessappcs446team14.ui.pages.addWorkout.userActions.AddWorkoutUIState
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddWorkoutScreen(
    navController: NavHostController,
    uiState: AddWorkoutUIState,
    onEvent: (AddWorkoutEvent) -> Unit
) {
    val context = LocalContext.current
    val dateFormat = SimpleDateFormat("yyyy/MM/dd", Locale.US)
    val timeFormat = SimpleDateFormat("hh:mm a", Locale.US)
    val calendar = Calendar.getInstance()
    val snackbarHostState = remember { SnackbarHostState() }

    val isButtonEnabled = uiState.workoutName.isNotEmpty() &&
            uiState.date.isNotEmpty() &&
            uiState.startTime.isNotEmpty() &&
            uiState.endTime.isNotEmpty()

    LaunchedEffect(uiState.snackbarState) {
        if (uiState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(uiState.snackbarState.message)
            onEvent(AddWorkoutEvent.DismissSnackbar)
        }
    }
    Scaffold (
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = Modifier.padding(16.dp)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
        ) {
            TopAppBar(
                title = { Text("Add Workout") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Back")
                    }
                }
            )

            OutlinedTextField(
                value = uiState.workoutName,
                onValueChange = { onEvent(AddWorkoutEvent.UpdateWorkoutName(it)) },
                label = { Text("Workout Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Date Picker Row
            Button(
                onClick = {
                    val datePicker = DatePickerDialog(
                        context,
                        { _, year, month, dayOfMonth ->
                            val selectedDate = Calendar.getInstance().apply {
                                set(year, month, dayOfMonth)
                            }
                            onEvent(AddWorkoutEvent.UpdateDate(dateFormat.format(selectedDate.time)))
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                    )
                    datePicker.show()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = uiState.date.ifEmpty { "Select Date" }, textAlign = TextAlign.Center)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Time Pickers Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        val timePicker = TimePickerDialog(
                            context,
                            { _, hour, minute ->
                                val selectedTime = Calendar.getInstance().apply {
                                    set(Calendar.HOUR_OF_DAY, hour)
                                    set(Calendar.MINUTE, minute)
                                }
                                val formattedStartTime = timeFormat.format(selectedTime.time)
                                onEvent(AddWorkoutEvent.UpdateStartTime(formattedStartTime))

                                // Auto-set end time if not selected
                                if (uiState.endTime.isEmpty()) {
                                    val endTime = Calendar.getInstance().apply {
                                        set(Calendar.HOUR_OF_DAY, hour)
                                        set(Calendar.MINUTE, minute)
                                        add(Calendar.HOUR_OF_DAY, 1) // Add 1 hour to start time
                                    }
                                    onEvent(AddWorkoutEvent.UpdateEndTime(timeFormat.format(endTime.time)))
                                }
                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            false
                        )
                        timePicker.show()
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = uiState.startTime.ifEmpty { "Start Time" }, textAlign = TextAlign.Center)
                }

                Spacer(modifier = Modifier.width(16.dp))

                Button(
                    onClick = {
                        val timePicker = TimePickerDialog(
                            context,
                            { _, hour, minute ->
                                val selectedTime = Calendar.getInstance().apply {
                                    set(Calendar.HOUR_OF_DAY, hour)
                                    set(Calendar.MINUTE, minute)
                                }
                                onEvent(AddWorkoutEvent.UpdateEndTime(timeFormat.format(selectedTime.time)))
                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            false
                        )
                        timePicker.show()
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = uiState.endTime.ifEmpty { "End Time" }, textAlign = TextAlign.Center)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val newWorkout = WorkoutItem(
                        id = "",
                        workoutName = uiState.workoutName,
                        yearMonth = uiState.date.substring(0, 7),
                        day = uiState.date.substring(8, 10).toInt(),
                        startTime = uiState.startTime,
                        endTime = uiState.endTime,
                    )
                    onEvent(
                        AddWorkoutEvent.AddWorkout(newWorkout) { id ->
                            navController.navigate("details/$id")
                        }
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = isButtonEnabled
            ) {
                Text("Add Workout")
            }
        }
    }
}
