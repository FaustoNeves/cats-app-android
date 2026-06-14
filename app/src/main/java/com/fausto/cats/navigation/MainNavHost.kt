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
import com.fausto.authentication.route.AccountRoute
import com.fausto.authentication.route.ForgotPasswordRoute
import com.fausto.authentication.route.LoginRoute
import com.fausto.authentication.route.RegisterRoute
import com.fausto.authentication.route.ResetPasswordRoute
import com.fausto.authentication.ui.resetpassword.viewmodel.ResetPasswordViewModel
import com.fausto.deeplink.AccountKey
import com.fausto.deeplink.CatalogKey
import com.fausto.deeplink.DetailsKey
import com.fausto.deeplink.ForgotPasswordKey
import com.fausto.deeplink.LoginKey
import com.fausto.deeplink.RegisterKey
import com.fausto.deeplink.ResetPasswordKey
import com.fausto.route.CatalogRoute
import com.fausto.route.DetailsRoute
import com.fausto.ui.details.viewmodel.DetailsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainNavHost(
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState,
    navBackStack: NavBackStack<NavKey>,
    onBackAction: () -> Unit,
    isAuthenticated: Boolean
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
                    breedDetailsViewModel = viewModel, backButtonAction = {
                        navBackStack.removeLastOrNull()
                    })
            }
            entry<AccountKey> {
                AccountRoute(onLogin = {
                    navBackStack.removeLastOrNull()
                    navBackStack.add(LoginKey)
                }, backButtonAction = { navBackStack.removeLastOrNull() })
            }
            entry<LoginKey> {
                LoginRoute(onLoginSuccess = { navBackStack.removeLastOrNull() }, onRegister = {
                    navBackStack.add(RegisterKey)
                }, onForgotPassword = {
                    navBackStack.add(ForgotPasswordKey)
                }, backButtonAction = {
                    onBackAction()
                })
            }
            entry<RegisterKey> {
                RegisterRoute(
                    backButtonAction = {
                        navBackStack.removeLastOrNull()
                    })
            }
            entry<ForgotPasswordKey> {
                ForgotPasswordRoute(onBackAction = { navBackStack.removeLastOrNull() })
            }
            entry<ResetPasswordKey> { resetPasswordKey ->
                val viewModel =
                    hiltViewModel<ResetPasswordViewModel, ResetPasswordViewModel.Factory>(
                        creationCallback = { factory -> factory.create(resetPasswordKey) })
                /**
                 * This screen is accessible only through a deep link
                 * Its up button should return to the screen within the app
                 * Back button action should return to the previous activity/task
                 * */
                ResetPasswordRoute(
                    resetPasswordViewModel = viewModel, onBackAction = {
                        if (isAuthenticated) {
                            navBackStack.removeLastOrNull()
                            navBackStack.add(CatalogKey)
                            navBackStack.add(AccountKey)
                        } else onBackAction()
                    })
            }
        },
    )
}