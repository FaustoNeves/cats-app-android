package com.fausto.datastore.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DataStorePreferencesRepositoryImpl @Inject constructor(private val dataStore: DataStore<Preferences>) :
    DataStorePreferencesRepository {

    override suspend fun saveStringValue(keyName: String, value: String) {
        val preferencesKey = stringPreferencesKey(keyName)
        dataStore.edit {
            it[preferencesKey] = value
        }
    }

    override suspend fun remove(keyName: String) {
        val preferencesKey = stringPreferencesKey(keyName)
        dataStore.edit {
            it.remove(preferencesKey)
        }
    }

    override fun stringData(keyName: String): Flow<String?> {
        val preferencesKey = stringPreferencesKey(keyName)
        return dataStore.data.map { preferences ->
            preferences[preferencesKey]
        }
    }
}