package com.example.fitnessappcs446team14.domain.useCase.exerciseUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.ExerciseRepository
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.toExercise
import javax.inject.Inject

class GetExerciseByIdUC @Inject constructor(
    private val exerciseRepository: ExerciseRepository,
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to retrieve exercise"
        const val TAG = "GetExerciseByIdUC"
    }

    suspend operator fun invoke(
        id: String,
    ): Resource<Exercise> {
        val result = exerciseRepository.getExerciseById(id)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(result.data.exerciseWrapper.toExercise())
            else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}