package org.example.project.data

data class ApiKey(val value: String)

interface ApiKeyRepository {
    suspend fun getApiKey(): ApiKey?
    suspend fun saveApiKey(apiKey: ApiKey)
    suspend fun deleteApiKey()
}
