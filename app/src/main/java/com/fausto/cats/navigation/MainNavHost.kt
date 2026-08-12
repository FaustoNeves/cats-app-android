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
import com.fausto.authentication.route.ChangeEmailRoute
import com.fausto.authentication.route.ChangePasswordRoute
import com.fausto.authentication.route.EditAccountRoute
import com.fausto.authentication.route.ForgotPasswordRoute
import com.fausto.authentication.route.LoginRoute
import com.fausto.authentication.route.RegisterRoute
import com.fausto.authentication.route.ResetPasswordRoute
import com.fausto.authentication.ui.account.viewmodel.AccountViewModel
import com.fausto.authentication.ui.changeemail.viewmodel.ChangeEmailViewModel
import com.fausto.authentication.ui.editaccount.viewmodel.EditAccountViewModel
import com.fausto.authentication.ui.login.viewmodel.LoginViewModel
import com.fausto.authentication.ui.resetpassword.viewmodel.ResetPasswordViewModel
import com.fausto.deeplink.AccountKey
import com.fausto.deeplink.CatalogKey
import com.fausto.deeplink.ChangeEmailKey
import com.fausto.deeplink.ChangePasswordKey
import com.fausto.deeplink.DetailsKey
import com.fausto.deeplink.EditAccountKey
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
    isAuthenticated: Boolean,
) {
    NavDisplay(
        modifier = modifier,
        backStack = navBackStack,
        onBack = { navBackStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider(builder = {
            entry<CatalogKey> {
                CatalogRoute(
                    onBreedClick = { breedId, referenceImageId ->
                        navBackStack.add(
                            DetailsKey(
                                breedId = breedId, referenceImageId = referenceImageId
                            )
                        )
                    },
                    snackbarHostState = snackbarHostState,
                )
            }
            entry<DetailsKey> { detailsKey ->
                val viewModel = hiltViewModel<DetailsViewModel, DetailsViewModel.Factory>(
                    creationCallback = { factory -> factory.create(detailsKey) })
                DetailsRoute(
                    breedDetailsViewModel = viewModel, onBackButtonAction = {
                        navBackStack.removeLastOrNull()
                    })
            }
            entry<AccountKey> { accountKey ->
                val viewModel = hiltViewModel<AccountViewModel, AccountViewModel.Factory> { vmf ->
                    vmf.create(accountKey)
                }
                AccountRoute(
                    accountViewModel = viewModel,
                    onEditAccount = { userEmail ->
                        navBackStack.add(EditAccountKey(userEmail = userEmail))
                    },
                    onBackButtonAction = {
                        onBackAction()
                    },
                    snackbarHostState = snackbarHostState
                )
            }
            entry<LoginKey> { loginKey ->
                val viewModel =
                    hiltViewModel<LoginViewModel, LoginViewModel.Factory>(creationCallback = { factory ->
                        factory.create(loginKey)
                    })
                LoginRoute(
                    loginViewModel = viewModel, onLoginSuccess = {
                        navBackStack.removeLastOrNull()
                        navBackStack.add(AccountKey())
                    }, onRegister = {
                        navBackStack.add(RegisterKey)
                    }, onForgotPassword = {
                        navBackStack.add(ForgotPasswordKey)
                    }, onBackButtonAction = {
                        onBackAction()
                    }, snackbarHostState = snackbarHostState
                )
            }
            entry<RegisterKey> {
                RegisterRoute(
                    onBackButtonAction = {
                        onBackAction()
                    })
            }
            entry<ForgotPasswordKey> {
                ForgotPasswordRoute(onBackButtonAction = { onBackAction() })
            }
            entry<ResetPasswordKey> { resetPasswordKey ->
                val viewModel =
                    hiltViewModel<ResetPasswordViewModel, ResetPasswordViewModel.Factory>(
                        creationCallback = { factory -> factory.create(resetPasswordKey) })
                ResetPasswordRoute(resetPasswordViewModel = viewModel, onResetPassword = {
                    navBackStack.removeLastOrNull()
                    if (!navBackStack.contains(LoginKey()))
                        navBackStack.add(LoginKey())
                }, onBackButtonAction = {
                    if (isAuthenticated) {
                        navBackStack.removeLastOrNull()
                        navBackStack.add(CatalogKey)
                        navBackStack.add(AccountKey())
                    } else onBackAction()
                })
            }
            entry<EditAccountKey> { editAccountKey ->
                val viewModel = hiltViewModel<EditAccountViewModel, EditAccountViewModel.Factory>(
                    creationCallback = { factory -> factory.create(editAccountKey) })
                EditAccountRoute(
                    editAccountViewModel = viewModel,
                    onBackButtonAction = { onBackAction() },
                    onChangeEmailAction = { userEmail -> navBackStack.add(ChangeEmailKey(userEmail)) },
                    onChangePasswordAction = { navBackStack.add(ChangePasswordKey) },
                )
            }
            entry<ChangeEmailKey> { changeEmailKey ->
                val viewModel = hiltViewModel<ChangeEmailViewModel, ChangeEmailViewModel.Factory>(
                    creationCallback = { factory -> factory.create(changeEmailKey) })
                ChangeEmailRoute(
                    changeEmailViewModel = viewModel, onBackButtonAction = { onBackAction() })
            }
            entry<ChangePasswordKey> {
                ChangePasswordRoute(onChangePassword = {
                    navBackStack.clear()
                    navBackStack.addAll(listOf(CatalogKey, AccountKey()))
                }, onBackButtonAction = { onBackAction() })
            }
        }),
    )
}