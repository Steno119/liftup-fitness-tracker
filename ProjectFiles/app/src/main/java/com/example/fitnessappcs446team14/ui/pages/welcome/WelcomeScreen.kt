package com.example.fitnessappcs446team14.ui.pages.welcome

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.navigation.Screen
import com.example.fitnessappcs446team14.ui.components.Logo
import com.example.fitnessappcs446team14.ui.pages.welcome.userActions.WelcomeUIState

@Composable
fun WelcomeScreen(
    uiState: WelcomeUIState,
    navController: NavHostController
) {
    if (uiState.authenticated) {
        navController.navigate(Screen.Home.route) {
            popUpTo(Screen.Welcome.route) { inclusive = true }
        }
    }

    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        val (logo, start) = createRefs()

        Logo(
            modifier = Modifier.constrainAs(logo) {
                top.linkTo(parent.top)
                bottom.linkTo(start.top, margin = 20.dp)
                absoluteLeft.linkTo(parent.absoluteLeft)
                absoluteRight.linkTo(parent.absoluteRight)
            },
            actionText = "Welcome",
            detailText = "Create an account or log in to get started"
        )

        Column(
            modifier = Modifier.fillMaxWidth()
                .constrainAs(start) {
                    bottom.linkTo(parent.bottom, margin = 20.dp)
                    absoluteLeft.linkTo(parent.absoluteLeft)
                    absoluteRight.linkTo(parent.absoluteRight)
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Button(
                onClick = { navController.navigate("register") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
            ) {
                Text(text = "Get Started", fontSize = 18.sp)
            }

            TextButton(onClick = { navController.navigate("login") }) {
                Text(text = "Or Log In Here", fontSize = 16.sp)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DefaultPreview() {
    val previewState = WelcomeUIState()
    WelcomeScreen(
        uiState = previewState,
        navController = NavHostController(LocalContext.current)
    )
}