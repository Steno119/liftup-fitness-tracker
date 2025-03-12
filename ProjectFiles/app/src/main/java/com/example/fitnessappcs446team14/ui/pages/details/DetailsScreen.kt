package com.example.fitnessappcs446team14.ui.pages.details

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.types.toDisplayString
import com.example.fitnessappcs446team14.ui.pages.details.userActions.DetailsEvent
import com.example.fitnessappcs446team14.ui.pages.details.userActions.DetailsUIState
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    navController: NavHostController,
    workoutId: String,
    uiState: DetailsUIState,
    onEvent: (DetailsEvent) -> Unit
) {
    val context = LocalContext.current
    val dateFormat = SimpleDateFormat("yyyy/MM/dd", Locale.US)
    val timeFormat = SimpleDateFormat("hh:mm a", Locale.US)
    val calendar = Calendar.getInstance()

    var workout = uiState.currentWorkout

    LaunchedEffect(workoutId) {
        onEvent(DetailsEvent.GetDetails(workoutId))
        workout = uiState.currentWorkout
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        TopAppBar(
            title = { Text("Workout Details") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Filled.ChevronLeft, contentDescription = "Back")
                }
            },
            actions = {
                IconButton(onClick = {
                    workout?.let { onEvent(DetailsEvent.SaveWorkout(it)) }
                    navController.navigate("calendar")
                }) {
                    Icon(Icons.Filled.Done, contentDescription = "Save")
                }
                IconButton(onClick = { workout?.let { onEvent(DetailsEvent.DeleteWorkout(it.id)) } }) {
                    Icon(Icons.Filled.Delete, contentDescription = "Delete")
                }
            }
        )

        workout?.let { currentWorkout ->
            OutlinedTextField(
                value = currentWorkout.workoutName,
                onValueChange = {
                    onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(workoutName = it)))
                },
                label = { Text("Workout Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Workout Date", style = MaterialTheme.typography.labelMedium)
            Button(
                onClick = {
                    val datePicker = DatePickerDialog(
                        context,
                        { _, year, month, dayOfMonth ->
                            val selectedDate = Calendar.getInstance().apply {
                                set(Calendar.YEAR, year)
                                set(Calendar.MONTH, month)
                                set(Calendar.DAY_OF_MONTH, dayOfMonth)
                            }
                            onEvent(
                                DetailsEvent.EditWorkout(
                                    // Need to set first 7 characters of the date string to be the year/month
                                    // YearMonth is in the format "yyyy/MM", so we need to format the date to match
                                    // Then turn the last two chars into the day
                                    currentWorkout.copy(yearMonth = dateFormat.format(selectedDate.time), day = dayOfMonth)

                                )
                            )
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                    )
                    datePicker.show()
                }
            ) {
                Text(text = currentWorkout.yearMonth + "/" + (if (currentWorkout.day < 10) "0" else "") + currentWorkout.day)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Start Time", style = MaterialTheme.typography.labelMedium)
                    Button(
                        onClick = {
                            val timePicker = TimePickerDialog(
                                context,
                                { _, hour, minute ->
                                    val selectedTime = Calendar.getInstance().apply {
                                        set(Calendar.HOUR_OF_DAY, hour)
                                        set(Calendar.MINUTE, minute)
                                    }
                                    onEvent(
                                        DetailsEvent.EditWorkout(
                                            currentWorkout.copy(startTime = timeFormat.format(selectedTime.time))
                                        )
                                    )
                                },
                                calendar.get(Calendar.HOUR_OF_DAY),
                                calendar.get(Calendar.MINUTE),
                                false
                            )
                            timePicker.show()
                        }
                    ) {
                        Text(text = currentWorkout.startTime)
                    }
                }

                Column {
                    Text("End Time", style = MaterialTheme.typography.labelMedium)
                    Button(
                        onClick = {
                            val timePicker = TimePickerDialog(
                                context,
                                { _, hour, minute ->
                                    val selectedTime = Calendar.getInstance().apply {
                                        set(Calendar.HOUR_OF_DAY, hour)
                                        set(Calendar.MINUTE, minute)
                                    }
                                    onEvent(
                                        DetailsEvent.EditWorkout(
                                            currentWorkout.copy(endTime = timeFormat.format(selectedTime.time))
                                        )
                                    )
                                },
                                calendar.get(Calendar.HOUR_OF_DAY),
                                calendar.get(Calendar.MINUTE),
                                false
                            )
                            timePicker.show()
                        }
                    ) {
                        Text(text = currentWorkout.endTime)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Exercises", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxSize()) {
                // LazyColumn will take up all available space except for the Add Exercise button
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 72.dp) // Add padding to the bottom to avoid scrolling under the button
                ) {
                    items(currentWorkout.exercises.size) { index ->
                        val exercise = currentWorkout.exercises[index]
                        HorizontalDivider()
                        Spacer(modifier = Modifier.height(8.dp))

                        // Use the new ExerciseBox composable
                        ExerciseBox(index, exercise, currentWorkout, onEvent)
                    }
                }

                // Fixed "Add Exercise" button at the bottom
                Button(
                    onClick = {
                        val updatedWorkout = currentWorkout.copy(
                            exercises = currentWorkout.exercises + Exercise(
                                "", KpiType.NA, "", KpiType.NA, "", KpiType.NA, "", KpiType.NA, ""
                            )
                        )
                        onEvent(DetailsEvent.EditWorkout(updatedWorkout))
                    },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp) // Add padding for spacing
                ) {
                    Text("Add Exercise")
                }
            }
        }
    }
}


