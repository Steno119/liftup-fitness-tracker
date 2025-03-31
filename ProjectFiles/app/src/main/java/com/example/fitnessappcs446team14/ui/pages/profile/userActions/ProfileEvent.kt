package com.example.fitnessappcs446team14.ui.pages.profile.userActions

sealed interface ProfileEvent {
    data object Edit: ProfileEvent
    data object Logout: ProfileEvent
    data object GetInfo: ProfileEvent
    data object FlipWorkoutPrivacySetting: ProfileEvent
    data object FlipKpiPrivacySetting: ProfileEvent
    data class ChangeName(val name: String): ProfileEvent
    data class ChangeEmail(val email: String): ProfileEvent
    data class ChangeUsername(val username: String): ProfileEvent
    data object DismissSnackbar: ProfileEvent
}