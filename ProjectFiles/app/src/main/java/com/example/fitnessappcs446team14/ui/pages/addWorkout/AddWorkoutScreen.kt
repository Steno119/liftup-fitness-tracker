package com.example.fitnessappcs446team14.ui.pages.addWorkout

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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

    var showDialog by remember { mutableStateOf(false) }
    var newTemplateName by remember { mutableStateOf("") }

    val isButtonEnabled = uiState.workoutName.isNotEmpty() &&
            uiState.date.isNotEmpty() &&
            uiState.startTime.isNotEmpty() &&
            uiState.endTime.isNotEmpty()

    LaunchedEffect(Unit) {
        onEvent(AddWorkoutEvent.GetTemplates)
        onEvent(AddWorkoutEvent.GetPrivacyDefault)
    }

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
                },
                actions = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(0.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Public",
                            style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray)
                        )

                        Switch(
                            checked = uiState.isPublic,
                            onCheckedChange = { onEvent(AddWorkoutEvent.FlipPublicToggle) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colorScheme.primary,
                                checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                            )
                        )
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

            // Template Selection Row
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                var selectedTemplate by remember { mutableStateOf<WorkoutItem?>(uiState.currentTemplate) }
                val templates = listOf(null) + uiState.Templates
                var expanded by remember { mutableStateOf(false) }

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = it }
                ) {
                    OutlinedTextField(
                        value = selectedTemplate?.workoutName ?: "No template",
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier
                            .width(220.dp) // Explicit width instead of weight
                            .menuAnchor()
                            .clickable { expanded = true }
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        templates.forEach { template ->
                            DropdownMenuItem(
                                text = { Text(template?.workoutName ?: "No template") },
                                onClick = {
                                    selectedTemplate = template
                                    expanded = false
                                    onEvent(AddWorkoutEvent.ChooseTemplate(template ?: return@DropdownMenuItem))
                                }
                            )
                        }
                    }
                }

                IconButton(
                    onClick = { showDialog = true },
                    modifier = Modifier
                        .size(36.dp)
                        .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Add Template")
                }


                IconButton(
                    onClick = { navController.navigate("createTemplate/${selectedTemplate?.id}") },
                    enabled = selectedTemplate != null,
                    modifier = Modifier
                        .size(36.dp)
                        .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                ) {
                    Icon(
                        Icons.Filled.Edit,
                        contentDescription = "Edit Template",
                        tint = if (selectedTemplate != null) Color.Black else Color.Gray
                    )
                }
            }


            // Popup Dialog
            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text("New Template") },
                    text = {
                        Column {
                            Text("What is the name of your new template?")
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedTextField(
                                value = newTemplateName,
                                onValueChange = { newTemplateName = it },
                                label = { Text("Template Name") }
                            )
                        }
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                onEvent(AddWorkoutEvent.CreateTemplate(WorkoutItem(workoutName = newTemplateName), { id ->
                                    navController.navigate("createTemplate/$id")
                                }))
                                newTemplateName = "" // Reset input field
                                showDialog = false // Close dialog
                            },
                            enabled = newTemplateName.isNotBlank() // Button is only enabled if name is not empty
                        ) {
                            Text("Create")
                        }
                    },
                    dismissButton = {
                        Button(
                            onClick = { showDialog = false }
                        ) {
                            Text("Cancel")
                        }
                    }
                )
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
                        isPublic = uiState.isPublic,
                    )
                    onEvent(
                        AddWorkoutEvent.AddWorkout(newWorkout, uiState.currentTemplate) { id ->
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
