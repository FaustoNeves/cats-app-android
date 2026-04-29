package com.fausto.cats.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.fausto.route.CatalogKey
import com.fausto.route.DetailsKey
import com.fausto.route.catalogScreenRoute
import com.fausto.route.detailsScreenRoute
import com.fausto.ui.details.viewmodel.DetailsViewModel

@Composable
fun CatsNavHost(
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState,
) {
    val navBackStack = rememberNavBackStack(CatalogKey)
    NavDisplay(
        modifier = modifier,
        backStack = navBackStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<CatalogKey> {
                catalogScreenRoute(
                    modifier = modifier,
                    snackbarHostState = snackbarHostState,
                    onBreedClick = { breedId, referenceImageId ->
                        navBackStack.add(
                            DetailsKey(
                                breedId = breedId, referenceImageId = referenceImageId
                            )
                        )
                    },
                )
            }
            entry<DetailsKey> { detailsKey ->
                val viewModel = hiltViewModel<DetailsViewModel, DetailsViewModel.Factory>(
                    creationCallback = { factory -> factory.create(detailsKey) }
                )
                detailsScreenRoute(
                    modifier = Modifier,
                    breedDetailsViewModel = viewModel,
                    breedId = detailsKey.breedId,
                    referenceImageId = detailsKey.referenceImageId,
                    backButtonAction = {
                        navBackStack.removeLastOrNull()
                    })
            }
        },
    )
}