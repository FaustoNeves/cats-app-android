package com.fausto.cats.navigation

import com.fausto.deeplink.AccountKey
import com.fausto.deeplink.ChangeEmailKey
import com.fausto.deeplink.ChangePasswordKey

val protectedKeys =
    listOf(AccountKey::class.java, ChangeEmailKey::class.java, ChangePasswordKey::class.java)