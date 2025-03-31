package com.example.fitnessappcs446team14.ui.pages.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.navigation.Screen
import com.example.fitnessappcs446team14.types.nameToColor
import com.example.fitnessappcs446team14.ui.components.BottomNavigationBar
import com.example.fitnessappcs446team14.ui.pages.profile.userActions.ProfileEvent
import com.example.fitnessappcs446team14.ui.pages.profile.userActions.ProfileUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onSettingsEvent: (ProfileEvent) -> Unit,
    navController: NavHostController
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.snackbarState) {
        if (uiState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(uiState.snackbarState.message)
            onSettingsEvent(ProfileEvent.DismissSnackbar)
        }
    }

    LaunchedEffect(Unit) {
        onSettingsEvent(ProfileEvent.GetInfo)
    }

    if (uiState.logout) {
        navController.navigate(Screen.Welcome.route) {
            // Clears back stack so user can't navigate back
            popUpTo(Screen.Welcome.route) { inclusive = true }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Back")
                    }
                },
                actions = {
                    Row {
                        IconButton(onClick = { onSettingsEvent(ProfileEvent.Edit) }) {
                            if (uiState.editing) {
                                Icon(Icons.Filled.Check, contentDescription = "Save Edit")
                            } else {
                                Icon(Icons.Filled.Edit, contentDescription = "Edit")
                            }
                        }
                        IconButton(onClick = { onSettingsEvent(ProfileEvent.Logout) }) {
                            Icon(
                                Icons.AutoMirrored.Filled.ExitToApp,
                                contentDescription = "Log Out"
                            )
                        }
                    }
                }
            )
        },
        bottomBar = { BottomNavigationBar(navController) }
    ) { paddingValues ->
        if (uiState.editing) {
            ProfileEditView(
                paddingValues,
                uiState,
                onSettingsEvent
            )
        } else {
            ProfileView(
                paddingValues,
                uiState,
                onSettingsEvent
            )
        }
    }
}

@Composable
fun ProfileEditView(
    paddingValues: PaddingValues,
    uiState: ProfileUiState,
    onSettingsEvent: (ProfileEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .padding(paddingValues),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (uiState.error.isNotBlank()) {
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                text = uiState.error,
                color = MaterialTheme.colorScheme.error
            )
        }
        InputRow(
            modifier = Modifier.padding(horizontal = 24.dp),
            name = "Name",
            placeholder = uiState.name.takeIf { uiState.name.isNotBlank() } ?: "Full Name",
            onValueChange = { onSettingsEvent(ProfileEvent.ChangeName(it)) }
        )
        InputRow(
            modifier = Modifier.padding(horizontal = 24.dp),
            name = "Email",
            placeholder = uiState.email.takeIf { uiState.email.isNotBlank() } ?: "Email",
            onValueChange = { onSettingsEvent(ProfileEvent.ChangeEmail(it)) }
        )
        InputRow(
            modifier = Modifier.padding(horizontal = 24.dp),
            name = "Username",
            placeholder = uiState.username.takeIf { uiState.username.isNotBlank() } ?: "Username",
            onValueChange = { onSettingsEvent(ProfileEvent.ChangeUsername(it)) }
        )
    }
}

@Composable
fun ProfileView(
    paddingValues: PaddingValues,
    uiState: ProfileUiState,
    onSettingsEvent: (ProfileEvent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        // A column where the first item is a circle with the first letter of the user's name, next is the user's name, and last is the user's email
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(nameToColor(uiState.name)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = (uiState.name.firstOrNull()?.uppercaseChar() ?: "").toString(),
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = uiState.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = uiState.username,
                style = MaterialTheme.typography.bodyMedium
            )
        }


        Spacer(modifier = Modifier.height(16.dp))

        // A heading for the "Settings" section
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        // Settings Rows
        SettingsRow(
            settingName = "Make workouts public by default",
            isChecked = uiState.workoutPrivacy,
            onCheckedChange = {
                onSettingsEvent(ProfileEvent.FlipWorkoutPrivacySetting)
            }
        )
        SettingsRow(
            settingName = "Make KPIs public",
            isChecked = uiState.kpiPrivacy,
            onCheckedChange = {
                onSettingsEvent(ProfileEvent.FlipKpiPrivacySetting)
            }
        )
    }
}

@Composable
fun InputRow(
    modifier: Modifier,
    name: String,
    placeholder: String,
    onValueChange: (String) -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(50),
            value = placeholder,
            onValueChange = onValueChange,
            label = { Text(name) },
        )
    }
}

@Composable
fun SettingsRow(settingName: String, isChecked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = settingName, style = MaterialTheme.typography.bodyLarge)
        Switch(
            checked = isChecked,
            onCheckedChange = { onCheckedChange(it) } // Pass the updated state of the switch
        )
    }
}
