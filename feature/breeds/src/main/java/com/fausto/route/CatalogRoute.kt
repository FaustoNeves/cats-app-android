package com.fausto.route

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.NavKey
import com.fausto.ui.catalog.screen.CatalogScreen
import com.fausto.ui.catalog.viewmodel.CatalogViewModel
import kotlinx.serialization.Serializable

@Serializable
data object CatalogKey : NavKey

@Composable
fun CatalogRoute(
    modifier: Modifier = Modifier,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    catalogViewModel: CatalogViewModel = hiltViewModel(),
    snackbarHostState: SnackbarHostState,
) {
    val catalogUIState by catalogViewModel.catalogUIState.observeAsState()
    catalogUIState?.let { screenState ->
        CatalogScreen(
            modifier = modifier,
            uiState = screenState,
            onBreedClick = onBreedClick,
            onErrorRetryAction = { catalogViewModel.getBreeds() },
            onSearch = { catalogViewModel.getBreeds() },
            updateUserInput = { userInput -> catalogViewModel.updateSearchInput(userInput) },
            snackbarHostState = snackbarHostState,
            notifyEmptyResults = { catalogViewModel.clearStateForNoResults() },
        )
    }
}