package com.example.fitnessappcs446team14.ui.pages.settings.userActions

sealed interface SettingsEvent {
    data object Logout: SettingsEvent
}