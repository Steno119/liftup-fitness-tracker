package com.example.fitnessappcs446team14.domain.useCase.profileUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.ProfileRepository
import javax.inject.Inject

class SaveProfileEditUC @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = "An unexpected error has occurred."
        const val TAG = "SaveProfileEditUC"
    }

    suspend operator fun invoke(
        name: String,
        email: String,
        username: String
    ): Resource<Boolean> {
        val result = profileRepository.saveEdit(name, email, username)
        return if (result.data?.success == true) {
            Resource.Success(true)
        } else {
            Log.e(TAG, result.data?.error ?: UNEXPECTED_ERROR)
            Resource.Error(result.data?.error ?: UNEXPECTED_ERROR)
        }
    }
}