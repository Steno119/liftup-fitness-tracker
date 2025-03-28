package com.example.fitnessappcs446team14.ui.pages.viewFriends.userActions

import com.example.fitnessappcs446team14.types.Friend
import com.example.fitnessappcs446team14.types.SnackbarState

data class ViewFriendsUIState (
    val friends: List<Friend> = emptyList(),
    val hasFriendRequests : Boolean = false,
    val snackbarState: SnackbarState = SnackbarState(),
)