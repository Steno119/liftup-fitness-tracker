package com.example.fitnessappcs446team14.domain.useCase.exerciseUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.ExerciseRepository
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetWorkoutByMonthUC
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.toExercise
import javax.inject.Inject

class GetUserExercisesUC @Inject constructor(
    private val exerciseRepository: ExerciseRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to retrieve exercises"
        const val TAG = "GetUserExercisesUC"
    }

    suspend operator fun invoke(): Resource<List<Exercise>> {
        val result = exerciseRepository.getUserExercises()
        return if (result.data != null) {
            if (result.data.success) {
                // replace each exerciseWrapper item with an actual Exercise
                val out = result.data.exerciseWrappers.map{wrapper -> wrapper.toExercise()}
                Resource.Success(out)
            } else Resource.Error(FAILED)
        } else {
            Log.e(GetWorkoutByMonthUC.TAG, GetWorkoutByMonthUC.UNEXPECTED_ERROR)
            Resource.Error(GetWorkoutByMonthUC.UNEXPECTED_ERROR)
        }
    }
}