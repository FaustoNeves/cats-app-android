package com.fausto.datastore.repository

import androidx.datastore.preferences.core.Preferences
import com.fausto.common.result.ResultWrapper
import kotlinx.coroutines.flow.Flow

interface DataStorePreferencesRepository {

    suspend fun saveStringValue(keyName: String, value: String): ResultWrapper<String?>
    suspend fun remove(keyName: String): ResultWrapper<Boolean>
    fun stringData(keyName: String): Flow<String?>
}