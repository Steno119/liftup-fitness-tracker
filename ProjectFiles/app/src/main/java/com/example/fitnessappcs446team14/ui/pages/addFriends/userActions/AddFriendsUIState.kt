package com.example.fitnessappcs446team14.ui.pages.addFriends.userActions

import com.example.fitnessappcs446team14.types.RequestedFriend
import com.example.fitnessappcs446team14.types.SearchedUser
import com.example.fitnessappcs446team14.types.SnackbarState

data class AddFriendsUIState (
    val requests: List<RequestedFriend> = emptyList(),
    val searchedUsers : List<SearchedUser> = emptyList(),
    val isSearching : Boolean = false,
    val currentSearch : String = "",
    val snackbarState: SnackbarState = SnackbarState(),
)