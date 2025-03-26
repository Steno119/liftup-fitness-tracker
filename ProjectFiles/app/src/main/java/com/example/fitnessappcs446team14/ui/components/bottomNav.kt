package com.example.fitnessappcs446team14.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.ViewStream
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.navigation.Screen

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    NavigationBar {
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Screen.Home.route) },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        // Today Icon
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Screen.Today.route) },
            icon = { Icon(Icons.Filled.EditCalendar, contentDescription = "Today") },
            label = { Text("Today") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Screen.Feed.route) },
            icon = { Icon(Icons.Outlined.ViewStream, contentDescription = "View Stream") },
            label = { Text("Feed") }
        )
        // Add Workout icon
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Screen.AddWorkout.route) },
            icon = { Icon(Icons.Filled.Add, contentDescription = "Add Workout") },
            // Make the label be centered text
            label = { Text("Add Workout", textAlign = TextAlign.Center) }
        )
        // Calendar icon
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Screen.Calendar.route) },
            icon = { Icon(Icons.Filled.CalendarMonth, contentDescription = "Calendar") },
            label = { Text("Calendar") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate(Screen.Profile.route) },
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
            label = { Text("Profile") }
        )
    }
}