package com.fausto.cats.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.fausto.deeplink.AccountKey
import com.fausto.deeplink.CatalogKey
import com.fausto.deeplink.LoginKey
import com.fausto.designsystem.components.BottomBarItem

internal val topLevelDestinations = listOf(
    CatalogKey, AccountKey(), LoginKey()
)

internal fun bottomBarItems(
    isAuthenticated: Boolean, navBackStack: NavBackStack<NavKey>
): List<BottomBarItem> = listOf(
    BottomBarItem(
        id = catalogId,
        label = catalogLabel,
        icon = Icons.Default.Home,
        route = CatalogKey,
        isSelected = navBackStack.last() == CatalogKey,
        onItemClick = {
            if (!navBackStack.contains(CatalogKey)) {
                navBackStack.clear()
                navBackStack.add(CatalogKey)
            } else navBackStack.removeAll { navKey -> navKey != CatalogKey }
        }), BottomBarItem(
        id = accountId,
        label = accountLabel,
        icon = Icons.Default.Person,
        route = if (isAuthenticated) AccountKey
        else LoginKey(),
        isSelected = if (isAuthenticated) navBackStack.last().javaClass == AccountKey::class.java
        else navBackStack.last().javaClass == LoginKey().javaClass,
        onItemClick = {
            if (isAuthenticated) {
                if (!navBackStack.contains(AccountKey())) {
                    navBackStack.add(
                        AccountKey()
                    )
                } else {
                    navBackStack.clear()
                    navBackStack.addAll(listOf(CatalogKey, AccountKey()))
                }
            } else if (!navBackStack.contains(LoginKey())) {
                navBackStack.add(LoginKey())
            } else {
                navBackStack.clear()
                navBackStack.addAll(listOf(CatalogKey, LoginKey()))
            }
        })
)

const val catalogId = "catalogId"
const val catalogLabel = "Home"

const val accountId = "accountId"
const val accountLabel = "Account"