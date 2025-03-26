package com.example.fitnessappcs446team14.ui.pages.calendar

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.ui.pages.calendar.userActions.CalendarEvent
import java.util.*
import com.example.fitnessappcs446team14.ui.pages.calendar.userActions.CalendarUiState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.ui.platform.LocalContext
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.material3.Card
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import com.example.fitnessappcs446team14.ui.components.BottomNavigationBar
import androidx.navigation.NavHostController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(
    uiState: CalendarUiState,
    navController: NavHostController,
    onCalendarEvent: (CalendarEvent) -> Unit,
) {
    val context = LocalContext.current

    val snackbarHostState = remember { SnackbarHostState() }

    // Use the current month from the uiState directly (it's already in the "yyyy/MM" format)
    val currentMonthFormatted = uiState.currentMonth.ifEmpty {
        // If the currentMonth is empty, use the current month in "yyyy/MM" format
        SimpleDateFormat("yyyy/MM", Locale.US).format(Date())
    }

    // Extract the current year and month index from the formatted string
    val currentYear = currentMonthFormatted.substring(0, 4).toInt()
    val currentMonthIndex = currentMonthFormatted.substring(5, 7).toInt() - 1

    // Automatically load the events for the current month on screen creation
    LaunchedEffect(Unit) {
        onCalendarEvent(CalendarEvent.GetMonth(currentMonthFormatted))
    }
    LaunchedEffect(uiState.snackbarState) {
        if (uiState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(uiState.snackbarState.message)
            onCalendarEvent(CalendarEvent.DismissSnackbar)
        }
    }

    // Function to navigate to the full workout page (temporary)
    fun navigateToWorkoutDetails() {
        // Navigate to workout details page here (for now placeholder)
        navController.navigate("workoutDetails")
    }

    val formattedMonth = runCatching {
        val parsedDate = SimpleDateFormat("yyyy/MM", Locale.US).parse(uiState.currentMonth)
        SimpleDateFormat("MMMM yyyy", Locale.US).format(parsedDate!!)
    }.getOrElse { "Unknown Month" } // Fallback if parsing fails

    // Scaffold Layout
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calendar") },
                actions = {
                    IconButton(onClick = { onCalendarEvent(CalendarEvent.ShowAddEventDialog(true, "")) }) {
                        Icon(Icons.Filled.Add, contentDescription = "Add Event")
                    }
                }
            )
        },
        bottomBar = { BottomNavigationBar(navController) },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        content = {
            Column(modifier = Modifier.padding(it), verticalArrangement = Arrangement.Center) {
                // Switch month buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = {
                        // Move to the previous month
                        val prevMonthCalendar = Calendar.getInstance()
                        prevMonthCalendar.time = SimpleDateFormat("yyyy/MM", Locale.US).parse(currentMonthFormatted)!!
                        prevMonthCalendar.add(Calendar.MONTH, -1)
                        val prevMonth = SimpleDateFormat("yyyy/MM", Locale.US).format(prevMonthCalendar.time)
                        onCalendarEvent(CalendarEvent.GetMonth(prevMonth))
                    }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Previous Month")
                    }

                    Text(
                        text = formattedMonth,
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )

                    IconButton(onClick = {
                        // Move to the next month
                        val nextMonthCalendar = Calendar.getInstance()
                        nextMonthCalendar.time = SimpleDateFormat("yyyy/MM", Locale.US).parse(currentMonthFormatted)!!
                        nextMonthCalendar.add(Calendar.MONTH, 1)
                        val nextMonth = SimpleDateFormat("yyyy/MM", Locale.US).format(nextMonthCalendar.time)
                        onCalendarEvent(CalendarEvent.GetMonth(nextMonth))
                    }) {
                        Icon(Icons.Filled.ChevronRight, contentDescription = "Next Month")
                    }
                }

                // Days of the week headers
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat").forEach {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Function to check if the given day is today's date
                fun isToday(day: Int): Boolean {
                    val today = Calendar.getInstance()
                    val currentDay = today.get(Calendar.DAY_OF_MONTH)
                    val currentMonth = today.get(Calendar.MONTH) + 1  // 0-based, so add 1
                    val currentTrueYear = today.get(Calendar.YEAR)

                    return currentTrueYear == currentYear && currentMonth == currentMonthIndex + 1 && currentDay == day
                }

                // Calendar Grid for the current month
                val calendar = Calendar.getInstance()
                calendar.set(Calendar.MONTH, currentMonthIndex)
                calendar.set(Calendar.DAY_OF_MONTH, 1)
                val firstDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)
                val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)

                LazyVerticalGrid(
                    columns = GridCells.Fixed(7),
                    modifier = Modifier.padding(16.dp)
                ) {
                    items(42) { index -> // We need to accommodate up to 6 weeks
                        if (index >= firstDayOfWeek - 1 && index < firstDayOfWeek - 1 + daysInMonth) {
                            val day = index - (firstDayOfWeek - 1) + 1

                            // Check if the current day is today's date
                            val isToday = isToday(day)

                            // Filter calendar items for the current day
                            val workoutItems = uiState.workoutItems.filter { it.day == day }

                            // Check if there are events on this day
                            val hasEvent = workoutItems.isNotEmpty()

                            CalendarDay(
                                workoutItems = workoutItems,
                                day = day,
                                hasEvent = hasEvent,
                                isToday = isToday,
                                yearMonth = currentMonthFormatted,
                                onCalendarEvent = onCalendarEvent
                            )
                        } else {
                            Spacer(modifier = Modifier.padding(4.dp)) // Empty space for days before the 1st
                        }
                    }
                }
            }
        }
    )

    // Workout List Dialog
    if (uiState.showWorkoutList) {
        WorkoutListDialog(
            uiState = uiState,
            onCalendarEvent = onCalendarEvent,
            onDismiss = { onCalendarEvent(CalendarEvent.ShowWorkoutList(false, emptyList())) },
            navController = navController
        )
    }

    // Add Event Dialog
    if (uiState.showAddEventDialog) {
        AddEventDialog(
            onEventAdded = { newWorkout ->
                onCalendarEvent(CalendarEvent.AddWorkoutDate(newWorkout))
            },
            onDismiss = { onCalendarEvent(CalendarEvent.ShowAddEventDialog(false, "")) },
            initialDate = uiState.addDate
        )
    }

    // Edit Event Dialog
    if (uiState.showEditEventDialog && uiState.selectedEvent != null) {
        EditEventDialog(
            event = uiState.selectedEvent,
            onEventModified = { oldEvent, newEvent ->
                onCalendarEvent(CalendarEvent.EditWorkoutDate(oldEvent, newEvent))
            },
            onEventDeleted = { event ->
                onCalendarEvent(CalendarEvent.RemoveWorkoutDate(event))
            },
            onDismiss = { onCalendarEvent(CalendarEvent.ShowEditEventDialog(false, null)) }
        )
    }
}

