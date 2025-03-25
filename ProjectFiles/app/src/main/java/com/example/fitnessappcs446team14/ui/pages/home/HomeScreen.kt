package com.example.fitnessappcs446team14.ui.pages.home

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home") },
                actions = {
                    // Search Workout Button
                    IconButton(onClick = { onEvent(HomeEvent.openSearchWorkout) }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search Workout")
                    }

                    // View Friends Button
                    IconButton(onClick = { navController.navigate(Screen.Friends.route) }) {
                        Icon(Icons.Filled.Group, contentDescription = "View Friends")
                    }

                    // Settings Button
                    IconButton(onClick = { navController.navigate(Screen.Profile.route) }) {
                        Icon(Icons.Filled.Person, contentDescription = "Profile")
                    }
                }
            )
        },
        bottomBar = { BottomNavigationBar(navController) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Welcome to the Home Screen!")
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { navController.navigate(Screen.Kpis.route) },
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text("Kpis")
                }
            }
        }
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
