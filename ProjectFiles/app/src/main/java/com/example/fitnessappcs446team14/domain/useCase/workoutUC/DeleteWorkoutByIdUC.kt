package com.example.fitnessappcs446team14.domain.useCase.workoutUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.domain.repository.WorkoutRepository
import javax.inject.Inject

class DeleteWorkoutByIdUC @Inject constructor(
    private val deleteWorkoutByIdRepository: WorkoutRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to remove workout"
        const val TAG = "DeleteWorkoutByIdUC"
    }

    suspend operator fun invoke(
        id: String,
    ): Resource<Boolean> {
        val result = deleteWorkoutByIdRepository.deleteWorkoutById(id)
        return if (result.data != null) {
            if (result.data.success) Resource.Success(true) else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}