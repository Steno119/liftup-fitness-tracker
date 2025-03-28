package com.example.fitnessappcs446team14.ui.pages.details

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.KpiUnit
import com.example.fitnessappcs446team14.types.Metric
import com.example.fitnessappcs446team14.types.WorkoutItem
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
    val dateFormat = SimpleDateFormat("yyyy/MM", Locale.US)
    val timeFormat = SimpleDateFormat("hh:mm a", Locale.US)
    val calendar = Calendar.getInstance()
    val snackbarHostState = remember { SnackbarHostState() }
    val clipboardManager = LocalClipboardManager.current

    var workout = uiState.currentWorkout

    LaunchedEffect(Unit) {
        onEvent(DetailsEvent.GetExercises)
    }

    LaunchedEffect(workoutId) {
        onEvent(DetailsEvent.GetDetails(workoutId))
        workout = uiState.currentWorkout
    }
    LaunchedEffect(uiState.snackbarState) {
        if (uiState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(uiState.snackbarState.message)
            onEvent(DetailsEvent.DismissSnackbar)
        }
    }

    Scaffold(
        modifier = Modifier.padding(16.dp),
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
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
                        // TODO: let the viewModel handle the navigation here
                        // Since we don't want to leave the page if saving fails somehow
                        navController.navigate("calendar")
                    }) {
                        Icon(Icons.Filled.Done, contentDescription = "Save")
                    }
                    var showDeleteDialog by remember { mutableStateOf(false) }

                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete")
                    }

                    // Confirmation Dialog
                    if (showDeleteDialog) {
                        AlertDialog(
                            onDismissRequest = { showDeleteDialog = false },
                            title = { Text("Delete Workout") },
                            text = { Text("Are you sure you want to delete this workout? This action cannot be undone.") },
                            confirmButton = {
                                Button(
                                    onClick = {
                                        workout?.let { onEvent(DetailsEvent.DeleteWorkout(it.id)) }
                                        showDeleteDialog = false
                                        navController.popBackStack() // Navigate back after deletion
                                    }
                                ) {
                                    Text("Delete")
                                }
                            },
                            dismissButton = {
                                Button(onClick = { showDeleteDialog = false }) {
                                    Text("Cancel")
                                }
                            }
                        )
                    }
                }
            )

            workout?.let { currentWorkout ->
                Text(
                    text = "Workout ID: $workoutId",
                    modifier = Modifier
                        .clickable {
                            clipboardManager.setText(androidx.compose.ui.text.AnnotatedString(workoutId))
                            Toast.makeText(context, "Copied to clipboard!", Toast.LENGTH_SHORT).show()
                        }
                        .padding(8.dp)
                )
                OutlinedTextField(
                    value = currentWorkout.workoutName,
                    onValueChange = {
                        onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(workoutName = it)))
                    },
                    label = { Text("Workout Name") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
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
                                                currentWorkout.copy(
                                                    yearMonth = dateFormat.format(
                                                        selectedDate.time
                                                    ), day = dayOfMonth
                                                )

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
                    }

                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // A switch to toggle the workout visibility
                        Text("Public Workout", style = MaterialTheme.typography.labelMedium)
                        Switch(
                            checked = currentWorkout.isPublic,
                            onCheckedChange = {
                                onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(isPublic = it)))
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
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
                                                currentWorkout.copy(
                                                    startTime = timeFormat.format(
                                                        selectedTime.time
                                                    )
                                                )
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
                                                currentWorkout.copy(
                                                    endTime = timeFormat.format(
                                                        selectedTime.time
                                                    )
                                                )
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
                    // Scroll state for the LazyColumn
                    val scrollState = rememberLazyListState()
                    val isAtBottom = remember {
                        derivedStateOf {
                            scrollState.layoutInfo.visibleItemsInfo.lastOrNull()?.index == scrollState.layoutInfo.totalItemsCount - 1 || scrollState.layoutInfo.totalItemsCount <= 0
                        }
                    }

                    // Track when the chevron is clicked
                    var scrollToBottom by remember { mutableStateOf(false) }

                    // LazyColumn that holds the workout exercises
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 64.dp), // Avoid scrolling under the Add Exercise button
                        state = scrollState // Attach the scroll state to the LazyColumn
                    ) {
                        items(currentWorkout.exercises.size) { index ->
                            val exercise = currentWorkout.exercises[index]
                            HorizontalDivider()
                            Spacer(modifier = Modifier.height(8.dp))

                            // Use the new ExerciseBox composable
                            ExerciseBox(index, exercise, uiState.exercises, currentWorkout, onEvent, { id ->
                                navController.navigate("createExercise/$id")
                            })
                        }
                    }

                    // Show the down chevron if not at the bottom
                    if (!isAtBottom.value) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 64.dp)
                                .size(40.dp) // Adjust the size of the circle
                                .background(
                                    Color.Gray,
                                    shape = CircleShape
                                ) // Circular gray background
                                .clickable {
                                    // Trigger the scroll action by updating the state
                                    scrollToBottom = true
                                }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowDownward,
                                contentDescription = "Scroll Down",
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .size(24.dp), // Adjust the size of the chevron icon
                                tint = Color.White // Optional: set the chevron icon color to white
                            )
                        }
                    }

                    // Fixed "Add Exercise" button at the bottom
                    Button(
                        onClick = {
                            val updatedWorkout = currentWorkout.copy(
                                exercises = currentWorkout.exercises + Exercise(
                                    "", emptyList(), ""
                                )
                            )
                            onEvent(DetailsEvent.EditWorkout(updatedWorkout))
                        },
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 8.dp) // Ensure the Add Exercise button isn't hidden behind the chevron
                    ) {
                        Text("Add Exercise")
                    }

                    // LaunchedEffect that responds to the scrollToBottom state change
                    LaunchedEffect(scrollToBottom) {
                        if (scrollToBottom) {
                            scrollState.animateScrollToItem(scrollState.layoutInfo.totalItemsCount - 1)
                            scrollToBottom = false // Reset the state after the scroll action
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseBox(
    index: Int,
    exercise: Exercise,
    exerciseTemplateListOld: List<Exercise>,
    currentWorkout: WorkoutItem,
    onEvent: (DetailsEvent) -> Unit,
    moveToCreateExercise: (id: String?) -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showAddDialog by remember { mutableStateOf(false) }
    var newExerciseName by remember { mutableStateOf("") }
    var expandedDropdown by remember { mutableStateOf(false) }

    var exerciseTemplateList = listOf(
        Exercise(
            name = "Bench Press",
            kpis = listOf(
                Metric(
                    name = KpiType.SETS,
                    value = "",
                    unit = KpiUnit.SETS
                ),
                Metric(
                    name = KpiType.REPS,
                    value = "",
                    unit = KpiUnit.REPS
                ),
                Metric(
                    name = KpiType.WEIGHT,
                    value = "",
                    unit = KpiUnit.KG
                )
            ),
            id = "1"
        ),
        Exercise(
            name = "Squat",
            kpis = listOf(
                Metric(
                    name = KpiType.SETS,
                    value = "",
                    unit = KpiUnit.SETS
                ),
                Metric(
                    name = KpiType.REPS,
                    value = "",
                    unit = KpiUnit.REPS
                ),
                Metric(
                    name = KpiType.WEIGHT,
                    value = "",
                    unit = KpiUnit.KG
                )
            ),
            id = "2"
        ),
        Exercise(
            name = "Deadlift",
            kpis = listOf(
                Metric(
                    name = KpiType.SETS,
                    value = "",
                    unit = KpiUnit.SETS
                ),
                Metric(
                    name = KpiType.REPS,
                    value = "",
                    unit = KpiUnit.REPS
                ),
                Metric(
                    name = KpiType.WEIGHT,
                    value = "",
                    unit = KpiUnit.KG
                )
            ),
            id = "3"
        )
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Dropdown for Exercise Selection
            ExposedDropdownMenuBox(
                expanded = expandedDropdown,
                onExpandedChange = { expandedDropdown = !expandedDropdown }
            ) {
                OutlinedTextField(
                    value = exercise.name,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Exercise") },
                    trailingIcon = {
                        Icon(Icons.Default.ArrowDownward, contentDescription = "Dropdown")
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .width(200.dp) // Set a fixed width for the dropdown button
                )

                ExposedDropdownMenu(
                    expanded = expandedDropdown,
                    onDismissRequest = { expandedDropdown = false }
                ) {
                    exerciseTemplateList.forEach { template ->
                        DropdownMenuItem(
                            text = { Text(template.name) },
                            onClick = {
                                val updatedExercises = currentWorkout.exercises.toMutableList()
                                updatedExercises[index] = template
                                onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(exercises = updatedExercises)))
                                expandedDropdown = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Add Exercise Button (Opens Dialog)
            IconButton(onClick = { showAddDialog = true }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Exercise", tint = Color.Blue)
            }

            // Edit Exercise Button (Only Enabled if an Exercise is Selected)
            IconButton(
                onClick = { moveToCreateExercise(exercise.name) },
                enabled = exerciseTemplateList.any { it.name == exercise.name }
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit Exercise",
                    tint = if (exerciseTemplateList.any { it.name == exercise.name }) Color.Blue else Color.Gray
                )
            }

            // Delete Exercise Button
            IconButton(onClick = { showDeleteDialog = true }) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete Exercise", tint = Color.Red)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        exercise.kpis.forEachIndexed { metricIndex, metric ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // KPI Type (Static Text) with Card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .align(Alignment.CenterVertically)
                        .padding(4.dp), // Padding inside the card
                    elevation = CardDefaults.cardElevation(4.dp), // Elevation to create depth
                    shape = RoundedCornerShape(8.dp), // Rounded corners
                    colors = CardDefaults.cardColors(containerColor = Color.LightGray),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp), // Padding inside the Box
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = metric.name.displayString,
                            fontSize = 24.sp, // Larger font size
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))


                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(8.dp), // Padding inside the Box
                    contentAlignment = Alignment.Center
                ) {
                    OutlinedTextField(
                        value = metric.value,
                        onValueChange = {
                            val updatedMetrics = exercise.kpis.toMutableList()
                            updatedMetrics[metricIndex] = metric.copy(value = it)
                            val updatedExercises = currentWorkout.exercises.toMutableList()
                            updatedExercises[index] = exercise.copy(kpis = updatedMetrics)
                            onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(exercises = updatedExercises)))
                        },
                        label = { Text("Value") },
                        modifier = Modifier
                            .fillMaxWidth(),
                        singleLine = true,
                        enabled = true // Make it editable, or set to false for read-only
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // KPI Unit (Static Text) with Card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .align(Alignment.CenterVertically)
                        .padding(4.dp), // Padding inside the card
                    elevation = CardDefaults.cardElevation(4.dp), // Elevation to create depth
                    shape = RoundedCornerShape(8.dp), // Rounded corners
                    colors = CardDefaults.cardColors(containerColor = Color.LightGray),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp), // Padding inside the Box
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = metric.unit.displayString,
                            fontSize = 24.sp, // Larger font size
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
            }
        }


        Spacer(modifier = Modifier.height(8.dp))
    }

    // Confirmation Dialog for Deleting an Exercise
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Confirm Deletion") },
            text = { Text("Do you really want to delete this exercise?") },
            confirmButton = {
                Button(onClick = {
                    val updatedExercises = currentWorkout.exercises.toMutableList()
                    updatedExercises.removeAt(index)
                    onEvent(DetailsEvent.EditWorkout(currentWorkout.copy(exercises = updatedExercises)))
                    showDeleteDialog = false
                }) {
                    Text("Delete")
                }
            },
            dismissButton = {
                Button(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Dialog for Adding a New Exercise
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Create New Exercise") },
            text = {
                OutlinedTextField(
                    value = newExerciseName,
                    onValueChange = { newExerciseName = it },
                    label = { Text("Exercise Name") },
                    singleLine = true
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onEvent(DetailsEvent.CreateExercises(Exercise(newExerciseName, emptyList(), ""), moveToCreateExercise))
                        showAddDialog = false
                    },
                    enabled = newExerciseName.isNotBlank()
                ) {
                    Text("Create")
                }
            },
            dismissButton = {
                Button(onClick = { showAddDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}







