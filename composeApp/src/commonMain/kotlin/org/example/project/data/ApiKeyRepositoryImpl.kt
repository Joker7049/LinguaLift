package org.example.project.data

import org.example.project.util.SettingsManager

expect fun createSettingsManager(): SettingsManager

class ApiKeyRepositoryImpl : ApiKeyRepository {
    private val settingsManager = createSettingsManager()

    override suspend fun getApiKey(): ApiKey? {
        return settingsManager.getApiKey()?.let { ApiKey(it) }
    }

    override suspend fun saveApiKey(apiKey: ApiKey) {
        settingsManager.saveApiKey(apiKey.value)
    }

    override suspend fun deleteApiKey() {
        settingsManager.deleteApiKey()
    }
}
