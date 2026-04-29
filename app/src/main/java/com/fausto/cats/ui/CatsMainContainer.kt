package com.fausto.cats.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fausto.authentication.route.LoginRoute
import com.fausto.cats.deeplink.DeepLink
import com.fausto.cats.deeplink.DeepLinkParser
import com.fausto.route.CatalogRoute
import com.fausto.cats.navigation.CatsNavHost
import com.fausto.designsystem.components.BottomBarItem
import com.fausto.designsystem.components.CatsBottomBar
import com.fausto.designsystem.components.CatsSnackbar
import com.fausto.authentication.route.AccountRoute

@Composable
fun CatsMainContainer(
    deepLink: String?, onDeepLinkConsumed: () -> Unit
) {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    deepLink?.let {
        HandleDeepLink(
            it, snackbarHostState, onConsumed = onDeepLinkConsumed
        )
    }

    val topLevelRoutes = setOf(
        CatalogRoute::class,
        LoginRoute::class,
        AccountRoute::class
    )

    val shouldShowBottomBar = currentDestination?.let { destination ->
        topLevelRoutes.any { route ->
            destination.hasRoute(route)
        }
    } == true

    val bottomNavigationEntries = listOf(
        BottomBarItem(
            id = HomeId, label = HomeLabel, icon = Icons.Default.Home, route = CatalogRoute
        ), BottomBarItem(
            id = AccountId, label = AccountLabel, icon = Icons.Default.Person, route = LoginRoute
        ), BottomBarItem(
            id = LoggedSessionId,
            label = LoggedSessionLabel,
            icon = Icons.Default.LocalBar,
            route = AccountRoute
        )
    )

    Scaffold(snackbarHost = {
        SnackbarHost(hostState = snackbarHostState) { data ->
            CatsSnackbar(snackbarData = data)
        }
    }, bottomBar = {
        if (shouldShowBottomBar) {
            CatsBottomBar(items = bottomNavigationEntries, isSelected = { item ->
                currentDestination.hasRoute(item.route::class)
            }, onItemClick = { item ->
                navController.navigate(item.route) {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            })
        }
    }, content = { paddingValues ->
        CatsNavHost(
            modifier = Modifier.padding(paddingValues),
            navController = navController,
            snackbarHostState = snackbarHostState,
        )
    })
}

@Composable
fun HandleDeepLink(
    deepLink: String, snackbarHostState: SnackbarHostState, onConsumed: () -> Unit
) {
    val parsedDeepLink = DeepLinkParser.parse(deepLink)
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
            null -> snackbarHostState.showSnackbar("Null")

        }
        onConsumed()
    }
}

const val HomeLabel = "Home"
const val HomeId = "home"
const val AccountLabel = "Account"
const val AccountId = "account"
const val LoggedSessionLabel = "Private"
const val LoggedSessionId = "private"