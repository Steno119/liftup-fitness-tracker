package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiItem
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.KpiUnit
import com.example.fitnessappcs446team14.types.Metric
import com.example.fitnessappcs446team14.types.WorkoutItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.viewProfile.userActions.ViewProfileEvent
import com.example.fitnessappcs446team14.ui.pages.viewProfile.userActions.ViewProfileUIState
import kotlinx.coroutines.launch

@HiltViewModel
class ViewProfileViewModel @Inject constructor(
//    private val viewProfileUseCases: viewProfileUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(ViewProfileUIState())
    val uiState: StateFlow<ViewProfileUIState> = _uiState

    fun onViewProfileEvent(viewProfileEvent: ViewProfileEvent) {
        when(viewProfileEvent) {
            is ViewProfileEvent.GetProfile -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.getProfile(
//                        user = Constants.TEST_USERNAME // TODO: update this to be the userID
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just fake set the name
                        _uiState.update {
                            it.copy(
                                ProfileName = "John Doe",
                                ProfileId = "0"
                            )
                        }
                    }
                }
            }
            is ViewProfileEvent.GetKPIs -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.getKPIs(
//                        user = Constants.TEST_USERNAME // TODO: update this to be the userID
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just fake set the KPIs
                        _uiState.update {
                            it.copy(
                                KPIs = listOf(
                                    KpiItem("Workouts", "10", "In the Past 14 Days"),
                                    KpiItem("Calories Burned", "1000", "In the Past 14 Days"),
                                    KpiItem("Average Heart Rate", "100", "In the Past 14 Days"),
                                )
                            )
                        }
                    }
                }
            }
            is ViewProfileEvent.GetIsFriendOrRequested -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.getIsFriend(
//                        user = Constants.TEST_USERNAME, // TODO: update this to be the userID
//                        friend = viewProfileEvent.uid
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just fake set the isFriend
                        _uiState.update {
                            it.copy(
                                isFriend = true
                            )
                        }
                    }
                }
            }
            is ViewProfileEvent.GetWorkouts -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.getWorkouts(
//                        user = Constants.TEST_USERNAME, // TODO: update this to be the userID
//                        friend = viewProfileEvent.uid
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just fake set the workouts
                        _uiState.update {
                            it.copy(
                                PastWorkouts = listOf(
                                    WorkoutItem("105", "2025/03", 15, "9:00 AM", "10:00 AM", "Legs", listOf(
                                        Exercise("Squats", listOf(Metric(KpiType.REPS, "10", KpiUnit.REPS), Metric(KpiType.WEIGHT, "100", KpiUnit.KG), Metric(KpiType.REST, "1", KpiUnit.MIN), Metric(KpiType.CALORIES, "100", KpiUnit.CAL))),
                                    )),
                                )
                            )
                        }
                    }
                }
            }
            is ViewProfileEvent.AddFriend -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.addFriend(
//                        user = Constants.TEST_USERNAME, // TODO: update this to be the userID
//                        friend = viewProfileEvent.uid
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just fake set the isFriend
                        _uiState.update {
                            it.copy(
                                isRequested = true
                            )
                        }
                    }
                }
            }
            is ViewProfileEvent.RemoveRequest -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.removeRequest(
//                        user = Constants.TEST_USERNAME, // TODO: update this to be the userID
//                        friend = viewProfileEvent.uid
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just fake set the isFriend
                        _uiState.update {
                            it.copy(
                                isRequested = false
                            )
                        }
                    }
                }
            }
            is ViewProfileEvent.RemoveFriend -> {
                viewModelScope.launch {
//                    val response = workoutUseCases.removeFriend(
//                        user = Constants.TEST_USERNAME, // TODO: update this to be the userID
//                        friend = viewProfileEvent.uid
//                    )

                    if (true) { // TODO: Was response.data == null
                        // Todo: Actually handle error response properly
                        // In the meantime, just fake set the isFriend
                        _uiState.update {
                            it.copy(
                                isFriend = false
                            )
                        }
                    }
                }
            }
        }
    }
}