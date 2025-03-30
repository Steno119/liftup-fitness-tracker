package com.example.fitnessappcs446team14.ui.pages.feed.userActions

import com.example.fitnessappcs446team14.types.WorkoutItem

data class FeedUIState (
    val workouts: List<WorkoutItem> = emptyList(),
    val maxWorkoutsReached: Boolean = false,
)