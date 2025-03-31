package com.example.fitnessappcs446team14.ui.pages.addFriends

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.types.RequestedFriend
import com.example.fitnessappcs446team14.types.SearchedUser
import com.example.fitnessappcs446team14.types.nameToColor
import com.example.fitnessappcs446team14.ui.pages.addFriends.userActions.AddFriendsEvent
import com.example.fitnessappcs446team14.ui.pages.addFriends.userActions.AddFriendsUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddFriendsScreen(
    navController: NavHostController,
    uiState: AddFriendsUIState,
    onEvent: (AddFriendsEvent) -> Unit
) {
    var searchText by remember { mutableStateOf("") }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        onEvent(AddFriendsEvent.GetFriendRequests)
    }

    LaunchedEffect(uiState.snackbarState) {
        if (uiState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(uiState.snackbarState.message)
            onEvent(AddFriendsEvent.DismissSnackbar)
        }
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (uiState.isSearching) "Search Users" else "Friend Requests") },
                navigationIcon = {
                    IconButton(onClick = {
                        if (uiState.isSearching) onEvent(AddFriendsEvent.CloseSearchBar)
                        else navController.popBackStack()
                    }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onEvent(AddFriendsEvent.OpenSearchBar) }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search Users")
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
                    .clickable(enabled = uiState.isSearching) { onEvent(AddFriendsEvent.CloseSearchBar) }
            ) {
                if (uiState.isSearching) {
                    TextField(
                        value = searchText,
                        onValueChange = {
                            searchText = it
                            onEvent(AddFriendsEvent.SearchUsers(it))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Search for users...") }
                    )

                    LazyColumn(
                        modifier = Modifier.fillMaxHeight(0.5f),
                        state = scrollState // Set the scrollState for this LazyColumn
                    ) {
                        items(uiState.searchedUsers) { user ->
                            SearchUserItem(user, onEvent, navController)
                        }
                    }
                } else {
                    Box(modifier = Modifier.fillMaxSize()) {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            state = scrollState, // Set the scrollState for this LazyColumn
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            items(uiState.requests) { request ->
                                FriendRequestItem(request, onEvent, navController)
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
                }
            }

            // LaunchedEffect that responds to the scrollToBottom state change
            LaunchedEffect(scrollToBottom) {
                if (scrollToBottom) {
                    scrollState.animateScrollToItem(maxOf(scrollState.layoutInfo.totalItemsCount - 1, 0))
                    scrollToBottom = false
                }
            }
        }
    )
}

@Composable
fun SearchUserItem(user: SearchedUser, onEvent: (AddFriendsEvent) -> Unit, navHostController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { navHostController.navigate("viewProfile/${user.uid}") }
            .pointerInput(Unit) {},
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(nameToColor(user.name)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = user.name.firstOrNull()?.uppercase() ?: "?", color = Color.White)
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = user.name,
            fontSize = 18.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(8.dp))

        if (user.isFriend) {
            Text(
                text = "Friend",
                fontSize = 16.sp,
                color = Color.Gray,
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 4.dp)
                    .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            )
        } else {
            Button(
                onClick = {
                    if (user.isRequested) onEvent(AddFriendsEvent.RemoveOutgoingFriendRequest(user.uid))
                    else onEvent(AddFriendsEvent.SendFriendRequest(user.uid))
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (user.isRequested) Color.Gray else MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = if (user.isRequested) "Requested" else "Add",
                    modifier = Modifier.wrapContentWidth()
                )
            }
        }
    }
}




@Composable
fun FriendRequestItem(request: RequestedFriend, onEvent: (AddFriendsEvent) -> Unit, navHostController: NavHostController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .border(1.dp, Color.Gray, MaterialTheme.shapes.medium),
        elevation = CardDefaults.elevatedCardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clickable { navHostController.navigate("viewProfile/${request.uid}") } // Navigate on row tap
                .pointerInput(Unit) {}, // Ensures buttons don't trigger navigation
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(nameToColor(request.name)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = request.name.firstOrNull()?.uppercase() ?: "?", color = Color.White)
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = request.name,
                fontSize = 18.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = { onEvent(AddFriendsEvent.AcceptFriendRequest(request.uid)) },
                modifier = Modifier
                    .size(40.dp)
                    .border(2.dp, Color.Green, CircleShape)
            ) {
                Icon(
                    Icons.Filled.Check,
                    contentDescription = "Accept",
                    tint = Color.Green,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            IconButton(
                onClick = { onEvent(AddFriendsEvent.RejectFriendRequest(request.uid)) },
                modifier = Modifier
                    .size(40.dp)
                    .border(2.dp, Color.Red, CircleShape)
            ) {
                Icon(
                    Icons.Filled.Close,
                    contentDescription = "Reject",
                    tint = Color.Red,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}



