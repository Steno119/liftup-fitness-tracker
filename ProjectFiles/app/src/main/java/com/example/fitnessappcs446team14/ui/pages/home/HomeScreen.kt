package com.example.fitnessappcs446team14.ui.pages.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.navigation.Screen
import com.example.fitnessappcs446team14.ui.components.BottomNavigationBar
import com.example.fitnessappcs446team14.ui.pages.home.userActions.HomeEvent
import com.example.fitnessappcs446team14.ui.pages.home.userActions.HomeUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    uiState: HomeUIState,
    onEvent: (HomeEvent) -> Unit
) {
    val searchText = rememberSaveable { mutableStateOf("") }

    LaunchedEffect(Unit) {
        onEvent(HomeEvent.getHasRequests)
        onEvent(HomeEvent.getKPIs)
        onEvent(HomeEvent.getNextWorkout)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home") },
                actions = {
                    IconButton(onClick = { onEvent(HomeEvent.openSearchWorkout) }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search Workout")
                    }
                    Box {
                        IconButton(onClick = { navController.navigate(Screen.Friends.route) }) {
                            Icon(Icons.Filled.Group, contentDescription = "View Friends")
                        }
                        if (uiState.hasRequests) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .background(Color.Red, CircleShape)
                                    .align(Alignment.TopEnd)
                            )
                        }
                    }
                    IconButton(onClick = { navController.navigate(Screen.Profile.route) }) {
                        Icon(Icons.Filled.Person, contentDescription = "Profile")
                    }
                }
            )
        },
        bottomBar = { BottomNavigationBar(navController) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // KPIs at the top with extra padding
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 48.dp, start = 8.dp, end = 8.dp)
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

            Spacer(modifier = Modifier.weight(1f))

            // Centered start workout button with larger icon inside a smaller card
            Card(
                modifier = Modifier
                    .padding(16.dp)
                    .border(1.dp, Color.Gray, RoundedCornerShape(8.dp)).align(Alignment.CenterHorizontally),
                elevation = CardDefaults.elevatedCardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Start a workout now", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { navController.navigate(Screen.AddWorkout.route) },
                        modifier = Modifier.size(96.dp),
                        shape = CircleShape
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = "Start Workout", modifier = Modifier.size(64.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Next Workout Details at the bottom with a border and more padding
            uiState.nextWorkout?.let { workout ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                        .clickable { navController.navigate("details/${workout.id}") },
                    elevation = CardDefaults.elevatedCardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text("Next Workout", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Workout Name: ${workout.workoutName}")
                        Text("Date: ${workout.yearMonth}-${workout.day}")
                        Text("Time: ${workout.startTime} - ${workout.endTime}")
                    }
                }
            } ?: run {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .border(1.dp, Color.Gray, RoundedCornerShape(8.dp)),
                    elevation = CardDefaults.elevatedCardElevation(2.dp)
                ) {
                    Text(
                        text = "No workouts currently scheduled",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
        }

        // Search Workout Dialog
        if (uiState.showSearchWorkout) {
            AlertDialog(
                onDismissRequest = { onEvent(HomeEvent.closeSearchWorkout) },
                title = { Text("Search Workout") },
                text = {
                    Column {
                        Text("Enter a workout ID to search:")
                        Spacer(modifier = Modifier.height(8.dp))
                        TextField(
                            value = searchText.value,
                            onValueChange = { searchText.value = it },
                            placeholder = { Text("Workout ID") }
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (searchText.value.isNotBlank()) {
                                onEvent(HomeEvent.CheckValidWorkout(searchText.value) { id ->
                                    navController.navigate("viewOthersWorkout/$id")
                                })
                                onEvent(HomeEvent.closeSearchWorkout)
                            }
                        }
                    ) {
                        Text("Search")
                    }
                },
                dismissButton = {
                    Button(onClick = { onEvent(HomeEvent.closeSearchWorkout) }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}
