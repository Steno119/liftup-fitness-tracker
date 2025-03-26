package com.example.fitnessappcs446team14.ui.pages.profile.userActions

sealed interface ProfileEvent {
    data object Logout: ProfileEvent
    data object GetInfo: ProfileEvent
    data object flipFakeSetting: ProfileEvent
}