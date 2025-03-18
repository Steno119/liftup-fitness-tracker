package com.example.fitnessappcs446team14.ui.pages.profile.userActions

data class ProfileUiState(
    val logout: Boolean = false,
    val name: String = "",
    val email: String = "",
    val fakeSetting: Boolean = false,
)