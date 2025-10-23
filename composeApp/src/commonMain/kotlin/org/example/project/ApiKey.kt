package org.example.project

import kotlinx.coroutines.runBlocking
import org.example.project.data.ApiKeyRepository
import org.example.project.di.createModule

fun getGeminiApiKey(): String {
    val module = createModule()
    val apiKeyRepository = module.apiKeyRepository as org.example.project.data.ApiKeyRepository
    return runBlocking {
        apiKeyRepository.getApiKey()?.value ?: ""
    }
}
