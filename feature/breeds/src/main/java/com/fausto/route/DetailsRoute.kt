package com.fausto.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import com.fausto.ui.details.screen.DetailsScreen
import com.fausto.ui.details.viewmodel.DetailsViewModel
import kotlinx.serialization.Serializable

@Serializable
data class DetailsKey(val breedId: String, val referenceImageId: String) : NavKey

@Composable
fun DetailsRoute(
    modifier: Modifier = Modifier,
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