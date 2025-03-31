package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.ProfileUseCases
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.types.SnackbarState
import com.example.fitnessappcs446team14.types.SnackbarType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.addWorkout.userActions.AddWorkoutEvent
import com.example.fitnessappcs446team14.ui.pages.addWorkout.userActions.AddWorkoutUIState
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class AddWorkoutViewModel @Inject constructor(
    private val workoutUseCases: WorkoutUseCases,
    private val profileUseCases: ProfileUseCases,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddWorkoutUIState())
    val uiState: StateFlow<AddWorkoutUIState> = _uiState

    private fun showSnackbar(type: SnackbarType, message: String) {
        _uiState.update {
            it.copy(
                snackbarState = SnackbarState(
                    showMessage = true,
                    type = type,
                    message = message,
                )
            )
        }
    }

    fun onAddWorkoutEvent(addWorkoutEvent: AddWorkoutEvent) {
        when(addWorkoutEvent) {
            is AddWorkoutEvent.DismissSnackbar -> {
                _uiState.update {
                    it.copy(
                        snackbarState = SnackbarState()
                    )
                }
            }
            is AddWorkoutEvent.AddWorkout -> {
                // If a template is selected, use the template's exercises but with the new workout's other details
                val newWorkout = addWorkoutEvent.currentTemplate?.let {
                    addWorkoutEvent.newWorkout.copy(
                        exercises = it.exercises
                    )
                } ?: addWorkoutEvent.newWorkout
                viewModelScope.launch {
                    val response = workoutUseCases.addWorkout(
                        workout = newWorkout
                    )

                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to create workout",
                        )
                        return@launch
                    }

                    // Note: can't show success Snackbar here because we navigate away from the page
                    addWorkoutEvent.moveToDetails(response.data)
                }
            }
            is AddWorkoutEvent.GetPrivacyDefault -> {
                viewModelScope.launch {
                    val response = profileUseCases.getUserProfile()
                    if (response.data == null) {
                        // just set to not public by default if it fails
                        _uiState.update { it.copy(
                            isPublic = false
                        ) }
                        return@launch
                    }
                    _uiState.update { it.copy(
                        isPublic = response.data.second.public
                    ) }
                }
            }
            is AddWorkoutEvent.FlipPublicToggle -> {
                viewModelScope.launch {
                    _uiState.update { it.copy(
                        isPublic = !it.isPublic
                    ) }
                }
            }
            is AddWorkoutEvent.UpdateWorkoutName -> {
                _uiState.update {
                    it.copy(
                        workoutName = addWorkoutEvent.workoutName
                    )
                }
            }
            is AddWorkoutEvent.UpdateDate -> {
                _uiState.update {
                    it.copy(
                        date = addWorkoutEvent.date
                    )
                }
            }
            is AddWorkoutEvent.UpdateStartTime -> {
                _uiState.update {
                    it.copy(
                        startTime = addWorkoutEvent.startTime
                    )
                }
            }
            is AddWorkoutEvent.UpdateEndTime -> {
                _uiState.update {
                    it.copy(
                        endTime = addWorkoutEvent.endTime
                    )
                }
            }
            is AddWorkoutEvent.ChooseTemplate -> {
                _uiState.update {
                    it.copy(
                        currentTemplate = addWorkoutEvent.template
                    )
                }
            }
            is AddWorkoutEvent.GetTemplates -> {
                viewModelScope.launch {
                    val response = workoutUseCases.getWorkoutTemplates()
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to retrieve templates",
                        )
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            Templates = response.data
                        )
                    }
                }
            }
            is AddWorkoutEvent.CreateTemplate -> {
                viewModelScope.launch {
                    val response = workoutUseCases.addWorkout(
                        workout = addWorkoutEvent.template,
                        isTemplate = true,
                    )
                    if (response.data == null) {
                        showSnackbar(
                            type = SnackbarType.ERROR,
                            message = response.message?: "Failed to create template",
                        )
                        return@launch
                    }
                    addWorkoutEvent.moveToCreateTemplate(response.data)
                }
            }
        }
    }
}