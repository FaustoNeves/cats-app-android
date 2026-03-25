package com.fausto.authentication.route

import androidx.compose.runtime.Composable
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
    modifier: Modifier,
    registerViewModel: RegisterViewModel = hiltViewModel()
) {
    RegisterScreen(modifier = modifier, registerUserAction = )
}