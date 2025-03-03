package com.example.fitnessappcs446team14.ui.pages.register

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
import com.example.fitnessappcs446team14.ui.pages.register.userActions.RegisterEvent
import com.example.fitnessappcs446team14.ui.components.Logo
import com.example.fitnessappcs446team14.ui.components.PasswordTextField
import com.example.fitnessappcs446team14.ui.pages.register.userActions.RegisterUiState

@Composable
fun RegisterScreen(
    uiState: RegisterUiState,
    navController: NavHostController,
    onRegisterEvent: (RegisterEvent) -> Unit,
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
        val (logo, register) = createRefs()

        Logo(
            modifier = Modifier.constrainAs(logo) {
                top.linkTo(parent.top)
                bottom.linkTo(register.top, margin = 20.dp)
                absoluteLeft.linkTo(parent.absoluteLeft)
                absoluteRight.linkTo(parent.absoluteRight)
            },
            actionText = "Create Account",
            detailText = "Sign up to get started"
        )

        // Registration Form Section
        RegisterForm(
            modifier = Modifier.constrainAs(register) {
                bottom.linkTo(parent.bottom, margin = 20.dp)
                absoluteLeft.linkTo(parent.absoluteLeft)
                absoluteRight.linkTo(parent.absoluteRight)
            },
            uiState = uiState,
            onRegisterEvent = onRegisterEvent,
            navController = navController
        )

    }
}

@Composable
fun RegisterForm(
    modifier: Modifier,
    uiState: RegisterUiState,
    onRegisterEvent: (RegisterEvent) -> Unit,
    navController: NavHostController
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            shape = RoundedCornerShape(50),
            value = uiState.name,
            onValueChange = { onRegisterEvent(RegisterEvent.ChangeName(it)) },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
        )

        OutlinedTextField(
            shape = RoundedCornerShape(50),
            value = uiState.email,
            onValueChange = { onRegisterEvent(RegisterEvent.ChangeEmail(it)) },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
        )

        PasswordTextField(
            value = uiState.password.toString(),
            onValueChange = { onRegisterEvent(
                RegisterEvent.ChangePassword(Password(it.toCharArray()))
            ) },
            label = "Password"
        )

        PasswordTextField(
            value = uiState.confirmPassword.toString(),
            onValueChange = { onRegisterEvent(
                RegisterEvent.ChangeConfirmPassword(Password(it.toCharArray()))
            ) },
            label = "Confirm Password"
        )

        Button(
            onClick = {
                onRegisterEvent(RegisterEvent.Register)
            },
            enabled = uiState.isRegisterEnabled,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(top = 8.dp)
        ) {
            Text(text = "Sign Up", fontSize = 18.sp)
        }

        if (uiState.errorMessage.isNotEmpty()) {
            Text(text = uiState.errorMessage, color = MaterialTheme.colorScheme.error)
        }

        TextButton(onClick = { navController.navigate("login") }) {
            Text(text = "Already have an account? Log in here", fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DefaultPreview() {
    val previewState = RegisterUiState()

    RegisterScreen(
        uiState = previewState,
        onRegisterEvent = {},
        navController = NavHostController(LocalContext.current)
    )
}