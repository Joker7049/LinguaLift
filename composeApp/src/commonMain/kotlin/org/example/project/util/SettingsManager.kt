package org.example.project.util

expect class SettingsManager {
    suspend fun getApiKey(): String?
    suspend fun saveApiKey(key: String)
    suspend fun deleteApiKey()
}
