package com.fausto.catalog.route

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.fausto.catalog.ui.BreedsScreen
import com.fausto.catalog.ui.viewmodel.BreedsViewModel
import kotlinx.serialization.Serializable

/**
 * This object acts like the identifier/reference for this the BreedsScreen
 * */
@Serializable
data object BreedsRoute

/**
 * Our navigation graph (located in our NavHost) expects NavGraphBuilder so here, we are doing as its asked
 * */
fun NavGraphBuilder.breedsScreen(
    modifier: Modifier,
    snackbarHostState: SnackbarHostState,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    bottomNavigationBarPadding: PaddingValues,
) {
    /**
     * Creating a screen of BreedsRoute type. That means, when BreedsRoute is asked, it will provide the content (which must be a
     * composable)
     * In this case, the content is BreedsRoute
     *
     * BreedsRoute maps directly to BreedsScreen
     * */
    composable<BreedsRoute>(content = {
        BreedsRouteContent(
            modifier = modifier,
            snackbarHostState = snackbarHostState,
            bottomNavigationBarPadding = bottomNavigationBarPadding,
            onBreedClick = { breedId: String, referenceImageId: String ->
                onBreedClick(breedId, referenceImageId)
        })
    })
}

@Composable
fun BreedsRouteContent(
    modifier: Modifier,
    onBreedClick: (breedId: String, referenceImageId: String) -> Unit,
    breedsViewModel: BreedsViewModel = hiltViewModel(),
    snackbarHostState: SnackbarHostState,
    bottomNavigationBarPadding: PaddingValues,
) {
    val breedsViewState by breedsViewModel.breedsViewState.observeAsState()
    breedsViewState?.let { screenState ->
        BreedsScreen(
            modifier = modifier,
            breedsViewState = screenState,
            onInitialState = breedsViewModel::getBreedsWithinCoroutines,
            onBreedClick = onBreedClick,
            onError = breedsViewModel::getBreeds,
            onSearch = breedsViewModel::getBreeds,
            userInput = breedsViewModel.userInput,
            updateUserInput = breedsViewModel::updateUserInput,
            snackbarHostState = snackbarHostState,
            bottomNavigationBarPadding = bottomNavigationBarPadding,
        )
    }
}