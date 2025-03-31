package com.example.fitnessappcs446team14.domain.useCase.exerciseUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.ExerciseRepository
import javax.inject.Inject

class DeleteExerciseByIdUC @Inject constructor(
    private val exerciseRepository: ExerciseRepository,
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to delete exercise"
        const val TAG = "DeleteExerciseByIdUC"
    }

    suspend operator fun invoke(
        id: String,
    ): Resource<Boolean> {
        val result = exerciseRepository.deleteExerciseById(id)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(true)
            else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}