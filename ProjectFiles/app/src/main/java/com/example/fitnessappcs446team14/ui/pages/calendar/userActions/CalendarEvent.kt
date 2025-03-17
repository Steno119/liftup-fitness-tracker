package com.example.fitnessappcs446team14.ui.pages.calendar.userActions

import com.example.fitnessappcs446team14.types.WorkoutItem

sealed interface CalendarEvent {
    data class GetMonth(val YearMonth: String): CalendarEvent
    data class AddWorkoutDate(val newWorkout: WorkoutItem): CalendarEvent
    data class RemoveWorkoutDate(val workout: WorkoutItem): CalendarEvent
    data class EditWorkoutDate(val oldWorkout: WorkoutItem, val newWorkout: WorkoutItem): CalendarEvent
    data class ShowAddEventDialog(val show: Boolean, val date: String): CalendarEvent
    data class ShowEditEventDialog(val show: Boolean, val selectedEvent: WorkoutItem?): CalendarEvent
    data class ShowWorkoutList(val show: Boolean, val workoutItems: List<WorkoutItem>): CalendarEvent
    data object DismissSnackbar: CalendarEvent
}