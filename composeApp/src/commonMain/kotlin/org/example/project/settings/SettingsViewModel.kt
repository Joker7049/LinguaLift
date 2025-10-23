package org.example.project.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.data.ApiKeyRepository

data class SettingsState(
    val apiKey: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class SettingsViewModel(
    private val apiKeyRepository: ApiKeyRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(SettingsState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.update { it.copy(apiKey = apiKeyRepository.getApiKey()?.value ?: "") }
        }
    }

    fun onApiKeyChanged(apiKey: String) {
        _uiState.update { it.copy(apiKey = apiKey) }
    }

    fun onSaveApiKey() {
        viewModelScope.launch {
            apiKeyRepository.saveApiKey(org.example.project.data.ApiKey(_uiState.value.apiKey))
        }
    }

    fun onClearApiKey() {
        viewModelScope.launch {
            apiKeyRepository.deleteApiKey()
            _uiState.update { it.copy(apiKey = "") }
        }
    }
}
