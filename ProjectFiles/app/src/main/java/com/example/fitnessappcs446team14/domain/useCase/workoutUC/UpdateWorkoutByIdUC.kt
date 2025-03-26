package com.example.fitnessappcs446team14.domain.useCase.workoutUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.domain.repository.WorkoutRepository
import javax.inject.Inject

class UpdateWorkoutByIdUC @Inject constructor(
    private val workoutRepository: WorkoutRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to update workout"
        const val TAG = "UpdateWorkoutByIdUC"
    }

    suspend operator fun invoke(
        workout: WorkoutItem,
    ): Resource<Boolean> {
        val result = workoutRepository.updateWorkoutById(workout)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(true) else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}