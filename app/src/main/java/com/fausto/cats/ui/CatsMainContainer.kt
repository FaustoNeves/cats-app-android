package com.fausto.cats.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import com.fausto.authentication.route.AccountKey
import com.fausto.cats.deeplink.DeepLink
import com.fausto.cats.deeplink.DeepLinkParser
import com.fausto.cats.navigation.MainNavHost
import com.fausto.designsystem.components.BottomBarItem
import com.fausto.designsystem.components.BottomNavigationBar
import com.fausto.designsystem.components.CatsSnackbar
import com.fausto.route.CatalogKey

@Composable
fun CatsMainContainer(
    deepLink: String?,
    onDeepLinkConsumed: () -> Unit,
    navBackStack: NavBackStack<NavKey>,
    snackbarHostState: SnackbarHostState
) {
    deepLink?.let {
        HandleDeepLink(
            it, snackbarHostState, onConsumed = onDeepLinkConsumed
        )
    }

    val navigationBarAvailableDestinations = listOf(
        BottomBarItem(
            id = catalogId,
            label = catalogLabel,
            icon = Icons.Default.Home,
            route = CatalogKey,
            isSelected = navBackStack.last() == CatalogKey,
            onItemClick = {
                if (!navBackStack.contains(CatalogKey)) navBackStack.add(CatalogKey)
                else navBackStack.removeAll { navKey -> navKey != CatalogKey }
            }), BottomBarItem(
            id = accountId,
            label = accountLabel,
            icon = Icons.Default.Person,
            route = AccountKey,
            isSelected = navBackStack.last() == AccountKey,
            onItemClick = {
                if (!navBackStack.contains(AccountKey)) navBackStack.add(AccountKey)
            })
    )

    Scaffold(snackbarHost = {
        SnackbarHost(hostState = snackbarHostState) { data ->
            CatsSnackbar(snackbarData = data)
        }
    }, bottomBar = {
        if (navBackStack.last() == CatalogKey || navBackStack.last() == AccountKey) {
            BottomNavigationBar(
                availableRoutes = navigationBarAvailableDestinations,
            )
        }
    }, content = { paddingValues ->
        MainNavHost(
            modifier = Modifier.padding(paddingValues),
            snackbarHostState = snackbarHostState,
            navBackStack = navBackStack
        )
    })
}

val catalogId = "catalogId"
val catalogLabel = "Home"

val accountId = "accountId"
val accountLabel = "Account"

@Composable
fun HandleDeepLink(
    deepLink: String, snackbarHostState: SnackbarHostState, onConsumed: () -> Unit
) {
    val parsedDeepLink = DeepLinkParser.parse(deepLink)
//    "catsapp://auth/verification-success/token=$token"
//    "catsapp:auth/verification-expired"
//    "catsapp://auth/verification-invalid"
//    "catsapp://auth/verification-error"
    LaunchedEffect(parsedDeepLink) {
        when (parsedDeepLink) {
            is DeepLink.VerificationSuccess -> {
                /**
                 * Save access token
                 * */
                snackbarHostState.showSnackbar("Email verified!")
            }

            DeepLink.VerificationExpired -> {
                /**
                 * Expired, verify again
                 * */
                snackbarHostState.showSnackbar("Verification expired")
            }

            DeepLink.VerificationInvalid -> {
                /**
                 * Already verified
                 * */
                snackbarHostState.showSnackbar("Invalid link")
            }

            DeepLink.VerificationError -> {
                /**
                 * Server error
                 * */
                snackbarHostState.showSnackbar("Something went wrong")
            }

            is DeepLink.ResetPassword -> snackbarHostState.showSnackbar("Choose a new password")
            /**Opens screen to select and confirm new password*/
            null -> snackbarHostState.showSnackbar("Null")

        }
        onConsumed()
    }
}