@Composable
fun CalendarDay(
    workoutItems: List<WorkoutItem>,
    day: Int,
    hasEvent: Boolean,
    isToday: Boolean,
    yearMonth: String,
    onCalendarEvent: (CalendarEvent) -> Unit
) {
    // Log for debugging potential crashes
    println("CalendarDay: day = $day, hasEvent = $hasEvent, workoutItems = $workoutItems")

    // Determine the color for the day
    val backgroundColor = when {
        hasEvent -> Color.Yellow.copy(alpha = 0.3f) // Highlight days with workouts in yellow
        else -> Color.Transparent // No highlight if there is no workout
    }

    // Border color for the current day
    val borderColor = if (isToday) {
        Color.Red // Border for today's date
    } else {
        Color.Transparent // No border if not today's date
    }

    Card(
        modifier = Modifier
            .padding(4.dp)
            .clickable(onClick = {
                if (hasEvent) {
                    // Show the workout list dialog instead of the edit dialog
                    onCalendarEvent(CalendarEvent.ShowWorkoutList(true, workoutItems))
                } else {
                    // If no events, show the Add Event dialog
                    onCalendarEvent(CalendarEvent.ShowAddEventDialog(true, String.format(Locale.US, "%s/%02d", yearMonth, day)))
                }
            }),
        shape = MaterialTheme.shapes.small,
        border = BorderStroke(2.dp, borderColor), // Add border to the current day
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor) // Set background color based on events
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = day.toString(),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black
            )
        }
    }
}

