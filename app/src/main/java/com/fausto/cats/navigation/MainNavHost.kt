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
import com.fausto.authentication.route.ForgotPasswordKey
import com.fausto.authentication.route.ForgotPasswordRoute
import com.fausto.authentication.route.LoginKey
import com.fausto.authentication.route.LoginRoute
import com.fausto.authentication.route.RegisterKey
import com.fausto.authentication.route.RegisterRoute
import com.fausto.authentication.route.ResetPasswordKey
import com.fausto.authentication.route.ResetPasswordRoute
import com.fausto.authentication.ui.resetpassword.viewmodel.ResetPasswordViewModel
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
                AccountRoute(
                    /** Redirecting test, remove this later
                     * Suppose you are in a section that requires authentication to perform an action (favorite cats image, for example)
                     * Then, you just pass the onLogin function and, after the account is created, user can be redirected and continue with its previous action
                     * */
                    onLogin = {
                        navBackStack.add(LoginKey)
                    })
            }
            entry<LoginKey> {
                LoginRoute(onLoginSuccess = { navBackStack.removeLastOrNull() }, onRegister = {
                    navBackStack.add(RegisterKey)
                }, onForgotPassword = {
                    navBackStack.add(ForgotPasswordKey)
                }, backButtonAction = { navBackStack.removeLastOrNull() })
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
                 * Its up button should return to the a screen within the app
                 * Back button action should return to the previous activity/task
                 * */
                ResetPasswordRoute(resetPasswordViewModel = viewModel)
            }
        },
    )
}