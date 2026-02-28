package com.fausto.cats.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.fausto.breeddetails.route.detailsScreen
import com.fausto.breeddetails.route.navigateToDetailsScreen
import com.fausto.breeds.route.BreedsRoute
import com.fausto.breeds.route.breedsScreen

/**
 * Here is just some small boilerplate code. The NavHostController take the actions (redirect to other screens or popping up)
 * and is also responsible for remembering and managing state of each screen
 * */

@Composable
fun CatsNavGraph(
    modifier: Modifier = Modifier, navController: NavHostController = rememberNavController()
) {
    /**
     * The NavHost is the container where the screens are being presented
     * */
    NavHost(
        modifier = modifier, navController = navController, startDestination = BreedsRoute
    ) {
        /**
         * Navigation graph consists of two routes
         * */
        breedsScreen(modifier = modifier, onBreedClick = { breedId, referenceImageId ->
            navController.navigateToDetailsScreen(breedId, referenceImageId)
        })
        detailsScreen(modifier = modifier, backButtonAction = {
            navController.navigateUp()
        })
    }
}