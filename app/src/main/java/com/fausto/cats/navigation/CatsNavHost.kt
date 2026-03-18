package com.fausto.cats.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.fausto.catalog.route.BreedsRoute
import com.fausto.catalog.route.breedsScreen
import com.fausto.details.route.detailsScreen
import com.fausto.details.route.navigateToDetailsScreen

@Composable
fun CatsNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    snackbarHostState: SnackbarHostState,
) {
    NavHost(
        modifier = modifier, navController = navController, startDestination = BreedsRoute
    ) {
        breedsScreen(modifier = modifier, snackbarHostState = snackbarHostState, onBreedClick = { breedId, referenceImageId ->
            navController.navigateToDetailsScreen(breedId, referenceImageId)
        })
        detailsScreen(modifier = modifier, backButtonAction = {
            navController.navigateUp()
        })

        /** Ongoing */
        composable("Profile") {
            Text("Profile Screen")
        }
    }
}