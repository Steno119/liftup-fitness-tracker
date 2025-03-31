package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.FeedUseCases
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
    private val range = 10
    private var startIndex = 0

    private val _uiState = MutableStateFlow(FeedUIState())
    val uiState: StateFlow<FeedUIState> = _uiState

    fun onFeedEvent(feedEvent: FeedEvent) {
        when(feedEvent) {
            is FeedEvent.GetAdditionalWorkouts -> {
                getFeed()
                startIndex += range
            }
        }
    }

    private fun getFeed() {
        viewModelScope.launch {
            // don't call backend if we detect no more workouts
            if (_uiState.value.maxWorkoutsReached) {
                return@launch
            }

            val response = feedUseCases.getFeed(startIndex, startIndex + range)
            if (response.data == null) {
                // TODO: error handling for feed
                // ehhhhh tbh there's a loading spinner I feel like that's good enough
                return@launch
            }
            if (response.data.size < range) {
                _uiState.update {  it.copy(maxWorkoutsReached = true) }
            }
            _uiState.update {
                it.copy(
                    workouts = it.workouts + response.data
                )
            }
        }
    }
}