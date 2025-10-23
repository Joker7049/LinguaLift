package org.example.project

import org.example.project.data.ApiKey
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ApiKeyRepositoryTest {
    private val module = org.example.project.di.createModule()
    private val apiKeyRepository = module.apiKeyRepository

    @AfterTest
    fun tearDown() {
        apiKeyRepository.deleteApiKey()
    }

    @Test
    fun `test save and get api key`() {
        val apiKey = ApiKey("test_api_key")
        apiKeyRepository.saveApiKey(apiKey)
        assertEquals(apiKey, apiKeyRepository.getApiKey())
    }

    @Test
    fun `test delete api key`() {
        val apiKey = ApiKey("test_api_key")
        apiKeyRepository.saveApiKey(apiKey)
        apiKeyRepository.deleteApiKey()
        assertNull(apiKeyRepository.getApiKey())
    }
}
