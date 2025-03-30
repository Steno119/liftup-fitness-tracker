package com.example.fitnessappcs446team14.types

import androidx.compose.ui.graphics.Color

data class Friend(
    val name: String = "",
    val uid: String = "",
)

data class SearchedUser(
    val name: String = "",
    val uid: String = "",
    val isFriend: Boolean = false,
    val isRequested: Boolean = false,
)

data class RequestedFriend(
    val name: String = "",
    val uid: String = "",
)

enum class FriendRequestAction {
    SEND, UNSEND, ACCEPT, DECLINE, REMOVE
}

fun nameToColor(name: String): Color {
    val hash = name.fold(0) { acc, char -> acc * 31 + char.code } // Simple hash function

    // Extract RGB values from the hash
    val r = (hash shr 16 and 0xFF) // Extract red component
    val g = (hash shr 8 and 0xFF)  // Extract green component
    val b = (hash and 0xFF)        // Extract blue component

    return Color(r, g, b) // Create color
}