package com.example.fitnessappcs446team14.domain.useCase.exerciseUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.ExerciseRepository
import com.example.fitnessappcs446team14.types.Exercise
import javax.inject.Inject

class UpdateExerciseByIdUC @Inject constructor(
    private val exerciseRepository: ExerciseRepository,
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to update exercise"
        const val TAG = "UpdateExerciseByIdUC"
    }

    suspend operator fun invoke(
        exercise: Exercise,
    ): Resource<Boolean> {
        val result = exerciseRepository.updateExerciseById(exercise)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(true)
            else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}