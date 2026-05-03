package com.fausto.cats.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.fausto.authentication.route.AccountKey
import com.fausto.authentication.route.AccountRoute
import com.fausto.route.CatalogKey
import com.fausto.route.CatalogRoute
import com.fausto.route.DetailsKey
import com.fausto.route.DetailsRoute
import com.fausto.ui.details.viewmodel.DetailsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainNavHost(
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState,
    navBackStack: NavBackStack<NavKey>,
) {
    NavDisplay(
        modifier = modifier,
        backStack = navBackStack,
        onBack = { navBackStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<CatalogKey> {
                CatalogRoute(
                    modifier = Modifier,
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
                    creationCallback = { factory -> factory.create(detailsKey) })
                DetailsRoute(
                    modifier = Modifier,
                    breedDetailsViewModel = viewModel,
                    breedId = detailsKey.breedId,
                    referenceImageId = detailsKey.referenceImageId,
                    backButtonAction = {
                        navBackStack.removeLastOrNull()
                    })
            }
            entry<AccountKey> {
                AccountRoute()
            }
        },
    )
}