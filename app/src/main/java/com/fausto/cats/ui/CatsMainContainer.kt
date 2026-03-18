package com.fausto.cats.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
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
import com.fausto.catalog.route.BreedsRoute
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

    val items = listOf(
        BottomBarItem(
            id = "home",
            label = "Home",
            icon = Icons.Default.Home,
            route = BreedsRoute
        ),
    )

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                CatsSnackbar(snackbarData = data)
            }
        },
        bottomBar = {
            CatsBottomBar(
                items = items,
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
    ) { paddingValues ->
        CatsNavHost(
            modifier = Modifier.padding(paddingValues),
            navController = navController,
            snackbarHostState = snackbarHostState,
        )
    }
}