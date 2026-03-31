package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.fausto.authentication.ui.register.screen.RegisterScreen
import com.fausto.authentication.ui.register.viewmodel.RegisterViewModel
import kotlinx.serialization.Serializable

@Serializable
data object RegisterRoute

fun NavGraphBuilder.registerScreen(modifier: Modifier) {
    composable<RegisterRoute>(content = {
        RegisterRouteContent(modifier = modifier)
    })
}

@Composable
fun RegisterRouteContent(
    modifier: Modifier, registerViewModel: RegisterViewModel = hiltViewModel()
) {
    val registerViewState by registerViewModel.registerViewState.collectAsState()
    val formState by registerViewModel.formState.collectAsState()
    RegisterScreen(
        modifier = modifier,
        registerViewState = registerViewState,
        formState = formState,
        onConfirmRegister = registerViewModel::register,
        emailInput = registerViewModel.emailInput,
        updateEmailInput = registerViewModel::updateEmailInput,
        passwordInput = registerViewModel.passwordInput,
        updatePasswordInput = registerViewModel::updatePasswordInput,
        passwordVisible = registerViewModel.passwordVisible,
        togglePasswordVisibility = registerViewModel::togglePasswordVisibility
    )
}