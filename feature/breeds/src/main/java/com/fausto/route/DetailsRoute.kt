package com.fausto.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import androidx.navigation3.runtime.NavKey
import com.fausto.ui.details.screen.DetailsScreen
import com.fausto.ui.details.viewmodel.DetailsViewModel
import kotlinx.serialization.Serializable

@Serializable
data class DetailsKey(val breedId: String, val referenceImageId: String) : NavKey

@Composable
fun detailsScreenRoute(
    modifier: Modifier,
    breedDetailsViewModel: DetailsViewModel,
    backButtonAction: () -> Unit,
    breedId: String,
    referenceImageId: String
) {
    DetailsRouteContent(
        modifier = modifier,
        breedDetailsViewModel = breedDetailsViewModel,
        breedId = breedId,
        referenceImageId = referenceImageId,
        backButtonAction = backButtonAction,
    )
}


@Serializable
data class DetailsRoute(val breedId: String, val referenceImageId: String)

fun NavController.navigateToDetailsScreen(breedId: String, referenceImageId: String) {
    navigate(route = DetailsRoute(breedId = breedId, referenceImageId = referenceImageId))
}

//fun NavGraphBuilder.detailsScreen(
//    modifier: Modifier,
//    backButtonAction: () -> Unit,
//) {
//    composable<DetailsRoute>(content = { backStackEntry ->
//        val detailsRoute = backStackEntry.toRoute<DetailsRoute>()
//        DetailsRouteContent(
//            modifier = modifier,
//            breedId = detailsRoute.breedId,
//            referenceImageId = detailsRoute.referenceImageId,
//            backButtonAction = backButtonAction,
//        )
//    })
//}

@Composable
fun DetailsRouteContent(
    modifier: Modifier,
    breedDetailsViewModel: DetailsViewModel,
    breedId: String,
    referenceImageId: String,
    backButtonAction: () -> Unit,
) {
    val detailsUIState by breedDetailsViewModel.detailsUIState.observeAsState()
    detailsUIState?.let { screenState ->
        DetailsScreen(
            modifier = modifier,
            uiState = screenState,
            onErrorRetryAction = {
                breedDetailsViewModel.getBreedDetail(
                    referenceImageId, breedId
                )
            },
            backButtonAction = {
                breedDetailsViewModel.setStateToDismissed()
                backButtonAction()
            },
        )
    }
}