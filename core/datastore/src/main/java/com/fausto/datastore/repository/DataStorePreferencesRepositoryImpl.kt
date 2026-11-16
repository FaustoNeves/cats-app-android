package com.fausto.datastore.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.fausto.common.result.ResultWrapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DataStorePreferencesRepositoryImpl @Inject constructor(private val dataStore: DataStore<Preferences>) :
    DataStorePreferencesRepository {

    override suspend fun saveStringValue(keyName: String, value: String): ResultWrapper<String?> {
        val preferencesKey = stringPreferencesKey(keyName)
        runCatching {
            dataStore.edit {
                it[preferencesKey] = value
            }
        }.fold(onSuccess = {
            return ResultWrapper.Success(it[preferencesKey])
        }, onFailure = { return ResultWrapper.Error(it.message) })
    }

    override suspend fun remove(keyName: String): ResultWrapper<Boolean> {
        val removeValue = runCatching {
            val preferencesKey = stringPreferencesKey(keyName)
            dataStore.edit {
                it.remove(preferencesKey)
            }
        }
        return if (removeValue.isSuccess) ResultWrapper.Success(removeValue.isSuccess)
        else ResultWrapper.Error()
    }

    override fun stringData(keyName: String): Flow<String?> {
        val preferencesKey = stringPreferencesKey(keyName)
        return dataStore.data.map { preferences ->
            preferences[preferencesKey]
        }
    }
}