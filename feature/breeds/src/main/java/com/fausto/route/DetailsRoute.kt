package com.fausto.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import com.fausto.ui.details.screen.DetailsScreen
import com.fausto.ui.details.viewmodel.DetailsViewModel

@Composable
fun DetailsRoute(
    modifier: Modifier = Modifier,
    breedDetailsViewModel: DetailsViewModel,
    backButtonAction: () -> Unit,
) {
    val detailsUIState by breedDetailsViewModel.detailsUIState.observeAsState()
    detailsUIState?.let { screenState ->
        DetailsScreen(
            modifier = modifier,
            uiState = screenState,
            onErrorRetryAction = {
                breedDetailsViewModel.getBreedDetail()
            },
            backButtonAction = {
                breedDetailsViewModel.setStateToDismissed()
                backButtonAction()
            },
        )
    }
}