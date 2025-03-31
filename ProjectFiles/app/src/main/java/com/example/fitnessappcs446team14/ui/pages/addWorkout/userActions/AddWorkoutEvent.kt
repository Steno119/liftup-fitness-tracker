package com.example.fitnessappcs446team14.ui.pages.addWorkout.userActions

import com.example.fitnessappcs446team14.types.WorkoutItem

sealed interface AddWorkoutEvent {
    data class AddWorkout(val newWorkout: WorkoutItem, val currentTemplate: WorkoutItem?, val moveToDetails: (id: String) -> Unit): AddWorkoutEvent
    data class UpdateDate(val date: String): AddWorkoutEvent
    data class UpdateStartTime(val startTime: String): AddWorkoutEvent
    data class UpdateEndTime(val endTime: String): AddWorkoutEvent
    data class UpdateWorkoutName(val workoutName: String): AddWorkoutEvent
    data class ChooseTemplate(val template: WorkoutItem): AddWorkoutEvent
    data object GetTemplates: AddWorkoutEvent
    data object GetPrivacyDefault: AddWorkoutEvent
    data object FlipPublicToggle: AddWorkoutEvent
    data class CreateTemplate(val template: WorkoutItem, val moveToCreateTemplate: (id: String) -> Unit): AddWorkoutEvent
    data object DismissSnackbar: AddWorkoutEvent
}