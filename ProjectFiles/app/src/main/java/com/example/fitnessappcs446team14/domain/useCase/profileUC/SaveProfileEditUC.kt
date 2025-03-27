package com.example.fitnessappcs446team14.domain.useCase.profileUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.common.TokenManager
import com.example.fitnessappcs446team14.domain.repository.ProfileRepository
import javax.inject.Inject

class SaveProfileEditUC @Inject constructor(
    private val tokenManager: TokenManager,
    private val profileRepository: ProfileRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = "An unexpected error has occurred."
        const val FAILED = "Failed to update profile"
        const val TAG = "SaveProfileEditUC"
    }

    suspend operator fun invoke(
        name: String,
        email: String,
        username: String
    ): Resource<Boolean> {
        val result = profileRepository.saveEdit(name, email, username)
        return if (result.data != null) {
            if (result.data.success) {
                tokenManager.saveToken(result.data.token)
                Resource.Success(true)
            } else {
                Resource.Error("$FAILED: ${result.data.error ?: UNEXPECTED_ERROR}")
            }
        } else {
            Log.e(TAG, "$FAILED: ${result.message ?: UNEXPECTED_ERROR}")
            Resource.Error("$FAILED: ${result.message ?: UNEXPECTED_ERROR}")
        }
    }
}