package com.example.fitnessappcs446team14.domain.useCase

import android.util.Log
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.LoginRegisterRepository
import com.example.fitnessappcs446team14.types.Password
import javax.inject.Inject

class LoginRegisterUC @Inject constructor(
    private val loginRegisterRepository: LoginRegisterRepository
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
        val result = loginRegisterRepository.loginRegister(username, password, newUser)
        return if (result.data != null) {
            Resource.Success(result.data.success)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}