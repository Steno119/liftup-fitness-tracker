package com.example.fitnessappcs446team14.types

data class SearchStatusResponse(
    val is_requested: Boolean = false,
    val is_friend: Boolean = false,
)

fun searchResponseToSearchedUser(status: Map<String, SearchStatusResponse>): List<SearchedUser> {
    val new = status.map { entry ->
        SearchedUser(
            name = entry.key,
            uid = entry.key, // TODO: name and uid should not be equal
            isFriend = entry.value.is_friend,
            isRequested = entry.value.is_requested,
        )
    }
    return new
}
