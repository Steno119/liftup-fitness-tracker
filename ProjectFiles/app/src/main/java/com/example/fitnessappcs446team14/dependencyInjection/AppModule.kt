package com.example.fitnessappcs446team14.dependencyInjection

import com.example.fitnessappcs446team14.data.remote.service.ApiService
import com.example.fitnessappcs446team14.data.repository.FeedRepositoryImpl
import com.example.fitnessappcs446team14.data.repository.LoginRegisterRepositoryImpl
import com.example.fitnessappcs446team14.data.repository.WorkoutRepositoryImpl
import com.example.fitnessappcs446team14.domain.repository.FeedRepository
import com.example.fitnessappcs446team14.domain.repository.LoginRegisterRepository
import com.example.fitnessappcs446team14.domain.repository.WorkoutRepository
import com.example.fitnessappcs446team14.domain.useCase.AddWorkoutUC
import com.example.fitnessappcs446team14.domain.useCase.DeleteWorkoutByIdUC
import com.example.fitnessappcs446team14.domain.useCase.FeedUseCases
import com.example.fitnessappcs446team14.domain.useCase.GetFeedUC
import com.example.fitnessappcs446team14.domain.useCase.GetWorkoutByDayUC
import com.example.fitnessappcs446team14.domain.useCase.GetWorkoutByIdUC
import com.example.fitnessappcs446team14.domain.useCase.GetWorkoutByMonthUC
import com.example.fitnessappcs446team14.domain.useCase.LoginRegisterUC
import com.example.fitnessappcs446team14.domain.useCase.LoginRegisterUseCases
import com.example.fitnessappcs446team14.domain.useCase.UpdateWorkoutByIdUC
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Singleton
    @Provides
    fun provideLoginRegisterRepository(
        loginRegisterApi: ApiService
    ): LoginRegisterRepository {
        return LoginRegisterRepositoryImpl(loginRegisterApi)
    }

    @Singleton
    @Provides
    fun provideLoginRegisterUseCases(
        loginRegisterRepository: LoginRegisterRepository
    ): LoginRegisterUseCases {
        return LoginRegisterUseCases(
            loginRegister = LoginRegisterUC(loginRegisterRepository),
        )
    }

    @Singleton
    @Provides
    fun provideWorkoutRepository(
        workoutApi: ApiService
    ): WorkoutRepository {
        return WorkoutRepositoryImpl(workoutApi)
    }

    @Singleton
    @Provides
    fun provideWorkoutUseCases(
        workoutRepository: WorkoutRepository
    ): WorkoutUseCases {
        return WorkoutUseCases(
            addWorkout = AddWorkoutUC(workoutRepository),
            getWorkoutById = GetWorkoutByIdUC(workoutRepository),
            updateWorkoutById = UpdateWorkoutByIdUC(workoutRepository),
            getWorkoutByMonth = GetWorkoutByMonthUC(workoutRepository),
            getWorkoutByDay = GetWorkoutByDayUC(workoutRepository),
            deleteWorkoutByIdUC = DeleteWorkoutByIdUC(workoutRepository)
        )
    }

    @Singleton
    @Provides
    fun provideFeedRepository(
        feedApi: ApiService
    ): FeedRepository {
        return FeedRepositoryImpl(feedApi)
    }

    @Singleton
    @Provides
    fun provideFeedUseCases(
        feedRepository: FeedRepository
    ): FeedUseCases {
        return FeedUseCases(
            getFeed = GetFeedUC(feedRepository)
        )
    }
}