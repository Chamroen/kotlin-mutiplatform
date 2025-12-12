package com.finig.datastore.datasource

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.finig.datastore.repository.PreferencesDataSource
import kotlinx.coroutines.flow.first

internal class PreferencesDataSourceImpl(
    private val dataStore: DataStore<Preferences>,
) : PreferencesDataSource {

    override suspend fun putString(key: String, value: String) {
        val dataStoreKey = stringPreferencesKey(key)
        dataStore.edit { prefs ->
            prefs[dataStoreKey] = value
        }
    }

    override suspend fun getString(key: String): String? {
        val dataStoreKey = stringPreferencesKey(key)
        return dataStore.data.first()[dataStoreKey]
    }

    override suspend fun putInt(key: String, value: Int) {
        val dataStoreKey = intPreferencesKey(key)
        dataStore.edit { prefs ->
            prefs[dataStoreKey] = value
        }
    }

    override suspend fun getInt(key: String): Int? {
        val dataStoreKey = intPreferencesKey(key)
        return dataStore.data.first()[dataStoreKey]
    }
}
