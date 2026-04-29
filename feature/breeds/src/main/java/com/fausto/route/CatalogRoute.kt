package com.fausto.route

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation3.runtime.NavKey
import com.fausto.ui.catalog.screen.CatalogScreen
import com.fausto.ui.catalog.viewmodel.CatalogViewModel
import kotlinx.serialization.Serializable

@Serializable
data object CatalogKey : NavKey

@Composable
fun catalogScreenRoute(
    modifier: Modifier,
    snackbarHostState: SnackbarHostState,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
) {
    CatalogRouteContent(
        modifier = modifier,
        snackbarHostState = snackbarHostState,
        onBreedClick = { breedId: String, referenceImageId: String ->
            onBreedClick(breedId, referenceImageId)
        })
}

@Serializable
data object CatalogRoute

fun NavGraphBuilder.catalogScreen(
    modifier: Modifier,
    snackbarHostState: SnackbarHostState,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
) {
    composable<CatalogRoute>(content = {
        CatalogRouteContent(
            modifier = modifier,
            snackbarHostState = snackbarHostState,
            onBreedClick = { breedId: String, referenceImageId: String ->
                onBreedClick(breedId, referenceImageId)
            })
    })
}

@Composable
fun CatalogRouteContent(
    modifier: Modifier,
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