@Composable
fun AddEventDialog(
    onEventAdded: (WorkoutItem) -> Unit,
    onDismiss: () -> Unit,
    initialDate: String = ""  // Accept as blank or "yyyy/MM/dd"
) {
    var selectedDate by remember { mutableStateOf(initialDate.ifEmpty { getCurrentDate() }) }
    var workoutName by remember { mutableStateOf("") }
    var startTime by remember { mutableStateOf("") }
    var endTime by remember { mutableStateOf("") }
    var showStartTimePicker by remember { mutableStateOf(false) }
    var showEndTimePicker by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    // Show the time picker for the start time when triggered
    if (showStartTimePicker) {
        val calendar = Calendar.getInstance()

        // Use the selected start time if available; otherwise, use the current time
        if (startTime.isNotEmpty()) {
            val parsedTime = SimpleDateFormat("hh:mm a", Locale.US).parse(startTime)
            parsedTime?.let {
                calendar.time = it
            }
        }

        TimePickerDialog(
            LocalContext.current,
            { _, hourOfDay, minute ->
                startTime = formatTime(hourOfDay, minute)

                // If endTime is empty, set it to 1 hour after the selected start time
                if (endTime.isEmpty()) {
                    val endCalendar = Calendar.getInstance().apply {
                        set(Calendar.HOUR_OF_DAY, hourOfDay)
                        set(Calendar.MINUTE, minute)
                        add(Calendar.HOUR_OF_DAY, 1) // Add 1 hour
                    }
                    endTime = formatTime(endCalendar.get(Calendar.HOUR_OF_DAY), endCalendar.get(Calendar.MINUTE))
                }
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            false
        ).show()
        showStartTimePicker = false
    }



    // Show the time picker for the end time when triggered
    if (showEndTimePicker) {
        val calendar = Calendar.getInstance()

        // Use the selected end time if available; otherwise, use the current time
        if (endTime.isNotEmpty()) {
            val parsedTime = SimpleDateFormat("hh:mm a", Locale.US).parse(endTime)
            parsedTime?.let {
                calendar.time = it
            }
        }

        TimePickerDialog(
            LocalContext.current,
            { _, hourOfDay, minute ->
                endTime = formatTime(hourOfDay, minute)
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            false
        ).show()
        showEndTimePicker = false
    }


    // Show the date picker when triggered
    if (showDatePicker) {
        val calendar = Calendar.getInstance()

        // Use the selected date if available; otherwise, use the current date
        if (selectedDate.isNotEmpty()) {
            val parsedDate = SimpleDateFormat("yyyy/MM/dd", Locale.US).parse(selectedDate)
            parsedDate?.let {
                calendar.time = it
            }
        }

        DatePickerDialog(
            LocalContext.current,
            { _, year, month, dayOfMonth ->
                selectedDate = String.format(Locale.US, "%04d/%02d/%02d", year, month + 1, dayOfMonth)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
        showDatePicker = false
    }


    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Workout") },
        text = {
            Column {
                // Date input with DatePicker
                TextField(
                    value = selectedDate,
                    onValueChange = { /* Do nothing, no manual input allowed */ },
                    label = { Text("Date (yyyy/MM/dd)") },
                    keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    readOnly = true,  // Makes it non-editable, triggers picker instead
                    trailingIcon = {
                        Button(onClick = { showDatePicker = true }) {
                            Text("Pick Date")
                        }
                    }
                )

                // Workout Name input
                TextField(
                    value = workoutName,
                    onValueChange = { workoutName = it },
                    label = { Text("Workout Name") },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                )

                // Start Time input with TimePicker
                TextField(
                    value = startTime,
                    onValueChange = { /* Do nothing */ },
                    label = { Text("Start Time") },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    readOnly = true,  // Makes it non-editable, triggers picker instead
                    trailingIcon = {
                        Button(onClick = { showStartTimePicker = true }) {
                            Text("Pick Time")
                        }
                    }
                )

                // End Time input with TimePicker
                TextField(
                    value = endTime,
                    onValueChange = { /* Do nothing */ },
                    label = { Text("End Time") },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    readOnly = true,  // Makes it non-editable, triggers picker instead
                    trailingIcon = {
                        Button(onClick = { showEndTimePicker = true }) {
                            Text("Pick Time")
                        }
                    }
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (selectedDate.isNotEmpty() && workoutName.isNotEmpty() && startTime.isNotEmpty() && endTime.isNotEmpty()) {
                    val newWorkout = WorkoutItem(
                        yearMonth = selectedDate.substring(0, 7), // "yyyy/MM"
                        day = selectedDate.substring(8).toInt(), // "dd"
                        startTime = startTime,
                        endTime = endTime,
                        workoutName = workoutName,
                        id = "" // backend will assign id
                    )
                    onEventAdded(newWorkout)
                    onDismiss()
                }
            }) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

// Helper function to get today's date in "yyyy/MM/dd" format
fun getCurrentDate(): String {
    val dateFormat = SimpleDateFormat("yyyy/MM/dd", Locale.US)
    return dateFormat.format(Date())
}

// Function to format time in "xX:XX AM/PM" format
fun formatTime(hourOfDay: Int, minute: Int): String {
    val calendar = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, hourOfDay)
        set(Calendar.MINUTE, minute)
    }

    val dateFormat = SimpleDateFormat("hh:mm a", Locale.US)
    return dateFormat.format(calendar.time)
}



@Composable
fun EditEventDialog(
    event: WorkoutItem,
    onEventModified: (WorkoutItem, WorkoutItem) -> Unit,
    onEventDeleted: (WorkoutItem) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedDate by remember { mutableStateOf(event.yearMonth + "/${String.format(Locale.US, "%02d", event.day)}") }
    var workoutName by remember { mutableStateOf(event.workoutName) }
    var startTime by remember { mutableStateOf(event.startTime) }
    var endTime by remember { mutableStateOf(event.endTime) }
    var showDatePicker by remember { mutableStateOf(false) }
    var showStartTimePicker by remember { mutableStateOf(false) }
    var showEndTimePicker by remember { mutableStateOf(false) }

    // Date Picker
    if (showDatePicker) {
        val calendar = Calendar.getInstance().apply {
            time = SimpleDateFormat("yyyy/MM/dd", Locale.US).parse(selectedDate) ?: Date()
        }

        DatePickerDialog(
            LocalContext.current,
            { _, year, month, dayOfMonth ->
                selectedDate = String.format(Locale.US, "%04d/%02d/%02d", year, month + 1, dayOfMonth)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
        showDatePicker = false
    }

    // Start Time Picker
    if (showStartTimePicker) {
        val calendar = Calendar.getInstance()
        startTime.takeIf { it.isNotEmpty() }?.let {
            val parsedTime = SimpleDateFormat("hh:mm a", Locale.US).parse(it)
            parsedTime?.let { calendar.time = it }
        }

        TimePickerDialog(
            LocalContext.current,
            { _, hourOfDay, minute -> startTime = formatTime(hourOfDay, minute) },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            false
        ).show()
        showStartTimePicker = false
    }

    // End Time Picker
    if (showEndTimePicker) {
        val calendar = Calendar.getInstance()
        endTime.takeIf { it.isNotEmpty() }?.let {
            val parsedTime = SimpleDateFormat("hh:mm a", Locale.US).parse(it)
            parsedTime?.let { calendar.time = it }
        }

        TimePickerDialog(
            LocalContext.current,
            { _, hourOfDay, minute -> endTime = formatTime(hourOfDay, minute) },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            false
        ).show()
        showEndTimePicker = false
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Workout") },
        text = {
            Column {
                // Date Input
                TextField(
                    value = selectedDate,
                    onValueChange = { /* Read-only field */ },
                    label = { Text("Date (yyyy/MM/dd)") },
                    modifier = Modifier.fillMaxWidth(),
                    readOnly = true,
                    trailingIcon = {
                        Button(onClick = { showDatePicker = true }) {
                            Text("Pick Date")
                        }
                    }
                )

                // Workout Name Input
                TextField(
                    value = workoutName,
                    onValueChange = { workoutName = it },
                    label = { Text("Workout Name") },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                )

                // Start Time Input
                TextField(
                    value = startTime,
                    onValueChange = { /* Read-only field */ },
                    label = { Text("Start Time") },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    readOnly = true,
                    trailingIcon = {
                        Button(onClick = { showStartTimePicker = true }) {
                            Text("Pick Time")
                        }
                    }
                )

                // End Time Input
                TextField(
                    value = endTime,
                    onValueChange = { /* Read-only field */ },
                    label = { Text("End Time") },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    readOnly = true,
                    trailingIcon = {
                        Button(onClick = { showEndTimePicker = true }) {
                            Text("Pick Time")
                        }
                    }
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val updatedEvent = event.copy(
                    yearMonth = selectedDate.substring(0, 7),
                    day = selectedDate.substring(8).toInt(),
                    workoutName = workoutName,
                    startTime = startTime,
                    endTime = endTime
                )
                onEventModified(event, updatedEvent)
                onDismiss()
            }) {
                Text("Update")
            }
        },
        dismissButton = {
            Row {
                TextButton(onClick = {
                    onEventDeleted(event)
                    onDismiss()
                }) {
                    // Instead of "Cancel", show "Delete" button
                    Icon(Icons.Filled.Delete, contentDescription = "Delete")
                }
                Spacer(modifier = Modifier.width(8.dp))
                TextButton(onClick = onDismiss) {
                    Text("Cancel")
                }
            }
        }
    )
}


@Composable
fun WorkoutListDialog(
    uiState: CalendarUiState,
    onCalendarEvent: (CalendarEvent) -> Unit,
    onDismiss: () -> Unit,
    navController: NavHostController
) {
    val workoutItems = uiState.showWorkoutListItems

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Workout Events for the Day") },
        text = {
            val scrollState = rememberLazyListState()
            val isAtBottom = remember { derivedStateOf {
                scrollState.layoutInfo.visibleItemsInfo.lastOrNull()?.index == scrollState.layoutInfo.totalItemsCount - 1
            } }

            // Track chevron click state
            val chevronClicked = remember { mutableStateOf(false) }

            // LaunchedEffect to scroll when chevron is clicked
            LaunchedEffect(chevronClicked.value) {
                if (chevronClicked.value) {
                    scrollState.animateScrollToItem(scrollState.layoutInfo.totalItemsCount - 1)
                    // Reset the chevron click state after scroll
                    chevronClicked.value = false
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 400.dp) // Limit height, allows scrolling when needed
            ) {
                LazyColumn(
                    state = scrollState,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    itemsIndexed(workoutItems) { index, item ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp) // Reduced padding
                                .border(BorderStroke(1.dp, Color.Gray), RoundedCornerShape(8.dp)),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) { // Reduced padding inside the card
                                // Bold the workout name
                                Text(
                                    text = item.workoutName,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )

                                // Start and End Time on the same row
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(
                                            text = "Start Time:",
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                        Text(
                                            text = item.startTime,
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }

                                    Column {
                                        Text(
                                            text = "End Time:",
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                        Text(
                                            text = item.endTime,
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                }

                                // Row for the buttons (View, Edit, Delete)
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Button(onClick = {
                                        navController.navigate("details/${item.id}")
                                    }) {
                                        Text("View")
                                    }

                                    Button(onClick = {
                                        onCalendarEvent(CalendarEvent.ShowEditEventDialog(true, item))
                                        onDismiss()
                                    }) {
                                        Icon(Icons.Filled.Edit, contentDescription = "Edit")
                                    }

                                    Button(onClick = {
                                        onCalendarEvent(CalendarEvent.RemoveWorkoutDate(item))
                                        onDismiss()
                                    }) {
                                        Icon(Icons.Filled.Delete, contentDescription = "Delete")
                                    }
                                }
                            }
                        }
                    }
                }

                // Show the down chevron if not at the bottom
                if (!isAtBottom.value) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(16.dp)
                            .size(40.dp) // Adjust the size of the circle
                            .background(Color.Gray, shape = CircleShape)
                            .clickable {
                                // Mark chevron as clicked to trigger scroll
                                chevronClicked.value = true
                            },
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowDownward,
                            contentDescription = "Scroll Down",
                            modifier = Modifier
                                .align(Alignment.Center)
                                .size(24.dp), // Adjust the size of the chevron icon
                            tint = Color.White
                        )
                    }
                }
            }
        },
        confirmButton = { },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}






