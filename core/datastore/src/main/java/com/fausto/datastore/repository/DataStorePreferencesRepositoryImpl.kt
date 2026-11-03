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

    private lateinit var preferencesKey: Preferences.Key<String>

    override fun setStringKey(keyName: String) {
        preferencesKey = stringPreferencesKey(keyName)
    }

    override suspend fun saveStringValue(value: String) {
        dataStore.edit {
            it[preferencesKey] = value
        }
    }

    override suspend fun remove() {
        dataStore.edit {
            it.remove(preferencesKey)
        }
    }

    override fun stringData(): Flow<String?> {
        return dataStore.data.map { preferences ->
            preferences[preferencesKey]
        }
    }
}