package org.example.project.util

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map


private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

actual class SettingsManager(private val context: Context) {
    private val apiKey = stringPreferencesKey("gemini_api_key")

    actual suspend fun getApiKey(): String? {
        return context.dataStore.data.map { preferences ->
            preferences[apiKey]
        }.first()
    }

    actual suspend fun saveApiKey(key: String) {
        context.dataStore.edit { preferences ->
            preferences[apiKey] = key
        }
    }

    actual suspend fun deleteApiKey() {
        context.dataStore.edit { preferences ->
            preferences.remove(apiKey)
        }
    }
}
