package com.example.fitnessappcs446team14.domain.useCase.workoutUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.domain.repository.WorkoutRepository
import com.example.fitnessappcs446team14.types.toWorkoutItem
import javax.inject.Inject

class GetWorkoutByIdUC @Inject constructor(
    private val workoutRepository: WorkoutRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "We were unable to retrieve your workout."
        const val TAG = "GetWorkoutByIdUC"
    }

    suspend operator fun invoke(
        id: String
    ): Resource<WorkoutItem> {
        val result = workoutRepository.getWorkoutById(id = id)

        return if (result.data != null) {
            if (result.data.success) Resource.Success(result.data.workoutWrapper.toWorkoutItem())
            else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}