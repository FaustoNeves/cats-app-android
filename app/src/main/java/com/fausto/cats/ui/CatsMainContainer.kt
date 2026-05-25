package com.fausto.cats.ui

import android.net.Uri
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import com.fausto.authentication.route.AccountKey
import com.fausto.cats.deeplink.deepLinkPatterns
import com.fausto.cats.navigation.MainNavHost
import com.fausto.deeplink.DeepLinkMatcher
import com.fausto.deeplink.DeepLinkRequest
import com.fausto.deeplink.KeyDecoder
import com.fausto.deeplink.buildBackStack
import com.fausto.deeplink.navigateUp
import com.fausto.designsystem.components.BottomBarItem
import com.fausto.designsystem.components.BottomNavigationBar
import com.fausto.designsystem.components.CatsSnackbar
import com.fausto.route.CatalogKey
import com.fausto.texts.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatsMainContainer(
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
            route = AccountKey,
            isSelected = navBackStack.last() == AccountKey,
            onItemClick = {
                if (!navBackStack.contains(AccountKey)) navBackStack.add(AccountKey)
            })
    )
    val context = LocalContext.current
    val activity = LocalActivity.current
    Scaffold(topBar = {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primary,
                titleContentColor = MaterialTheme.colorScheme.primary,
            ),
            title = { stringResource(R.string.app_name) },
            navigationIcon = {
                /**
                 * Up button should never exit your app. Do not display it
                 * on the root Screen.
                 */
                if (navBackStack.last() != CatalogKey) {
                    IconButton(onClick = {
                        navBackStack.navigateUp(
                            activity!!, context
                        )
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = stringResource(R.string.back_button_content_description)
                        )
                    }
                }
            },
        )
    }, snackbarHost = {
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