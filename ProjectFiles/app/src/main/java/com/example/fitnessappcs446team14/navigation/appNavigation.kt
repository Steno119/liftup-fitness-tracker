package com.example.fitnessappcs446team14.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fitnessappcs446team14.domain.viewModel.AddFriendsViewModel
import com.example.fitnessappcs446team14.domain.viewModel.AddWorkoutViewModel
import com.example.fitnessappcs446team14.domain.viewModel.CalendarViewModel
import com.example.fitnessappcs446team14.domain.viewModel.CreateExerciseViewModel
import com.example.fitnessappcs446team14.domain.viewModel.CreateTemplateViewModel
import com.example.fitnessappcs446team14.domain.viewModel.DetailsViewModel
import com.example.fitnessappcs446team14.domain.viewModel.HomeViewModel
import com.example.fitnessappcs446team14.domain.viewModel.FeedViewModel
import com.example.fitnessappcs446team14.domain.viewModel.KpiViewModel
import com.example.fitnessappcs446team14.ui.pages.home.HomeScreen
import com.example.fitnessappcs446team14.ui.pages.login.LoginScreen
import com.example.fitnessappcs446team14.domain.viewModel.LoginViewModel
import com.example.fitnessappcs446team14.domain.viewModel.ProfileViewModel
import com.example.fitnessappcs446team14.ui.pages.register.RegisterScreen
import com.example.fitnessappcs446team14.domain.viewModel.RegisterViewModel
import com.example.fitnessappcs446team14.domain.viewModel.TodayViewModel
import com.example.fitnessappcs446team14.domain.viewModel.TokenViewModel
import com.example.fitnessappcs446team14.domain.viewModel.WelcomeViewModel
import com.example.fitnessappcs446team14.domain.viewModel.ViewFriendsViewModel
import com.example.fitnessappcs446team14.domain.viewModel.ViewOthersWorkoutViewModel
import com.example.fitnessappcs446team14.domain.viewModel.ViewProfileViewModel
import com.example.fitnessappcs446team14.ui.pages.addFriends.AddFriendsScreen
import com.example.fitnessappcs446team14.ui.pages.addWorkout.AddWorkoutScreen
import com.example.fitnessappcs446team14.ui.pages.calendar.CalendarScreen
import com.example.fitnessappcs446team14.ui.pages.createExercise.CreateExerciseScreen
import com.example.fitnessappcs446team14.ui.pages.createTemplate.CreateTemplateScreen
import com.example.fitnessappcs446team14.ui.pages.details.DetailsScreen
import com.example.fitnessappcs446team14.ui.pages.feed.FeedScreen
import com.example.fitnessappcs446team14.ui.pages.kpis.KpiScreen
import com.example.fitnessappcs446team14.ui.pages.profile.ProfileScreen
import com.example.fitnessappcs446team14.ui.pages.today.TodayScreen
import com.example.fitnessappcs446team14.ui.pages.viewFriends.ViewFriendsScreen
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.ViewOthersWorkoutScreen
import com.example.fitnessappcs446team14.ui.pages.viewOthersWorkout.userActions.ViewOthersWorkoutUIState
import com.example.fitnessappcs446team14.ui.pages.viewProfile.ViewProfileScreen
import com.example.fitnessappcs446team14.ui.pages.welcome.WelcomeScreen

