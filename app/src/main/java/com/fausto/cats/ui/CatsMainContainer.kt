package com.fausto.cats.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fausto.authentication.route.RegisterRoute
import com.fausto.route.CatalogRoute
import com.fausto.cats.navigation.CatsNavHost
import com.fausto.designsystem.components.BottomBarItem
import com.fausto.designsystem.components.CatsBottomBar
import com.fausto.designsystem.components.CatsSnackbar

@Composable
fun CatsMainContainer() {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val topLevelRoutes = setOf(
        CatalogRoute::class,
        RegisterRoute::class,
    )

    val shouldShowBottomBar = currentDestination?.let { destination ->
        topLevelRoutes.any { route ->
            destination.hasRoute(route)
        }
    } == true

    val bottomNavigationEntries = listOf(
        BottomBarItem(
            id = HomeId,
            label = HomeLabel,
            icon = Icons.Default.Home,
            route = CatalogRoute
        ),
        BottomBarItem(
            id = RegisterId,
            label = RegisterLabel,
            icon = Icons.Default.Person,
            route = RegisterRoute
        )
    )

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                CatsSnackbar(snackbarData = data)
            }
        },
        bottomBar = {
            if (shouldShowBottomBar) {
                CatsBottomBar(
                    items = bottomNavigationEntries,
                    isSelected = { item ->
                        currentDestination?.hasRoute(item.route::class) == true
                    },
                    onItemClick = { item ->
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        CatsNavHost(
            modifier = Modifier,
            bottomNavigationBarPadding = paddingValues,
            navController = navController,
            snackbarHostState = snackbarHostState,
        )
    }
}

const val HomeLabel = "Home"
const val HomeId = "home"
const val RegisterLabel = "Register"
const val RegisterId = "register"