package com.fausto.datastore.repository

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface DataStorePreferencesRepository {

    suspend fun saveStringValue(keyName: String, value: String)
    suspend fun remove(keyName: String)
    fun stringData(keyName: String): Flow<String?>
}