@Composable
fun AppNavigation(
    tokenViewModel: TokenViewModel
) {
    val navController = rememberNavController()
    val tokenValid by tokenViewModel.tokenValid.collectAsState()

    LaunchedEffect(tokenValid) {
        if (!tokenValid) {
            navController.navigate(Screen.Welcome.route) {
                popUpTo(Screen.Welcome.route) { inclusive = true }
            }
        }
    }
    NavHost(navController = navController, startDestination = Screen.Welcome.route) {
        composable(Screen.Welcome.route) {
            val welcomeViewModel: WelcomeViewModel = hiltViewModel()
            val welcomeUiState by welcomeViewModel.uiState.collectAsState()
            WelcomeScreen(
                uiState = welcomeUiState,
                navController = navController
            )
        }
        composable(Screen.Login.route) {
            val loginViewModel: LoginViewModel = hiltViewModel()
            val loginUiState by loginViewModel.uiState.collectAsState()
            LoginScreen(
                uiState = loginUiState,
                navController = navController,
                onLoginEvent = loginViewModel::onLoginEvent
            )
        }
        composable(Screen.Register.route) {
            val registerViewModel: RegisterViewModel = hiltViewModel()
            val registerUiState by registerViewModel.uiState.collectAsState()
            RegisterScreen(
                uiState = registerUiState,
                navController = navController,
                onRegisterEvent = registerViewModel::onRegisterEvent
            )
        }
        composable(Screen.Home.route) {
            val homeViewModel: HomeViewModel = hiltViewModel()
            val homeUiState by homeViewModel.uiState.collectAsState()
            HomeScreen(
                navController = navController,
                uiState = homeUiState,
                onEvent = homeViewModel::onHomeEvent
            )
        }
        composable(Screen.Profile.route) {
            val profileViewModel: ProfileViewModel = hiltViewModel()
            val profileUiState by profileViewModel.uiState.collectAsState()
            ProfileScreen(
                uiState = profileUiState,
                onSettingsEvent = profileViewModel::onProfileEvent,
                navController = navController
            )
        }
        composable(Screen.Calendar.route) {
            val calendarViewModel: CalendarViewModel = hiltViewModel()
            val calendarUiState by calendarViewModel.uiState.collectAsState()
            CalendarScreen(
                uiState = calendarUiState,
                navController = navController,
                onCalendarEvent = calendarViewModel::onCalendarEvent
            )
        }
        composable(Screen.AddWorkout.route) {
             val addWorkoutViewModel: AddWorkoutViewModel = hiltViewModel()
             val addWorkoutUiState by addWorkoutViewModel.uiState.collectAsState()
             AddWorkoutScreen(
                 uiState = addWorkoutUiState,
                 navController = navController,
                 onEvent = addWorkoutViewModel::onAddWorkoutEvent
             )
        }
        composable(Screen.Details.route) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getString("itemId") ?: "DefaultID"
            val detailsViewModel: DetailsViewModel = hiltViewModel()
            val detailsUiState by detailsViewModel.uiState.collectAsState()
            DetailsScreen (
                navController = navController,
                workoutId = itemId,
                uiState = detailsUiState,
                onEvent = detailsViewModel::onDetailsEvent
            )
        }
        composable(Screen.Today.route) {
            val todayViewModel: TodayViewModel = hiltViewModel()
            val todayUIState by todayViewModel.uiState.collectAsState()
            TodayScreen(
                todayUIState = todayUIState,
                navHostController = navController,
                onEvent = todayViewModel::onTodayEvent
            )
        }
        composable(Screen.Kpis.route) {
            val kpiViewModel: KpiViewModel = hiltViewModel()
            val kpiUiState by kpiViewModel.uiState.collectAsState()
            KpiScreen(
                navController = navController,
                onEvent = kpiViewModel::onKpiEvent,
                uiState = kpiUiState
            )
        }
        composable(Screen.Feed.route) {
            val feedViewModel: FeedViewModel = hiltViewModel()
            val feedUiState by feedViewModel.uiState.collectAsState()
            FeedScreen(
                uiState = feedUiState,
                navController = navController,
                onFeedEvent = feedViewModel::onFeedEvent
            )
        }
        composable(Screen.Friends.route) {
            val friendsViewModel: ViewFriendsViewModel = hiltViewModel()
            val friendsUiState by friendsViewModel.uiState.collectAsState()
            ViewFriendsScreen(
                uiState = friendsUiState,
                navController = navController,
                onEvent = friendsViewModel::onViewFriendsEvent
            )
        }
        composable(Screen.FriendRequests.route) {
            val friendRequestsViewModel: AddFriendsViewModel = hiltViewModel()
            val friendRequestsUiState by friendRequestsViewModel.uiState.collectAsState()
            AddFriendsScreen(
                uiState = friendRequestsUiState,
                navController = navController,
                onEvent = friendRequestsViewModel::onAddFriendsEvent
            )
        }

        composable(Screen.ViewProfile.route) { backStackEntry ->
            val uid = backStackEntry.arguments?.getString("uid") ?: "DefaultID"
            val viewProfileViewModel: ViewProfileViewModel = hiltViewModel()
            val viewProfileUiState by viewProfileViewModel.uiState.collectAsState()
            ViewProfileScreen(
                navController = navController,
                uid = uid,
                uiState = viewProfileUiState,
                onEvent = viewProfileViewModel::onViewProfileEvent
            )
        }
        composable(Screen.ViewOthersWorkout.route) { backStackEntry ->
            val uid = backStackEntry.arguments?.getString("uid") ?: "DefaultID"
            val viewOthersWorkoutViewModel: ViewOthersWorkoutViewModel = hiltViewModel()
            val viewOthersWorkoutUiState by viewOthersWorkoutViewModel.uiState.collectAsState()
            ViewOthersWorkoutScreen(
                navController = navController,
                uid = uid,
                uiState = viewOthersWorkoutUiState,
                onEvent = viewOthersWorkoutViewModel::onViewOthersWorkout
            )
        }
        composable(Screen.CreateTemplate.route) { backStackEntry ->
            val uid = backStackEntry.arguments?.getString("uid") ?: "DefaultID"
            val createTemplateViewModel: CreateTemplateViewModel = hiltViewModel()
            val createTemplateUiState by createTemplateViewModel.uiState.collectAsState()
            CreateTemplateScreen(
                navController = navController,
                templateId = uid,
                uiState = createTemplateUiState,
                onEvent = createTemplateViewModel::onCreateTemplateEvent
            )
        }
        composable(Screen.CreateExercise.route) { backStackEntry ->
            val uid = backStackEntry.arguments?.getString("uid") ?: "DefaultID"
            val createExerciseViewModel: CreateExerciseViewModel = hiltViewModel()
            val createExerciseUiState by createExerciseViewModel.uiState.collectAsState()
            CreateExerciseScreen(
                navController = navController,
                exerciseId = uid,
                uiState = createExerciseUiState,
                onEvent = createExerciseViewModel::onCreateExerciseEvent
            )
        }
    }
}