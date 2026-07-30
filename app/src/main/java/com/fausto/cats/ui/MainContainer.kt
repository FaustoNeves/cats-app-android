package com.fausto.cats.ui

import android.net.Uri
import android.util.Log
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.padding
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
import com.fausto.cats.navigation.MainNavHost
import com.fausto.cats.navigation.bottomBarItems
import com.fausto.cats.navigation.protectedKeys
import com.fausto.cats.navigation.topLevelDestinations
import com.fausto.cats.ui.viewmodel.viewstate.MainUIState
import com.fausto.deeplink.AccountKey
import com.fausto.deeplink.CatalogKey
import com.fausto.deeplink.DeepLinkMatcher
import com.fausto.deeplink.DeepLinkPatterns
import com.fausto.deeplink.DeepLinkRequest
import com.fausto.deeplink.KeyDecoder
import com.fausto.deeplink.LoginKey
import com.fausto.deeplink.buildBackStack
import com.fausto.deeplink.deepLinkPatterns
import com.fausto.deeplink.navigateUp
import com.fausto.designsystem.components.BottomNavigationBar
import com.fausto.designsystem.components.CatsSnackbar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContainer(
    uiState: MainUIState,
    deepLinkUri: Uri?,
    snackbarHostState: SnackbarHostState,
    isNewTask: Boolean,
) {
    Log.e("MainContainer", "deepLinkUri 1 ${deepLinkUri?.pathSegments.toString()}")
    val deepLinkNavKey = deepLinkUri?.let {
        val request = DeepLinkRequest(it)
        val match =
            uiState.isAuthenticated?.let { isAuthenticated -> DeepLinkPatterns(isAuthenticated) }
                ?.deepLinkPatterns()?.firstNotNullOfOrNull { pattern ->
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
    Log.e("MainContainer", "navBackstack 2 ${navBackStack.last()}")
    LaunchedEffect(deepLinkUri, uiState.isAuthenticated) {
        if (deepLinkUri != null) {
            navBackStack.clear()
            navBackStack.addAll(syntheticBackStack.toTypedArray())
        }
        uiState.isAuthenticated?.let { isUserAuthenticated ->
            if (isUserAuthenticated) {
                if (navBackStack.last().javaClass == LoginKey().javaClass) {
                    navBackStack.removeIf { navKey -> navKey.javaClass == LoginKey().javaClass }
                    navBackStack.add(AccountKey)
                    Log.e("MainContainer", "navBackstack isUserAuthenticated: ${navBackStack.last()}")
                }
            } else {
                if (protectedKeys.contains(navBackStack.last().javaClass)) {
                    navBackStack.clear()
                    navBackStack.addAll(listOf(CatalogKey, LoginKey()))
                    Log.e("MainContainer", "navBackstack !isUserAuthenticated: ${navBackStack.last()}")
                }
            }
        }
    }

    val context = LocalContext.current
    val activity = LocalActivity.current
    Scaffold(snackbarHost = {
        SnackbarHost(hostState = snackbarHostState) { data ->
            CatsSnackbar(snackbarData = data)
        }
    }, bottomBar = {
        topLevelDestinations.any { topLevelDestination -> topLevelDestination.javaClass == navBackStack.last().javaClass }
            .let { isTopLevelNavigation ->
                if (isTopLevelNavigation) uiState.isAuthenticated?.let {
                    BottomNavigationBar(
                        availableRoutes = bottomBarItems(
                            isAuthenticated = it, navBackStack = navBackStack
                        ),
                    )
                }
            }
    }, content = { paddingValues ->
        uiState.isAuthenticated?.let {
            MainNavHost(
                modifier = Modifier.padding(paddingValues),
                snackbarHostState = snackbarHostState,
                navBackStack = navBackStack,
                onBackAction = {
                    navBackStack.navigateUp(
                        activity!!, context
                    )
                },
                isAuthenticated = it,
            )
        }
    })
}