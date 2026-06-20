package com.example.core_ai_offline.data.ai

import android.content.Context
import android.net.Uri
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Owns the on-disk location of the LLM model file.
 * The model is NEVER bundled in assets/ (would bloat the APK to 9GB+).
 * Instead, the user imports it once via file picker; it's copied into
 * internal app storage where it persists across app updates (not uninstalls).
 */
@Singleton
class ModelFileManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private const val MODEL_DIR = "models"
        private const val MODEL_FILE_NAME = "gemma-2b-it.bin"
    }

    /** Absolute path LlmInferenceDataSource should load from. */
    val modelFile: File
        get() = File(File(context.filesDir, MODEL_DIR), MODEL_FILE_NAME)

    private val _importProgress = MutableStateFlow(0f)
    val importProgress: StateFlow<Float> = _importProgress.asStateFlow()

    fun isModelPresent(): Boolean =
        modelFile.exists() && modelFile.length() > 0L

    /**
     * Streams the user-picked file (via ACTION_OPEN_DOCUMENT) into internal storage.
     * Call from a file-picker result callback. Reports progress via [importProgress].
     */
    suspend fun importModel(sourceUri: Uri): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val destDir = File(context.filesDir, MODEL_DIR).apply { mkdirs() }
            val destFile = File(destDir, MODEL_FILE_NAME)
            val tempFile = File(destDir, "$MODEL_FILE_NAME.tmp")

            val resolver = context.contentResolver
            val totalSize = resolver.openAssetFileDescriptor(sourceUri, "r")
                ?.use { it.length } ?: -1L

            resolver.openInputStream(sourceUri)?.use { input ->
                tempFile.outputStream().use { output ->
                    val buffer = ByteArray(8 * 1024 * 1024)   // 8MB chunks for a multi-GB file
                    var totalRead = 0L
                    var bytesRead: Int
                    while (input.read(buffer).also { bytesRead = it } != -1) {
                        output.write(buffer, 0, bytesRead)
                        totalRead += bytesRead
                        if (totalSize > 0) {
                            _importProgress.value = totalRead.toFloat() / totalSize
                        }
                    }
                }
            } ?: error("Could not open selected file")

            // Atomic rename only after full successful copy — avoids partial/corrupt model files
            if (!tempFile.renameTo(destFile)) error("Failed to finalize model file")
            _importProgress.value = 1f
        }
    }

    fun deleteModel() {
        modelFile.delete()
    }
}