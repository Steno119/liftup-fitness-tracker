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
        const val TAG = "UpdateWorkoutByIdUC"
    }

    private fun getErrorMessage(isTemplate: Boolean): String {
        return when (isTemplate) {
            true -> {
                "Failed to update workout template"
            }
            false -> {
                "Failed to update workout"
            }
        }
    }

    suspend operator fun invoke(
        workout: WorkoutItem,
        isTemplate: Boolean = false,
    ): Resource<Boolean> {
        val result = workoutRepository.updateWorkoutById(workout, isTemplate)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(true)
            else Resource.Error(getErrorMessage(isTemplate))
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}