package com.example.core_ai_offline.data.ai

import android.content.Context
import com.google.mediapipe.tasks.genai.llminference.LlmInference
import com.google.mediapipe.tasks.genai.llminference.LlmInference.LlmInferenceOptions
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.SendChannel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LlmInferenceDataSource @Inject constructor(
    @ApplicationContext private val context: Context,
    private val modelFileManager: ModelFileManager   // ✅ injected, not hardcoded path
) {
    companion object {
        private const val MAX_TOKENS = 1024
        private const val TOP_K = 40
        private const val TEMPERATURE = 0.8f
        private const val RANDOM_SEED = 42
    }

    private var llmInference: LlmInference? = null

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    @Volatile
    private var activeChannel: SendChannel<String>? = null

    /**
     * Only attempts load if the model file actually exists on disk.
     * Returns silently (isReady stays false) if not yet imported —
     * caller (ViewModel/Fragment) should route the user to the import flow.
     */
    suspend fun initialize() = withContext(Dispatchers.IO) {
        if (_isReady.value) return@withContext
        if (!modelFileManager.isModelPresent()) {
            return@withContext   // No crash — UI shows "import model" prompt instead
        }

        val options = LlmInferenceOptions.builder()
            .setModelPath(modelFileManager.modelFile.absolutePath)   // ✅ correct, verified path
            .setMaxTokens(MAX_TOKENS)
            .setTopK(TOP_K)
            .setTemperature(TEMPERATURE)
            .setRandomSeed(RANDOM_SEED)
            .setResultListener { partialResult, done ->
                val ch = activeChannel ?: return@setResultListener
                if (partialResult != null) ch.trySend(partialResult)
                if (done) ch.close()
            }
            .setErrorListener { e -> activeChannel?.close(e) }
            .build()

        llmInference = LlmInference.createFromOptions(context, options)
        _isReady.value = true
    }

    /** Call after a successful [ModelFileManager.importModel] to load without app restart. */
    suspend fun reinitialize() = withContext(Dispatchers.IO) {
        _isReady.value = false
        llmInference = null
        initialize()
    }

    fun streamResponse(prompt: String): Flow<String> = callbackFlow {
        val engine = checkNotNull(llmInference) { "LLM not initialized — import model first" }
        activeChannel = channel
        engine.generateResponseAsync(prompt)
        awaitClose { if (activeChannel === channel) activeChannel = null }
    }

    suspend fun runPrompt(prompt: String): String = withContext(Dispatchers.IO) {
        val engine = checkNotNull(llmInference) { "LLM not initialized" }
        engine.generateResponse(prompt)
    }
}