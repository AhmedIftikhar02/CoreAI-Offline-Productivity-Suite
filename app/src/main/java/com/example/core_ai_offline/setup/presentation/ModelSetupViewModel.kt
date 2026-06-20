package com.example.core_ai_offline.setup.presentation

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_ai_offline.common.providers.DispatcherProvider
import com.example.core_ai_offline.data.ai.LlmInferenceDataSource
import com.example.core_ai_offline.data.ai.ModelFileManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ModelSetupViewModel @Inject constructor(
    private val modelFileManager: ModelFileManager,
    private val llmInferenceDataSource: LlmInferenceDataSource,
    private val dispatchers: DispatcherProvider
) : ViewModel() {

    private val _uiState = MutableStateFlow(ModelSetupUiState())
    val uiState: StateFlow<ModelSetupUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<ModelSetupEvent>(extraBufferCapacity = 4)
    val events: SharedFlow<ModelSetupEvent> = _events.asSharedFlow()

    init {
        checkExistingModel()
        observeImportProgress()
        observeReadyState()
    }

    /** Called once on screen entry — skips import flow entirely if model already present. */
    private fun checkExistingModel() {
        val present = modelFileManager.isModelPresent()
        _uiState.update { it.copy(isModelPresent = present) }
        if (present) initializeModel()
    }

    private fun observeImportProgress() {
        modelFileManager.importProgress
            .onEach { progress -> _uiState.update { it.copy(importProgress = progress) } }
            .launchIn(viewModelScope)
    }

    private fun observeReadyState() {
        llmInferenceDataSource.isReady
            .onEach { ready ->
                _uiState.update { it.copy(isReady = ready, isInitializing = false) }
                if (ready) _events.emit(ModelSetupEvent.ModelReady)
            }
            .launchIn(viewModelScope)
    }

    /** Called from Fragment's file-picker ActivityResultLauncher callback. */
    fun onModelFileSelected(uri: Uri) {
        viewModelScope.launch(dispatchers.io) {
            _uiState.update { it.copy(isImporting = true, errorMessage = null) }

            modelFileManager.importModel(uri)
                .onSuccess {
                    _uiState.update { it.copy(isImporting = false, isModelPresent = true) }
                    initializeModel()
                }
                .onFailure { e ->
                    _uiState.update {
                        it.copy(isImporting = false, errorMessage = e.message ?: "Import failed")
                    }
                    _events.emit(ModelSetupEvent.ShowError(e.message ?: "Import failed"))
                }
        }
    }

    private fun initializeModel() {
        viewModelScope.launch(dispatchers.io) {
            _uiState.update { it.copy(isInitializing = true) }
            runCatching { llmInferenceDataSource.initialize() }
                .onFailure { e ->
                    _uiState.update {
                        it.copy(isInitializing = false, errorMessage = e.message ?: "Init failed")
                    }
                    _events.emit(ModelSetupEvent.ShowError(e.message ?: "Initialization failed"))
                }
        }
    }

    fun clearError() = _uiState.update { it.copy(errorMessage = null) }
}