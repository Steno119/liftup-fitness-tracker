package com.example.fitnessappcs446team14.domain.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessappcs446team14.common.TokenManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TokenViewModel @Inject constructor(
    private val tokenManager: TokenManager
): ViewModel() {
    private val _tokenValid = MutableStateFlow(false)
    val tokenValid: StateFlow<Boolean> = _tokenValid

    init {
        viewModelScope.launch {
            tokenManager.getTokenFlow().collect { token ->
                _tokenValid.value = token != null
            }
        }
    }
}