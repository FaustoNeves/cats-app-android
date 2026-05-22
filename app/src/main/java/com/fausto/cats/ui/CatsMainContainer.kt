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
import com.fausto.cats.deeplink.DeepLink
import com.fausto.cats.deeplink.DeepLinkParser
import com.fausto.cats.deeplink.deepLinkPatterns
import com.fausto.cats.navigation.MainNavHost
import com.fausto.deeplink.DeepLinkMatcher
import com.fausto.deeplink.DeepLinkRequest
import com.fausto.deeplink.KeyDecoder
import com.fausto.deeplink.buildBackStack
import com.fausto.designsystem.components.BottomBarItem
import com.fausto.designsystem.components.BottomNavigationBar
import com.fausto.designsystem.components.CatsSnackbar
import com.fausto.route.CatalogKey

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatsMainContainer(
    deepLinkUri: Uri?,
    onDeepLinkConsumed: () -> Unit,
    snackbarHostState: SnackbarHostState,
//    navBackStack: NavBackStack<NavKey>,
    isNewTask: Boolean,
) {
//    deepLink?.let {
//        HandleDeepLink(
//            it, snackbarHostState, onConsumed = onDeepLinkConsumed
//        )
//    }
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

//    if (!navBackStack.contains(deepLinkNavKey)) {
//        navBackStack.add(deepLinkNavKey)
//    }

//    val navBackStack: NavBackStack<NavKey> = rememberNavBackStack(deepLinkNavKey)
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
    Scaffold(
//        topBar = {
//            TopAppBar(
//                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = MaterialTheme.colorScheme.primary,
//                    titleContentColor = MaterialTheme.colorScheme.primary,
//                ),
//                title = { stringResource(R.string.app_name) },
//                navigationIcon = {
//                    /**
//                     * Up button should never exit your app. Do not display it
//                     * on the root Screen.
//                     */
//                    if (navBackStack.last() != CatalogKey) {
//                        IconButton(onClick = {
//                            navBackStack.navigateUp(
//                                activity!!, context
//                            )
//                        }) {
//                            Icon(
//                                imageVector = Icons.AutoMirrored.Default.ArrowBack,
//                                contentDescription = stringResource(R.string.back_button_content_description)
//                            )
//                        }
//                    }
//                },
//            )
//        },
        snackbarHost = {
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
//    "catsapp://auth/reset-password?token=abc123"
    LaunchedEffect(parsedDeepLink) {
        when (parsedDeepLink) {
            is DeepLink.VerificationSuccess -> {
                /**
                 * Save access token
                 * */
                snackbarHostState.showSnackbar("Email verified! ${parsedDeepLink.token}")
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

            is DeepLink.ResetPassword -> snackbarHostState.showSnackbar(parsedDeepLink.token)
            /**Opens screen to select and confirm new password*/
            null -> snackbarHostState.showSnackbar("Null")

        }
        onConsumed()
    }
}