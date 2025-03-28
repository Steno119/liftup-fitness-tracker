package com.example.fitnessappcs446team14.ui.pages.viewProfile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.types.nameToColor
import com.example.fitnessappcs446team14.ui.pages.viewProfile.userActions.ViewProfileEvent
import com.example.fitnessappcs446team14.ui.pages.viewProfile.userActions.ViewProfileUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewProfileScreen(
    navController: NavHostController,
    uiState: ViewProfileUIState,
    uid: String,
    onEvent: (ViewProfileEvent) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        onEvent(ViewProfileEvent.GetProfile(uid))
        onEvent(ViewProfileEvent.GetKPIs(uid))
        onEvent(ViewProfileEvent.GetIsFriendOrRequested(uid))
        onEvent(ViewProfileEvent.GetWorkouts(uid))
    }
    LaunchedEffect(uiState.snackbarState) {
        if (uiState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(uiState.snackbarState.message)
            onEvent(ViewProfileEvent.DismissSnackbar)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Profile") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Back")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile Icon
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(nameToColor(uiState.ProfileName)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = uiState.ProfileName.firstOrNull()?.uppercase() ?: "?",
                    color = Color.White,
                    fontSize = 36.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Profile Name
            Text(text = uiState.ProfileName, fontSize = 24.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(12.dp))

            var showDialog by remember { mutableStateOf(false) }

            Button(
                onClick = {
                    if (uiState.isFriend) {
                        showDialog = true // Show confirmation dialog
                    } else {
                        onEvent(
                            when {
                                uiState.isRequested -> ViewProfileEvent.RemoveRequest(uid)
                                else -> ViewProfileEvent.AddFriend(uid)
                            }
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = when {
                        uiState.isFriend -> Color.Red
                        uiState.isRequested -> Color.Gray
                        else -> MaterialTheme.colorScheme.primary
                    }
                )
            ) {
                Text(
                    text = when {
                        uiState.isFriend -> "Remove Friend"
                        uiState.isRequested -> "Cancel Request"
                        else -> "Add Friend"
                    },
                    color = Color.White
                )
            }

            // Confirmation Dialog
            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text("Remove Friend") },
                    text = { Text("Do you really want to remove this friend?") },
                    confirmButton = {
                        Button(
                            onClick = {
                                onEvent(ViewProfileEvent.RemoveFriend(uid))
                                showDialog = false
                            }
                        ) {
                            Text("Yes")
                        }
                    },
                    dismissButton = {
                        Button(onClick = { showDialog = false }) {
                            Text("Cancel")
                        }
                    }
                )
            }


            Spacer(modifier = Modifier.height(16.dp))

            // KPIs Section
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(uiState.KPIs) { kpi ->
                    Card(
                        modifier = Modifier.height(100.dp).wrapContentWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color.LightGray),
                        elevation = CardDefaults.elevatedCardElevation(2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(text = kpi.IntroLine, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                            Text(text = kpi.Value, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(text = kpi.Unit, fontSize = 12.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Past Workouts List
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(uiState.PastWorkouts) { workout ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable { navController.navigate("viewOthersWorkout/${workout.id}") },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.elevatedCardElevation(2.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .align(Alignment.CenterStart)
                            ) {
                                Text(text = workout.workoutName, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                Text(text = "Date: ${workout.yearMonth}/${workout.day}")
                                Text(text = "Time: ${workout.startTime} - ${workout.endTime}")

                                Spacer(modifier = Modifier.height(8.dp))

                                // Exercises
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    workout.exercises.forEach { exercise ->
                                        Card(
                                            modifier = Modifier.fillMaxWidth(),
                                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0)),
                                            elevation = CardDefaults.elevatedCardElevation(1.dp)
                                        ) {
                                            Column(modifier = Modifier.padding(8.dp)) {
                                                val displayedExercises = exercise.kpis.take(3) // Get up to the first three KPIs

                                                Text(text = exercise.name, fontWeight = FontWeight.Medium)

                                                displayedExercises.forEach { metric ->
                                                    Text(text = "${metric.name.toDisplayString()}: ${metric.value} ${metric.unit.toDisplayString()}")
                                                }

                                                if (exercise.kpis.size > 3) {
                                                    Text(text = "...", fontWeight = FontWeight.Bold)
                                                }
                                            }
                                        }
                                    }
                                }
                            }


                            Icon(
                                modifier = Modifier.align(Alignment.TopEnd).padding(16.dp),
                                imageVector = Icons.Default.Info,
                                contentDescription = "More info",
                                tint = Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}
