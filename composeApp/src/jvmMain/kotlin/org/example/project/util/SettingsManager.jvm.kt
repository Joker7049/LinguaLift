package org.example.project.util

import java.util.prefs.Preferences

import kotlinx.coroutines.runBlocking

actual class SettingsManager {
    private val prefs = Preferences.userRoot().node("org.example.project")
    private val apiKey = "gemini_api_key"

    actual suspend fun getApiKey(): String? = runBlocking {
        prefs.get(apiKey, null)
    }

    actual suspend fun saveApiKey(key: String) = runBlocking {
        prefs.put(apiKey, key)
    }

    actual suspend fun deleteApiKey() = runBlocking {
        prefs.remove(apiKey)
    }
}
