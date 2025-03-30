package com.example.fitnessappcs446team14.ui.pages.addFriends.userActions

sealed interface AddFriendsEvent {
    data object GetFriendRequests: AddFriendsEvent
    data class SearchUsers(val query: String): AddFriendsEvent
    data class SendFriendRequest(val uid: String): AddFriendsEvent
    data class RemoveOutgoingFriendRequest(val uid: String): AddFriendsEvent
    data class AcceptFriendRequest(val uid: String): AddFriendsEvent
    data class RejectFriendRequest(val uid: String): AddFriendsEvent
    data object OpenSearchBar : AddFriendsEvent
    data object CloseSearchBar : AddFriendsEvent
    data object DismissSnackbar : AddFriendsEvent
}