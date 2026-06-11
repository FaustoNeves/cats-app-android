package com.fausto.cats.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.fausto.authentication.route.AccountKey
import com.fausto.authentication.route.LoginKey
import com.fausto.designsystem.components.BottomBarItem
import com.fausto.route.CatalogKey

internal val topLevelDestinations = listOf(
    CatalogKey, AccountKey, LoginKey
)

internal fun bottomBarItems(
    isAuthenticated: Boolean = false, navBackStack: NavBackStack<NavKey>
): List<BottomBarItem> = listOf(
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
        route = if (isAuthenticated) AccountKey else LoginKey,
        isSelected = if (isAuthenticated) navBackStack.last() == AccountKey else navBackStack.last() == LoginKey,
        onItemClick = {
            if (isAuthenticated) {
                if (!navBackStack.contains(AccountKey)) navBackStack.add(
                    AccountKey
                )
            } else if (!navBackStack.contains(LoginKey)) navBackStack.add(LoginKey)
        })
)

val catalogId = "catalogId"
val catalogLabel = "Home"

val accountId = "accountId"
val accountLabel = "Account"