package com.example.fitnessappcs446team14.ui.pages.today

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.fitnessappcs446team14.types.WorkoutItem
import java.util.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.Info
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.material3.Card
import androidx.compose.ui.Alignment
import com.example.fitnessappcs446team14.ui.components.BottomNavigationBar
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.ui.pages.today.userActions.TodayEvent
import com.example.fitnessappcs446team14.ui.pages.today.userActions.TodayUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodayScreen(
    navHostController: NavHostController,
    todayUIState: TodayUIState,
    onEvent: (TodayEvent) -> Unit,
) {
    // Get the current date in the form "yyyy/MM/DD"
    val todayDate = SimpleDateFormat("yyyy/MM/dd", Locale.getDefault()).format(Date())
    val workoutItems = todayUIState.workoutItems
    val snackbarHostState = remember { SnackbarHostState() }

    // Call the backend to get the list of workouts for today
    LaunchedEffect(Unit) {
        onEvent(TodayEvent.TodaysWorkouts(todayDate))
    }
    LaunchedEffect(todayUIState.snackbarState) {
        if (todayUIState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(todayUIState.snackbarState.message)
            onEvent(TodayEvent.DismissSnackbar)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Today",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navHostController.navigate("home") }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { navHostController.navigate("addWorkout") }) {
                        Icon(Icons.Filled.Add, contentDescription = "Add Workout")
                    }
                }
            )
        },
        bottomBar = {
            BottomNavigationBar(navHostController)
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { paddingValues ->
        // The Scaffold will pass padding values to avoid content overlap
        val scrollState = rememberLazyListState()
        val isAtBottom = remember { derivedStateOf {
            scrollState.layoutInfo.visibleItemsInfo.lastOrNull()?.index == scrollState.layoutInfo.totalItemsCount - 1 || scrollState.layoutInfo.totalItemsCount <= 0
        } }

        // Track when the chevron is clicked
        var scrollToBottom by remember { mutableStateOf(false) }

        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        top = paddingValues.calculateTopPadding(), // Add padding for the TopAppBar
                        bottom = paddingValues.calculateBottomPadding() // Avoids overlap with BottomNavigation
                    ),
                state = scrollState // Set the scrollState for this LazyColumn
            ) {
                item {
                    Text(
                        text = todayDate,
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                itemsIndexed(workoutItems) { index, workoutItem ->
                    // Add clickable modifier to navigate when the workout item is clicked
                    WorkoutItemCard(
                        workoutItem = workoutItem,
                        onClick = {
                            // Ensure you're navigating to the correct route with the workoutItem.id
                            val workoutId = workoutItem.id
                            Log.d("Navigation", "Navigating to details with id: $workoutId")
                            navHostController.navigate("details/$workoutId")
                        }
                    )
                }
            }

            // Show the down chevron if not at the bottom
            if (!isAtBottom.value) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp)
                        .size(40.dp) // Adjust the size of the circle
                        .background(Color.Gray, shape = CircleShape) // Circular gray background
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
        }

        // LaunchedEffect that responds to the scrollToBottom state change
        LaunchedEffect(scrollToBottom) {
            if (scrollToBottom) {
                scrollState.animateScrollToItem(maxOf(scrollState.layoutInfo.totalItemsCount - 1, 0))
                scrollToBottom = false // Reset the state after the scroll action
            }
        }
    }
}

@Composable
fun WorkoutItemCard(
    workoutItem: WorkoutItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .clickable(onClick = onClick),
        border = BorderStroke(1.dp, Color.Gray),
        shape = RoundedCornerShape(8.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = "Tap for details",
                tint = Color.Gray,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = workoutItem.yearMonth + "/" + (if (workoutItem.day < 10) "0" else "") + workoutItem.day,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = workoutItem.startTime + " - " + workoutItem.endTime,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = workoutItem.workoutName,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
        }
    }
}

