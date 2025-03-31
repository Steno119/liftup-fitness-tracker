package com.example.fitnessappcs446team14.dependencyInjection

import android.content.Context
import android.content.SharedPreferences
import com.example.fitnessappcs446team14.common.Constants.AUTH_PREFS
import com.example.fitnessappcs446team14.common.TokenManager
import com.example.fitnessappcs446team14.data.remote.service.AuthApi
import com.example.fitnessappcs446team14.data.remote.service.ProfileApi
import com.example.fitnessappcs446team14.data.remote.service.ExerciseApi
import com.example.fitnessappcs446team14.data.remote.service.FriendsApi
import com.example.fitnessappcs446team14.data.remote.service.WorkoutApi
import com.example.fitnessappcs446team14.data.repository.AuthRepositoryImpl
import com.example.fitnessappcs446team14.data.repository.ExerciseRepositoryImpl
import com.example.fitnessappcs446team14.data.repository.FeedRepositoryImpl
import com.example.fitnessappcs446team14.data.repository.ProfileRepositoryImpl
import com.example.fitnessappcs446team14.data.repository.FriendsRepositoryImpl
import com.example.fitnessappcs446team14.data.repository.WorkoutRepositoryImpl
import com.example.fitnessappcs446team14.domain.repository.AuthRepository
import com.example.fitnessappcs446team14.domain.repository.ExerciseRepository
import com.example.fitnessappcs446team14.domain.repository.FeedRepository
import com.example.fitnessappcs446team14.domain.repository.ProfileRepository
import com.example.fitnessappcs446team14.domain.repository.FriendsRepository
import com.example.fitnessappcs446team14.domain.repository.WorkoutRepository
import com.example.fitnessappcs446team14.domain.useCase.AuthUC.AuthUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.AddWorkoutUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.DeleteWorkoutByIdUC
import com.example.fitnessappcs446team14.domain.useCase.FeedUseCases
import com.example.fitnessappcs446team14.domain.useCase.GetFeedUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetWorkoutByDayUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetWorkoutByIdUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetWorkoutByMonthUC
import com.example.fitnessappcs446team14.domain.useCase.AuthUC.LoginRegisterUC
import com.example.fitnessappcs446team14.domain.useCase.AuthUseCases
import com.example.fitnessappcs446team14.domain.useCase.ProfileUseCases
import com.example.fitnessappcs446team14.domain.useCase.ExerciseUseCases
import com.example.fitnessappcs446team14.domain.useCase.FriendsUseCases
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.UpdateWorkoutByIdUC
import com.example.fitnessappcs446team14.domain.useCase.WorkoutUseCases
import com.example.fitnessappcs446team14.domain.useCase.profileUC.SaveProfileEditUC
import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.AddExerciseUC
import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.DeleteExerciseByIdUC
import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.GetExerciseByIdUC
import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.GetUserExercisesUC
import com.example.fitnessappcs446team14.domain.useCase.exerciseUC.UpdateExerciseByIdUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.CheckFriendStatusUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.GetFriendKpisUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.GetFriendRequestsUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.GetFriendWorkoutsUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.GetFriendsUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.SearchUsersUC
import com.example.fitnessappcs446team14.domain.useCase.friendsUC.UpdateFriendRequestUC
import com.example.fitnessappcs446team14.domain.useCase.profileUC.GetUserProfileUC
import com.example.fitnessappcs446team14.domain.useCase.profileUC.SetUserPrivacyUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetNextWorkoutUC
import com.example.fitnessappcs446team14.domain.useCase.workoutUC.GetWorkoutTemplatesUC
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideTokenManager(sharedPreferences: SharedPreferences): TokenManager {
        return TokenManager(sharedPreferences)
    }

    @Provides
    @Singleton
    fun provideSharedPreferences(@ApplicationContext context: Context): SharedPreferences {
        return context.getSharedPreferences(AUTH_PREFS, Context.MODE_PRIVATE)
    }

    @Singleton
    @Provides
    fun provideLoginRegisterRepository(
        authApi: AuthApi
    ): AuthRepository {
        return AuthRepositoryImpl(authApi)
    }

    @Singleton
    @Provides
    fun provideLoginRegisterUseCases(
        tokenManager: TokenManager,
        authRepository: AuthRepository
    ): AuthUseCases {
        return AuthUseCases(
            authUC = AuthUC(authRepository),
            loginRegister = LoginRegisterUC(
                tokenManager,
                authRepository
            ),
        )
    }

    @Singleton
    @Provides
    fun provideWorkoutRepository(
        workoutApi: WorkoutApi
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
            deleteWorkoutById = DeleteWorkoutByIdUC(workoutRepository),
            getNextWorkout = GetNextWorkoutUC(workoutRepository),
            getWorkoutTemplates = GetWorkoutTemplatesUC(workoutRepository),
        )
    }

    @Singleton
    @Provides
    fun provideFeedRepository(
        feedApi: WorkoutApi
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

    @Singleton
    @Provides
    fun provideProfileRepository(
        profileApi: ProfileApi
    ): ProfileRepository {
        return ProfileRepositoryImpl(profileApi)
    }

    @Singleton
    @Provides
    fun provideProfileUseCases(
        tokenManager: TokenManager,
        profileRepository: ProfileRepository
    ): ProfileUseCases {
        return ProfileUseCases(
            saveEditProfile = SaveProfileEditUC(tokenManager, profileRepository),
            getUserProfile = GetUserProfileUC(profileRepository),
            setUserPrivacy = SetUserPrivacyUC(profileRepository)
        )
    }

    @Singleton
    @Provides
    fun provideFriendsRepository(
        friendsApi: FriendsApi
    ): FriendsRepository {
        return FriendsRepositoryImpl(friendsApi)
    }

    @Singleton
    @Provides
    fun provideFriendsUseCases(
        friendsRepository: FriendsRepository
    ): FriendsUseCases {
        return FriendsUseCases(
            getFriends = GetFriendsUC(friendsRepository),
            getFriendRequests = GetFriendRequestsUC(friendsRepository),
            searchUsers = SearchUsersUC(friendsRepository),
            updateFriendRequest = UpdateFriendRequestUC(friendsRepository),
            checkFriendStatus = CheckFriendStatusUC(friendsRepository),
            getFriendWorkouts = GetFriendWorkoutsUC(friendsRepository),
            getFriendKpis = GetFriendKpisUC(friendsRepository),
        )
    }

    @Singleton
    @Provides
    fun provideExerciseRepository(
        exerciseApi: ExerciseApi
    ): ExerciseRepository {
        return ExerciseRepositoryImpl(exerciseApi)
    }

    @Singleton
    @Provides
    fun provideExerciseUseCases(
        exerciseRepository: ExerciseRepository,
    ): ExerciseUseCases {
        return ExerciseUseCases(
            addExercise = AddExerciseUC(exerciseRepository),
            getExerciseById = GetExerciseByIdUC(exerciseRepository),
            getUserExercises = GetUserExercisesUC(exerciseRepository),
            updateExerciseById = UpdateExerciseByIdUC(exerciseRepository),
            deleteExerciseById = DeleteExerciseByIdUC(exerciseRepository),
        )
    }
}