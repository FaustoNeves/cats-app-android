package com.fausto.route

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.fausto.ui.catalog.screen.CatalogScreen
import com.fausto.ui.catalog.viewmodel.CatalogViewModel
import kotlinx.serialization.Serializable

/**
 * This object acts like the identifier/reference for this the BreedsScreen
 * */
@Serializable
data object CatalogRoute

/**
 * Our navigation graph (located in our NavHost) expects NavGraphBuilder so here, we are doing as its asked
 * */
fun NavGraphBuilder.catalogScreen(
    modifier: Modifier,
    snackbarHostState: SnackbarHostState,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    bottomNavigationBarPadding: PaddingValues,
) {
    /**
     * Creating a screen of CatalogRoute type. That means, when CatalogRoute is asked, it will provide the content (which must be a
     * composable)
     * In this case, the content is CatalogRoute
     *
     * CatalogRoute maps directly to BreedsScreen
     * */
    composable<CatalogRoute>(content = {
        CatalogRouteContent(
            modifier = modifier,
            snackbarHostState = snackbarHostState,
            bottomNavigationBarPadding = bottomNavigationBarPadding,
            onBreedClick = { breedId: String, referenceImageId: String ->
                onBreedClick(breedId, referenceImageId)
        })
    })
}

@Composable
fun CatalogRouteContent(
    modifier: Modifier,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    breedsViewModel: CatalogViewModel = hiltViewModel(),
    snackbarHostState: SnackbarHostState,
    bottomNavigationBarPadding: PaddingValues,
) {
    val breedsViewState by breedsViewModel.breedsViewState.observeAsState()
    breedsViewState?.let { screenState ->
        CatalogScreen(
            modifier = modifier,
            breedsViewState = screenState,
            onInitialState = breedsViewModel::getBreedsWithinCoroutines,
            onBreedClick = onBreedClick,
            onError = breedsViewModel::getBreeds,
            onSearch = breedsViewModel::getBreeds,
            userInput = breedsViewModel.searchInput,
            updateUserInput = breedsViewModel::updateSearchInput,
            snackbarHostState = snackbarHostState,
            bottomNavigationBarPadding = bottomNavigationBarPadding,
        )
    }
}