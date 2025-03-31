package com.example.fitnessappcs446team14.ui.pages.profile.userActions

data class ProfileUiState(
    val editing: Boolean = false,
    val logout: Boolean = false,
    val name: String = "",
    val email: String = "",
    val username: String = "",
    val fakeSetting: Boolean = false,
    val error: String = "",
)