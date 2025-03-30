package com.example.fitnessappcs446team14.data.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.EmptyRequest
import com.example.fitnessappcs446team14.data.remote.api.addWorkout.AddWorkoutRequest
import com.example.fitnessappcs446team14.data.remote.api.addWorkout.AddWorkoutResponse
import com.example.fitnessappcs446team14.data.remote.api.deleteWorkoutById.DeleteWorkoutByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.deleteWorkoutById.DeleteWorkoutByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getNextWorkout.GetNextWorkoutRequest
import com.example.fitnessappcs446team14.data.remote.api.getNextWorkout.GetNextWorkoutResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutById.GetWorkoutByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutById.GetWorkoutByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutByMonth.GetWorkoutByMonthRequest
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutByMonth.GetWorkoutByMonthResponse
import com.example.fitnessappcs446team14.data.remote.api.getWorkoutTemplates.GetWorkoutTemplatesResponse
import com.example.fitnessappcs446team14.data.remote.api.updateWorkoutById.UpdateWorkoutByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.updateWorkoutById.UpdateWorkoutByIdResponse
import com.example.fitnessappcs446team14.data.remote.service.WorkoutApi
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.domain.repository.WorkoutRepository
import javax.inject.Inject

class WorkoutRepositoryImpl @Inject constructor(
    private val workoutApi: WorkoutApi,
) : WorkoutRepository, ApiHandleRepository() {

    override suspend fun updateWorkoutById(
        workout: WorkoutItem,
        isTemplate: Boolean,
    ): Resource<UpdateWorkoutByIdResponse> {
        val updateWorkoutByIdRequest = UpdateWorkoutByIdRequest(
            id = workout.id,
            yearMonth = workout.yearMonth,
            workout = workout
        )
        val apiPostReqFunc: ApiPostReqFunc<UpdateWorkoutByIdRequest, UpdateWorkoutByIdResponse> = { req ->
            if (isTemplate) workoutApi.updateWorkoutTemplateById(req)
            else workoutApi.updateWorkoutById(req)
        }
        return apiPostReq(apiPostReqFunc, updateWorkoutByIdRequest)
    }

    override suspend fun addWorkout(
        workout: WorkoutItem,
        isTemplate: Boolean,
    ): Resource<AddWorkoutResponse> {
        val addWorkoutRequest = AddWorkoutRequest(yearMonth = workout.yearMonth, workout = workout)
        val apiPostReqFunc: ApiPostReqFunc<AddWorkoutRequest, AddWorkoutResponse> = { req ->
            if (isTemplate) workoutApi.addWorkoutTemplate(req)
            else workoutApi.addWorkout(req)
        }
        return apiPostReq(apiPostReqFunc, addWorkoutRequest)
    }

    override suspend fun getWorkoutByMonth(
        yearMonth: String,
    ): Resource<GetWorkoutByMonthResponse> {
        val getWorkoutByMonthRequest = GetWorkoutByMonthRequest(yearMonth = yearMonth)
        val apiPostReqFunc: ApiPostReqFunc<GetWorkoutByMonthRequest, GetWorkoutByMonthResponse> = { req ->
            workoutApi.getWorkoutByMonth(req)
        }
        return apiPostReq(apiPostReqFunc, getWorkoutByMonthRequest)
    }

    override suspend fun getWorkoutById(
        id: String,
        isTemplate: Boolean,
    ): Resource<GetWorkoutByIdResponse> {
        val getWorkoutByIdRequest = GetWorkoutByIdRequest(id = id)
        val apiPostReqFunc: ApiPostReqFunc<GetWorkoutByIdRequest, GetWorkoutByIdResponse> = { req ->
            if (isTemplate) workoutApi.getWorkoutTemplateById(req)
            else workoutApi.getWorkoutById(req)
        }
        return apiPostReq(apiPostReqFunc, getWorkoutByIdRequest)
    }

    override suspend fun deleteWorkoutById(
        id: String,
        isTemplate: Boolean,
    ): Resource<DeleteWorkoutByIdResponse> {
        val deleteWorkoutByIdRequest = DeleteWorkoutByIdRequest(id = id)
        val apiPostReqFunc: ApiPostReqFunc<DeleteWorkoutByIdRequest, DeleteWorkoutByIdResponse> = { req ->
            if (isTemplate) workoutApi.deleteWorkoutTemplateById(req)
            else workoutApi.deleteWorkoutById(req)
        }
        return apiPostReq(apiPostReqFunc, deleteWorkoutByIdRequest)
    }

    override suspend fun getNextWorkout(): Resource<GetNextWorkoutResponse> {
        val getNextWorkoutRequest = GetNextWorkoutRequest()
        val apiPostReqFunc: ApiPostReqFunc<GetNextWorkoutRequest, GetNextWorkoutResponse> = { req ->
            workoutApi.getNextWorkout(req)
        }
        return apiPostReq(apiPostReqFunc, getNextWorkoutRequest)
    }

    override suspend fun getWorkoutTemplates(): Resource<GetWorkoutTemplatesResponse> {
        val getWorkoutTemplatesRequest = EmptyRequest
        val apiPostReqFunc: ApiPostReqFunc<EmptyRequest, GetWorkoutTemplatesResponse> = { req ->
            workoutApi.getWorkoutTemplates(req)
        }
        return apiPostReq(apiPostReqFunc, getWorkoutTemplatesRequest)
    }
}