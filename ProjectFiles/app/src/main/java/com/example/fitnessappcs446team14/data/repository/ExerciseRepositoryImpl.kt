package com.example.fitnessappcs446team14.data.repository

import com.example.fitnessappcs446team14.common.Resource
import com.example.fitnessappcs446team14.data.remote.api.addExercise.AddExerciseRequest
import com.example.fitnessappcs446team14.data.remote.api.addExercise.AddExerciseResponse
import com.example.fitnessappcs446team14.data.remote.api.deleteExerciseById.DeleteExerciseByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.deleteExerciseById.DeleteExerciseByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getExerciseById.GetExerciseByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.getExerciseById.GetExerciseByIdResponse
import com.example.fitnessappcs446team14.data.remote.api.getUserExercises.GetUserExercisesResponse
import com.example.fitnessappcs446team14.data.remote.api.updateExerciseById.UpdateExerciseByIdRequest
import com.example.fitnessappcs446team14.data.remote.api.updateExerciseById.UpdateExerciseByIdResponse
import com.example.fitnessappcs446team14.data.remote.service.ExerciseApi
import com.example.fitnessappcs446team14.domain.repository.ExerciseRepository
import com.example.fitnessappcs446team14.types.Exercise
import javax.inject.Inject

class ExerciseRepositoryImpl @Inject constructor(
    private val exerciseApi: ExerciseApi,
) : ExerciseRepository, ApiHandleRepository() {

    override suspend fun addExercise(
        exercise: Exercise,
    ): Resource<AddExerciseResponse> {
        val addExerciseRequest = AddExerciseRequest(
            exercise = exercise
        )
        val apiPostReqFunc: ApiPostReqFunc<AddExerciseRequest, AddExerciseResponse> = { req ->
            exerciseApi.addExercise(req)
        }
        return apiPostReq(apiPostReqFunc, addExerciseRequest)
    }

    override suspend fun getExerciseById(
        id: String,
    ): Resource<GetExerciseByIdResponse> {
        val getExerciseByIdRequest = GetExerciseByIdRequest(
            id = id
        )
        val apiPostReqFunc: ApiPostReqFunc<GetExerciseByIdRequest, GetExerciseByIdResponse> = { req ->
            exerciseApi.getExerciseById(req)
        }
        return apiPostReq(apiPostReqFunc, getExerciseByIdRequest)
    }

    override suspend fun getUserExercises(): Resource<GetUserExercisesResponse> {
        val apiGetReqFunc: ApiGetReqFunc<GetUserExercisesResponse> = { exerciseApi.getUserExercises() }
        return apiGetReq(apiGetReqFunc)
    }

    override suspend fun updateExerciseById(
        exercise: Exercise
    ): Resource<UpdateExerciseByIdResponse> {
        val updateExerciseByIdRequest = UpdateExerciseByIdRequest(
            id = exercise.id,
            exercise = exercise
        )
        val apiPostReqFunc: ApiPostReqFunc<UpdateExerciseByIdRequest, UpdateExerciseByIdResponse> = { req ->
            exerciseApi.updateExerciseById(req)
        }
        return apiPostReq(apiPostReqFunc, updateExerciseByIdRequest)
    }

    override suspend fun deleteExerciseById(
        id: String
    ): Resource<DeleteExerciseByIdResponse> {
        val deleteExerciseByIdRequest = DeleteExerciseByIdRequest(
            id = id,
        )
        val apiPostReqFunc: ApiPostReqFunc<DeleteExerciseByIdRequest, DeleteExerciseByIdResponse> = { req ->
            exerciseApi.deleteExerciseById(req)
        }
        return apiPostReq(apiPostReqFunc, deleteExerciseByIdRequest)
    }
}