package com.example.fitnessappcs446team14.domain.useCase.workoutUC

import android.util.Log
import com.example.fitnessappcs446team14.common.Constants
import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.domain.repository.WorkoutRepository
import com.example.fitnessappcs446team14.types.toWorkoutItem
import javax.inject.Inject

// No endpoint for workouts by day. Instead, get all workouts for a month then filter by day
// TODO: eventually when get_workout_by_day is added, update this
class GetWorkoutByDayUC @Inject constructor(
    private val workoutRepository: WorkoutRepository
) {
    companion object {
        const val UNEXPECTED_ERROR = Constants.NETWORK_ERROR
        const val FAILED = "We were unable to retrieve your workouts."
        const val TAG = "GetWorkoutByMonthUC"
    }

    suspend operator fun invoke(
        user: String,
        date: String,
    ): Resource<List<WorkoutItem>> {
        val yearMonth = date.split("/").take(2).joinToString("/")
        val day = date.takeLast(2).toInt()
        val result = workoutRepository.getWorkoutByMonth(user = user, yearMonth = yearMonth)
        return if (result.data != null) {
            if (result.data.success) {
                // replace each workoutWrapper item with an actual WorkoutItem
                val workouts = result.data.workoutWrappers.map{wrapper -> wrapper.toWorkoutItem()}
                // filter out only workouts that match the day
                val filtered = workouts.filter{workout -> workout.day == day}
                Resource.Success(filtered)
            } else Resource.Error(FAILED)
        } else {
            Log.e(TAG, UNEXPECTED_ERROR)
            Resource.Error(UNEXPECTED_ERROR)
        }
    }
}