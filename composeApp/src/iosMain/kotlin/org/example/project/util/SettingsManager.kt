package org.example.project.util

import platform.Foundation.NSUserDefaults
import platform.Foundation.setValue

import kotlinx.coroutines.runBlocking

actual class SettingsManager {
    private val userDefaults = NSUserDefaults.standardUserDefaults
    private val apiKey = "gemini_api_key"

    actual suspend fun getApiKey(): String? = runBlocking {
        userDefaults.stringForKey(apiKey)
    }

    actual suspend fun saveApiKey(key: String) = runBlocking {
        userDefaults.setValue(key, forKey = apiKey)
    }

    actual suspend fun deleteApiKey() = runBlocking {
        userDefaults.removeObjectForKey(apiKey)
    }
}
