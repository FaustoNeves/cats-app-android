package com.fausto.deeplink

import androidx.navigation3.runtime.NavKey

/**https://github.com/android/nav3-recipes/blob/main/docs/deeplink-guide.md#parsing-an-intent-into-a-navigation-key*/
interface NavRecipeKey : NavKey {
    val name: String
}

interface NavDeepLinkRecipeKey: NavRecipeKey {
    val parent: NavKey
    val deeplinkUrl: String
}