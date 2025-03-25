package com.example.fitnessappcs446team14.domain.useCase.AuthUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.common.TokenManager
import com.example.fitnessappcs446team14.domain.repository.AuthRepository
import com.example.fitnessappcs446team14.types.Password
import javax.inject.Inject

class LoginRegisterUC @Inject constructor(
    private val tokenManager: TokenManager,
    private val authRepository: AuthRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = "An unexpected error has occurred."
        const val TAG = "LoginUC"
    }

    suspend operator fun invoke(
        username: String,
        password: Password,
        newUser: Boolean
    ): Resource<Boolean> {
        val result = authRepository.loginRegister(username, password, newUser)
        Log.e(TAG, result.data.toString())
        return if (result.data?.token != null) {
            tokenManager.saveToken(result.data.token)
            Resource.Success(true)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}