package com.example.fitnessappcs446team14.domain.viewModel
import androidx.lifecycle.ViewModel
import com.example.fitnessappcs446team14.types.KpiItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import com.example.fitnessappcs446team14.ui.pages.kpis.userActions.KpiEvent
import com.example.fitnessappcs446team14.ui.pages.kpis.userActions.KpiUIState

@HiltViewModel
class KpiViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(KpiUIState())
    val uiState: StateFlow<KpiUIState> = _uiState

    fun onKpiEvent(KpiEvent: KpiEvent) {
        when(KpiEvent) {
            is KpiEvent.GetKPIs -> {
                // TODO: Hook this up to the backend
                // Currently just sets the KPIs to a set value
                _uiState.value = KpiUIState(
                    listOfKpis = listOf(
                        KpiItem("Calories Burned", "0", "kcal"),
                        KpiItem("Distance", "0", "km"),
                        KpiItem("Steps", "0", "steps"),
                        KpiItem("Active Minutes", "0", "minutes"),
                        KpiItem("Heart Rate", "0", "bpm"),
                        KpiItem("Sleep", "0", "hours")
                    )
                )

            }
        }
    }
}