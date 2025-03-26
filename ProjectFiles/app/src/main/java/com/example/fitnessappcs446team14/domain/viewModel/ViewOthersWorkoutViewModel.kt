package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.KpiUnit
import com.example.fitnessappcs446team14.types.Metric
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions.ViewOthersWorkoutEvent
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions.ViewOthersWorkoutUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class ViewOthersWorkoutViewModel @Inject constructor(
//    private val workoutUseCases: workoutUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(ViewOthersWorkoutUIState())
    val uiState: StateFlow<ViewOthersWorkoutUIState> = _uiState

    fun onViewOthersWorkout(viewOthersWorkoutEvent: ViewOthersWorkoutEvent) {
        when(viewOthersWorkoutEvent) {
            is ViewOthersWorkoutEvent.GetWorkout -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.getWorkout(
//                        workoutId = viewOthersWorkoutEvent.workoutId
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just fake set the workout
                        _uiState.update {
                            it.copy(
                                workout = WorkoutItem(
                                    "105", "2025/03", 15, "9:00 AM", "10:00 AM", "Legs", listOf(
                                        Exercise(
                                            "Squats",
                                            listOf(
                                                Metric(KpiType.REPS, "10", KpiUnit.REPS),
                                                Metric(KpiType.WEIGHT, "100", KpiUnit.KG),
                                                Metric(KpiType.REST, "1", KpiUnit.MIN),
                                                Metric(KpiType.CALORIES, "100", KpiUnit.CAL)
                                            )
                                        ),
                                    )
                                )
                            )
                        }
                    }
                }
            }
            is ViewOthersWorkoutEvent.AddWorkoutToSelf -> {
                viewModelScope.launch {

                    // Update the workout's time to now TODO make this use todays date
                    _uiState.update {
                        it.copy(
                            workout = it.workout?.copy(
                                yearMonth = "2025/03",
                                day = 15,
                                startTime = "9:00 AM",
                                endTime = "10:00 AM"
                            )
                        )
                    }

//                    val response = workoutUseCases.addWorkoutToSelf(
//                        workoutId = viewOthersWorkoutEvent.workoutId
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just fake set the workout
                        viewOthersWorkoutEvent.moveToDetails(viewOthersWorkoutEvent.workoutId) // In the real one we will be navigating to the details page with the response id
                    }
                }
            }
        }
    }
}