package com.fausto.route

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.fausto.ui.details.screen.DetailsScreen
import com.fausto.ui.details.viewmodel.DetailsViewModel
import kotlinx.serialization.Serializable

@Serializable
data class DetailsRoute(val breedId: String, val referenceImageId: String)

fun NavController.navigateToDetailsScreen(breedId: String, referenceImageId: String) {
    navigate(route = DetailsRoute(breedId = breedId, referenceImageId = referenceImageId))
}

fun NavGraphBuilder.detailsScreen(
    modifier: Modifier,
    backButtonAction: () -> Unit,
    bottomNavigationBarPadding: PaddingValues
) {
    composable<DetailsRoute>(content = { backStackEntry ->
        val detailsRoute = backStackEntry.toRoute<DetailsRoute>()
        DetailsRouteContent(
            modifier = modifier,
            breedId = detailsRoute.breedId,
            referenceImageId = detailsRoute.referenceImageId,
            backButtonAction = backButtonAction,
            bottomNavigationBarPadding = bottomNavigationBarPadding,
        )
    })
}

@Composable
fun DetailsRouteContent(
    modifier: Modifier,
    breedId: String,
    referenceImageId: String,
    backButtonAction: () -> Unit,
    breedDetailsViewModel: DetailsViewModel = hiltViewModel(),
    bottomNavigationBarPadding: PaddingValues
) {
    val breedDetailViewState by breedDetailsViewModel.breedDetailViewState.observeAsState()
    breedDetailViewState?.let { screenState ->
        DetailsScreen(
            modifier = modifier,
            breedDetailViewState = screenState,
            getBreedDetail = { breedDetailsViewModel.getBreedDetail(referenceImageId, breedId) },
            backButtonAction = {
                breedDetailsViewModel.setStateToDismissed()
                backButtonAction.invoke()
            },
            bottomNavigationBarPadding = bottomNavigationBarPadding
        )
    }
}