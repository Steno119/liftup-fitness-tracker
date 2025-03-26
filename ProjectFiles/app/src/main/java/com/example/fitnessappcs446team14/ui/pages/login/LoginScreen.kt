package com.example.fitnessappcs446team14.ui.pages.login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.types.Password
import com.example.fitnessappcs446team14.ui.pages.login.userActions.LoginEvent
import com.example.fitnessappcs446team14.ui.components.Logo
import com.example.fitnessappcs446team14.ui.components.PasswordTextField
import com.example.fitnessappcs446team14.ui.pages.login.userActions.LoginUiState

@Composable
fun LoginScreen(
    uiState: LoginUiState,
    onLoginEvent: (LoginEvent) -> Unit,
    navController: NavHostController,
) {
    if (uiState.success) {
        navController.navigate("home") {
            popUpTo("login") { inclusive = true }
        }
    }

    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        val (logo, login) = createRefs()

        // Top Logo Section
        Logo(
            modifier = Modifier.constrainAs(logo) {
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
                absoluteLeft.linkTo(parent.absoluteLeft)
                absoluteRight.linkTo(parent.absoluteRight)
                verticalBias = 0.3f
            }
        )

        // Login Form Section
        LoginForm(
            modifier = Modifier.constrainAs(login) {
                bottom.linkTo(parent.bottom, margin = 20.dp)
                absoluteLeft.linkTo(parent.absoluteLeft)
                absoluteRight.linkTo(parent.absoluteRight)
            },
            uiState = uiState,
            onLoginEvent = onLoginEvent,
            navController = navController
        )

    }
}

@Composable
fun LoginForm(
    modifier: Modifier,
    uiState: LoginUiState,
    onLoginEvent: (LoginEvent) -> Unit,
    navController: NavHostController
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            shape = RoundedCornerShape(50),
            value = uiState.email,
            onValueChange = {
                onLoginEvent(LoginEvent.ChangeEmail(it))
            },
            label = { Text("Email or Username") },
        )

        PasswordTextField(
            value = uiState.password.toString(),
            onValueChange = { onLoginEvent(
                LoginEvent.ChangePassword(Password(it.toCharArray()))
            ) },
            label = "Password"
        )

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(top = 8.dp),
            onClick = {
                onLoginEvent(LoginEvent.ClickLogin)
            },
            enabled = uiState.isLoginEnabled,
        ) {
            Text(text = "Log In", fontSize = 18.sp)
        }

        if (uiState.errorMessage.isNotEmpty()) {
            Text(text = uiState.errorMessage, color = MaterialTheme.colorScheme.error)
        }

        TextButton(onClick = { navController.navigate("register") }) {
            Text(text = "Don't have an account? Sign up here", fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DefaultPreview() {
    val previewState = LoginUiState()

    LoginScreen(
        uiState = previewState,
        onLoginEvent = {},
        navController = NavHostController(LocalContext.current)
    )
}
