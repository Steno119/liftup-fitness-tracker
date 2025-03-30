package com.example.fitnessappcs446team14.ui.pages.feed.userActions

sealed interface FeedEvent {
    data object GetAdditionalWorkouts: FeedEvent
}