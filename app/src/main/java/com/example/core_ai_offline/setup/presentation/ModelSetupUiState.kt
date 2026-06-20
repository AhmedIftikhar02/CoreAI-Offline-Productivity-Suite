package com.example.core_ai_offline.setup.presentation

data class ModelSetupUiState(
    val isModelPresent: Boolean = false,
    val isImporting: Boolean = false,
    val importProgress: Float = 0f,
    val isInitializing: Boolean = false,
    val isReady: Boolean = false,
    val errorMessage: String? = null
)

sealed class ModelSetupEvent {
    data class ShowError(val message: String) : ModelSetupEvent()
    data object ModelReady : ModelSetupEvent()         // Navigate to ChatFragment
}