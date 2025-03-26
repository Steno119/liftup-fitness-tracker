package com.example.fitnessappcs446team14.domain.useCase.workoutUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.domain.repository.WorkoutRepository
import com.example.fitnessappcs446team14.types.toWorkoutItem
import javax.inject.Inject

class GetWorkoutByMonthUC @Inject constructor(
    private val workoutRepository: WorkoutRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "Failed to retrieve workouts"
        const val TAG = "GetWorkoutByMonthUC"
    }

    suspend operator fun invoke(
        user: String,
        yearMonth: String,
    ): Resource<List<WorkoutItem>> {
        val result = workoutRepository.getWorkoutByMonth(user = user, yearMonth = yearMonth)
        return if (result.data != null) {
            if (result.data.success) {
                // replace each workoutWrapper item with an actual WorkoutItem
                val out = result.data.workoutWrappers.map{wrapper -> wrapper.toWorkoutItem()}
                Resource.Success(out)
            } else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}