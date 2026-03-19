package com.fausto.cats.navigation

import androidx.compose.foundation.layout.PaddingValues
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
    bottomNavigationBarPadding: PaddingValues,
) {
    NavHost(
        modifier = modifier, navController = navController, startDestination = BreedsRoute
    ) {
        breedsScreen(modifier = modifier, snackbarHostState = snackbarHostState, bottomNavigationBarPadding = bottomNavigationBarPadding, onBreedClick = { breedId, referenceImageId ->
            navController.navigateToDetailsScreen(breedId, referenceImageId)
        })
        detailsScreen(modifier = modifier, bottomNavigationBarPadding = bottomNavigationBarPadding, backButtonAction = {
            navController.navigateUp()
        })
    }
}