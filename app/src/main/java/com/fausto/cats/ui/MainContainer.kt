package com.fausto.cats.ui

import android.net.Uri
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import com.fausto.authentication.route.AccountKey
import com.fausto.authentication.route.LoginKey
import com.fausto.cats.deeplink.deepLinkPatterns
import com.fausto.cats.navigation.MainNavHost
import com.fausto.cats.ui.viewmodel.viewstate.MainUIState
import com.fausto.deeplink.DeepLinkMatcher
import com.fausto.deeplink.DeepLinkRequest
import com.fausto.deeplink.KeyDecoder
import com.fausto.deeplink.buildBackStack
import com.fausto.deeplink.navigateUp
import com.fausto.designsystem.components.BottomBarItem
import com.fausto.designsystem.components.BottomNavigationBar
import com.fausto.designsystem.components.CatsSnackbar
import com.fausto.route.CatalogKey

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContainer(
    uiState: MainUIState,
    deepLinkUri: Uri?,
    snackbarHostState: SnackbarHostState,
    isNewTask: Boolean,
) {
    val deepLinkNavKey = deepLinkUri?.let {
        val request = DeepLinkRequest(it)
        val match = deepLinkPatterns.firstNotNullOfOrNull { pattern ->
            DeepLinkMatcher(request, pattern).match()
        }
        match?.let {
            KeyDecoder(match.args).decodeSerializableValue(match.serializer)
        }
    } ?: CatalogKey

    val syntheticBackStack = buildBackStack(
        startKey = deepLinkNavKey, buildFullPath = isNewTask
    )

    val navBackStack: NavBackStack<NavKey> =
        rememberNavBackStack(*(syntheticBackStack.toTypedArray()))

    LaunchedEffect(deepLinkUri) {
        if (deepLinkUri != null) {
            navBackStack.clear()
            navBackStack.addAll(syntheticBackStack.toTypedArray())
        }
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
            route = if (uiState.isAuthenticated) AccountKey else LoginKey,
            isSelected = if (uiState.isAuthenticated) navBackStack.last() == AccountKey else navBackStack.last() == LoginKey,
            onItemClick = {
                if (uiState.isAuthenticated) {
                    if (!navBackStack.contains(AccountKey)) navBackStack.add(
                        AccountKey
                    )
                } else if (!navBackStack.contains(LoginKey)) navBackStack.add(LoginKey)
            })
    )
    val context = LocalContext.current
    val activity = LocalActivity.current
    Scaffold(snackbarHost = {
        SnackbarHost(hostState = snackbarHostState) { data ->
            CatsSnackbar(snackbarData = data)
        }
    }, bottomBar = {
        if (navBackStack.last() == CatalogKey || navBackStack.last() == AccountKey || navBackStack.last() == LoginKey) {
            BottomNavigationBar(
                availableRoutes = navigationBarAvailableDestinations,
            )
        }
    }, content = { paddingValues ->
        MainNavHost(
            modifier = Modifier.padding(paddingValues),
            snackbarHostState = snackbarHostState,
            navBackStack = navBackStack,
            onBackAction = {
                navBackStack.navigateUp(
                    activity!!, context
                )
            })
    })
}

val catalogId = "catalogId"
val catalogLabel = "Home"

val accountId = "accountId"
val accountLabel = "Account"