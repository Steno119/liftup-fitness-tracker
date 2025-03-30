package com.example.fitnessappcs446team14.ui.pages.createTemplate.userActions

import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.WorkoutItem

sealed interface CreateTemplateEvent {
    data class GetTemplate(val templateId: String): CreateTemplateEvent
    data class EditTemplate(val template: WorkoutItem): CreateTemplateEvent
    data class DeleteTemplate(val templateId: String, val navigate: () -> Unit): CreateTemplateEvent
    data class SaveTemplate(val template: WorkoutItem, val navigate: () -> Unit): CreateTemplateEvent
    data object GetExercises: CreateTemplateEvent
    data class CreateExercises(val exercise: Exercise, val moveToCreateExercise: (id: String) -> Unit): CreateTemplateEvent
    data object DismissSnackbar: CreateTemplateEvent
}