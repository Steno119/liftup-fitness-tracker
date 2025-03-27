package com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions.ViewOthersWorkoutEvent
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions.ViewOthersWorkoutUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewOthersWorkoutScreen(
    navController: NavHostController,
    uid: String,
    uiState: ViewOthersWorkoutUIState,
    onEvent: (ViewOthersWorkoutEvent) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uid) {
        onEvent(ViewOthersWorkoutEvent.GetWorkout(uid))
    }
    LaunchedEffect(uiState.snackbarState) {
        if (uiState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(uiState.snackbarState.message)
            onEvent(ViewOthersWorkoutEvent.DismissSnackbar)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Workout Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        onEvent(ViewOthersWorkoutEvent.AddWorkoutToSelf {workoutId ->
                            navController.navigate("details/$workoutId")
                        })
                    }) {
                        Icon(Icons.Filled.ContentCopy, contentDescription = "Copy Workout")
                    }
                }
            )
        },
        modifier = Modifier.padding(16.dp),
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                if (uiState.workout == null) {
                    Text(
                        text = "No workout found...",
                        style = MaterialTheme.typography.headlineSmall,
                    )
                }
                uiState.workout?.let { workout ->
                    // Workout Name - Even Larger & Bolder
                    Text(
                        text = workout.workoutName,
                        style = MaterialTheme.typography.headlineLarge, // Increased size
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Workout Date
                    Text(
                        text = "Date: ${workout.yearMonth}/${workout.day}",
                        style = MaterialTheme.typography.titleLarge, // Increased size
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    // Start & End Time
                    Text(
                        text = "Start Time: ${workout.startTime}",
                        style = MaterialTheme.typography.titleMedium // Increased size
                    )
                    Text(
                        text = "End Time: ${workout.endTime}",
                        style = MaterialTheme.typography.titleMedium // Increased size
                    )
                    Spacer(modifier = Modifier.height(18.dp))

                    // Exercises Header - Bigger & More Prominent
                    Text(
                        text = "Exercises",
                        style = MaterialTheme.typography.headlineMedium, // Increased size
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(workout.exercises) { exercise ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFFF7F7F7)),
                                elevation = CardDefaults.elevatedCardElevation(4.dp) // Slightly more elevated
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    // Exercise Name - Bigger & Bold
                                    Text(
                                        text = exercise.name,
                                        style = MaterialTheme.typography.headlineSmall, // Increased size
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))

                                    // Exercise KPIs - Bigger and more readable
                                    exercise.kpis.forEach { metric ->
                                        Text(
                                            text = "${metric.name.displayString}: ${metric.value} ${metric.unit.displayString}",
                                            style = MaterialTheme.typography.titleSmall, // Increased size
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
