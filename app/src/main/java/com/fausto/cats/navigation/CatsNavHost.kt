package com.fausto.cats.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.fausto.authentication.route.loginScreen
import com.fausto.authentication.route.navigateToRegisterScreen
import com.fausto.authentication.route.registerScreen
import com.fausto.route.CatalogRoute
import com.fausto.route.catalogScreen
import com.fausto.route.detailsScreen
import com.fausto.route.navigateToDetailsScreen

@Composable
fun CatsNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    snackbarHostState: SnackbarHostState,
    bottomNavigationBarPadding: PaddingValues,
) {
    NavHost(
        modifier = modifier, navController = navController, startDestination = CatalogRoute
    ) {
        catalogScreen(
            modifier = modifier,
            snackbarHostState = snackbarHostState,
            bottomNavigationBarPadding = bottomNavigationBarPadding,
            onBreedClick = { breedId, referenceImageId ->
                navController.navigateToDetailsScreen(breedId, referenceImageId)
            })
        detailsScreen(modifier = modifier, backButtonAction = {
            navController.navigateUp()
        })
        loginScreen(modifier = modifier, onRegister = { navController.navigateToRegisterScreen() })
        registerScreen(modifier = modifier)
    }
}