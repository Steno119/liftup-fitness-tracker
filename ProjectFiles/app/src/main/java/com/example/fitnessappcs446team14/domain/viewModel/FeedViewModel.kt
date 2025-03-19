package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.FeedUseCases
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.KpiUnit
import com.example.fitnessappcs446team14.types.Metric
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.ui.pages.feed.userActions.FeedEvent
import com.example.fitnessappcs446team14.ui.pages.feed.userActions.FeedUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val feedUseCases: FeedUseCases
): ViewModel() {
    private val range = 50

    private var startIndex = 0

    private val _uiState = MutableStateFlow(FeedUIState())
    val uiState: StateFlow<FeedUIState> = _uiState

    init {
        getFeed()
    }

    fun onFeedEvent(feedEvent: FeedEvent) {
        when(feedEvent) {
            is FeedEvent.GetAdditionalWorkouts -> {
                startIndex += range
                getFeed()
            }
        }
    }

    private fun getFeed() {
        viewModelScope.launch {
            val response = feedUseCases.getFeed(startIndex, startIndex + range)
            if (response.data != null) {
                _uiState.update {
                    it.copy(
                        workouts = it.workouts + response.data
                    )
                }
            }
        }
    }
}