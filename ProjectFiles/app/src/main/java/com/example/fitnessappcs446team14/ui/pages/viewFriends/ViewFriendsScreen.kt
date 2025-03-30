package com.example.fitnessappcs446team14.ui.pages.viewFriends

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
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
import com.example.fitnessappcs446team14.types.Friend
import com.example.fitnessappcs446team14.types.nameToColor
import com.example.fitnessappcs446team14.ui.pages.viewFriends.userActions.ViewFriendsEvent
import com.example.fitnessappcs446team14.ui.pages.viewFriends.userActions.ViewFriendsUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewFriendsScreen(
    navController: NavHostController,
    uiState: ViewFriendsUIState,
    onEvent: (ViewFriendsEvent) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    // Fetch friends & check friend requests on load
    LaunchedEffect(Unit) {
        onEvent(ViewFriendsEvent.GetFriends)
        onEvent(ViewFriendsEvent.CheckFriendRequests)
    }
    LaunchedEffect(uiState.snackbarState) {
        if (uiState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(uiState.snackbarState.message)
            onEvent(ViewFriendsEvent.DismissSnackbar)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("View Friends") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Back")
                    }
                },
                actions = {
                    Box {
                        IconButton(onClick = { navController.navigate("friendRequests") }) {
                            Icon(Icons.Filled.Add, contentDescription = "Add Friend")
                        }
                        if (uiState.hasFriendRequests) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .background(Color.Red, CircleShape)
                                    .align(Alignment.TopEnd)
                            )
                        }
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        content = { paddingValues ->
            val scrollState = rememberLazyListState()
            val isAtBottom = remember { derivedStateOf {
                scrollState.layoutInfo.visibleItemsInfo.lastOrNull()?.index == scrollState.layoutInfo.totalItemsCount - 1 || scrollState.layoutInfo.totalItemsCount <= 0
            } }

            // Track when the chevron is clicked
            var scrollToBottom by remember { mutableStateOf(false) }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                if (uiState.friends.isEmpty()) {
                    Text("No friends yet.", fontSize = 18.sp, color = Color.Gray)
                } else {
                    Box(modifier = Modifier.fillMaxSize()) {
                        LazyColumn(
                            state = scrollState,
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            items(uiState.friends) { friend ->
                                FriendCard(friend, navController)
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
                                        scrollToBottom = true // Trigger scroll on click
                                    },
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
                }
            }
        }
    )
}

@Composable
fun FriendCard(friend: Friend, navHostController: NavHostController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navHostController.navigate("viewProfile/${friend.uid}") }
            .padding(8.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Profile Picture (First Letter of Name)
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(nameToColor(friend.name)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = friend.name.firstOrNull()?.uppercase() ?: "?",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Friend Name
            Text(
                text = friend.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.weight(1f))

            Icon(
                imageVector = Icons.Filled.Info,
                contentDescription = "Friend Info",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
