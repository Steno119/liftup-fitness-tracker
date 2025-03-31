package com.example.fitnessappcs446team14.domain.useCase.exerciseUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.ExerciseRepository
import com.example.fitnessappcs446team14.types.Exercise
import javax.inject.Inject

class AddExerciseUC @Inject constructor(
    private val exerciseRepository: ExerciseRepository,
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to create exercise"
        const val TAG = "AddExerciseUC"
    }

    suspend operator fun invoke(
        exercise: Exercise,
    ): Resource<String> {
        val result = exerciseRepository.addExercise(exercise)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(result.data.id)
            else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}