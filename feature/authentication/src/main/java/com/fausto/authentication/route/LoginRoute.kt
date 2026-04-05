package com.fausto.authentication.route

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.fausto.authentication.ui.login.screen.LoginScreen
import com.fausto.authentication.ui.login.viewmodel.LoginViewModel
import kotlinx.serialization.Serializable

@Serializable
data object LoginRoute

fun NavGraphBuilder.loginScreen(modifier: Modifier) {
    composable<LoginRoute> {
        LoginContent(modifier)
    }
}

@Composable
fun LoginContent(modifier: Modifier) {
    val loginViewModel: LoginViewModel = hiltViewModel()
    LoginScreen(modifier)
}