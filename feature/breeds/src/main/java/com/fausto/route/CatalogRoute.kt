package com.fausto.route

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.fausto.texts.R
import com.fausto.ui.catalog.screen.CatalogScreen
import com.fausto.ui.catalog.viewmodel.CatalogViewModel
import com.fausto.ui.catalog.viewmodel.viewstate.CatalogUINotificationChannel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow

@Composable
fun CatalogRoute(
    modifier: Modifier = Modifier,
    catalogViewModel: CatalogViewModel = hiltViewModel(),
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    snackbarHostState: SnackbarHostState,
) {
    val catalogUIState by catalogViewModel.catalogUIState.observeAsState()
    val noBreedsFoundMessage = stringResource(R.string.catalog_no_breeds_found)
    LaunchedEffect(catalogUIState?.displayNoBreedsFoundNotification) {
        catalogUIState?.displayNoBreedsFoundNotification?.receiveAsFlow()?.collectLatest {
            when (it) {
                is CatalogUINotificationChannel.DisplayNoBreedsFoundNotification -> {
                    snackbarHostState.showSnackbar(
                        message = noBreedsFoundMessage,
                        withDismissAction = true,
                        duration = SnackbarDuration.Indefinite
                    )
                }
            }
        }
    }

    catalogUIState?.let { screenState ->
        CatalogScreen(
            modifier = modifier,
            uiState = screenState,
            onBreedClick = onBreedClick,
            onErrorRetryAction = { catalogViewModel.getBreeds() },
            onSearch = { catalogViewModel.getBreeds() },
            updateUserInput = { userInput -> catalogViewModel.updateSearchInput(userInput) },
        )
    }
}