@Composable
fun ExerciseBox(
    index: Int,
    exercise: Exercise,
    currentWorkout: WorkoutItem,
    onEvent: (DetailsEvent) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Exercise Name Input
        OutlinedTextField(
            value = exercise.name,
            onValueChange = {
                val updatedExercises = currentWorkout.exercises.toMutableList()
                updatedExercises[index] = exercise.copy(name = it)
                onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(exercises = updatedExercises)))
            },
            label = { Text("Exercise Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // KPI 1
        KpiInput(
            1,
            exercise.kpiType1,
            exercise.kpiValue1,
            { kpiType, kpiValue ->
                val updatedExercises = currentWorkout.exercises.toMutableList()
                updatedExercises[index] = exercise.copy(kpiType1 = kpiType, kpiValue1 = kpiValue)
                onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(exercises = updatedExercises)))
            }
        )

        // KPI 2
        KpiInput(
            2,
            exercise.kpiType2,
            exercise.kpiValue2,
            { kpiType, kpiValue ->
                val updatedExercises = currentWorkout.exercises.toMutableList()
                updatedExercises[index] = exercise.copy(kpiType2 = kpiType, kpiValue2 = kpiValue)
                onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(exercises = updatedExercises)))
            }
        )

        // KPI 3
        KpiInput(
            3,
            exercise.kpiType3,
            exercise.kpiValue3,
            { kpiType, kpiValue ->
                val updatedExercises = currentWorkout.exercises.toMutableList()
                updatedExercises[index] = exercise.copy(kpiType3 = kpiType, kpiValue3 = kpiValue)
                onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(exercises = updatedExercises)))
            }
        )

        // KPI 4
        KpiInput(
            4,
            exercise.kpiType4,
            exercise.kpiValue4,
            { kpiType, kpiValue ->
                val updatedExercises = currentWorkout.exercises.toMutableList()
                updatedExercises[index] = exercise.copy(kpiType4 = kpiType, kpiValue4 = kpiValue)
                onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(exercises = updatedExercises)))
            }
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun KpiInput(
    kpiNumber: Int,
    kpiType: KpiType,
    kpiValue: String,
    onValueChange: (KpiType, String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) } // To control dropdown visibility

    Column {
        Text("KPI " + kpiNumber.toString(), style = MaterialTheme.typography.labelMedium)

        Row(verticalAlignment = Alignment.CenterVertically) {
            // Button to show the dropdown
            Button(onClick = { expanded = !expanded }) {
                Text(kpiType.toDisplayString()) // Displays the current selected KPI type
            }

            Spacer(modifier = Modifier.width(8.dp))

            // TextField for the value
            OutlinedTextField(
                value = kpiValue,
                onValueChange = { onValueChange(kpiType, it) },
                label = { Text("Value") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
        }

        // DropdownMenu for selecting a new KPI type
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false } // Dismiss the dropdown when clicked outside
        ) {
            KpiType.values().forEach { type ->
                DropdownMenuItem(
                    text = { Text(type.toDisplayString()) },
                    onClick = {
                    onValueChange(type, kpiValue) // Update the KPI type without changing the value
                    expanded = false // Close the dropdown after selection
                })
            }
        }
    }
}

