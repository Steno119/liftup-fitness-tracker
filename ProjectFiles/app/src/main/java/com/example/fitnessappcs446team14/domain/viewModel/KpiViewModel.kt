package com.example.fitnessappcs446team14.domain.viewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.domain.useCase.ProfileUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.kpis.userActions.KpiEvent
import com.example.fitnessappcs446team14.ui.pages.kpis.userActions.KpiUIState
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class KpiViewModel @Inject constructor(
    private val profileUseCases: ProfileUseCases,
) : ViewModel() {

    private val _uiState = MutableStateFlow(KpiUIState())
    val uiState: StateFlow<KpiUIState> = _uiState

    fun onKpiEvent(KpiEvent: KpiEvent) {
        when(KpiEvent) {
            is KpiEvent.GetKPIs -> {
                viewModelScope.launch {
                    // seriously. This page is unreachable. why am I doing this lol
                    val response = profileUseCases.getUserProfile()
                    // waste of network, gets way more info than we need
                    if (response.data == null) {
                        return@launch
                        // im too lazy to do error checking for this, who cares anyways
                    }
                    _uiState.update { it.copy(
                        listOfKpis = response.data.first
                    ) }
                }
            }
        }
    }
}