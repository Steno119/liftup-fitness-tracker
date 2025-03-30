package com.example.fitnessappcs446team14.ui.pages.viewFriends.userActions

sealed interface ViewFriendsEvent {
    data object GetFriends: ViewFriendsEvent
    data object CheckFriendRequests: ViewFriendsEvent
    data object DismissSnackbar: ViewFriendsEvent
}