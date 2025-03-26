package com.example.fitnessappcs446team14.domain.useCase.AuthUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.AuthRepository
import javax.inject.Inject

class AuthUC @Inject constructor(
    private val authRepository: AuthRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = "An unexpected error has occurred."
        const val TAG = "AuthUC"
    }

    suspend operator fun invoke(): Resource<Boolean> {
        val result = authRepository.authenticate()
        return if (result.data?.authenticated == true) {
            Resource.Success(true)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}