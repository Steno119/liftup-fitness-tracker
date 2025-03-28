package com.example.fitnessappcs446team14.ui.pages.viewProfile.userActions

interface ViewProfileEvent {
    data class GetProfile(val uid: String): ViewProfileEvent
    data class AddFriend(val uid: String): ViewProfileEvent
    data class RemoveRequest(val uid: String): ViewProfileEvent
    data class RemoveFriend(val uid: String): ViewProfileEvent
    data class GetKPIs(val uid: String): ViewProfileEvent
    data class GetIsFriendOrRequested(val uid: String): ViewProfileEvent
    data class GetWorkouts(val uid: String): ViewProfileEvent
    data object DismissSnackbar: ViewProfileEvent
}