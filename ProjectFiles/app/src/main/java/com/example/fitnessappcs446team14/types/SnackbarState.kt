package com.example.fitnessappcs446team14.types

data class SnackbarState(
    var showMessage: Boolean = false,
    val type: SnackbarType = SnackbarType.NONE,
    val message: String = "",
)

enum class SnackbarType {
    NONE, SUCCESS, ERROR, INFO
}