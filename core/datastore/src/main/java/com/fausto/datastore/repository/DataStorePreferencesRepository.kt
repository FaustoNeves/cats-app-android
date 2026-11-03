package com.fausto.datastore.repository

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface DataStorePreferencesRepository {

    fun setStringKey(keyName: String)
    suspend fun saveStringValue(value: String)
    suspend fun remove()
    fun stringData(): Flow<String?>
}