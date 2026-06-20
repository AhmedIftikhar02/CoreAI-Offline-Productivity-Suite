package com.example.core_ai_offline

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import com.example.core_ai_offline.common.managers.ThemeManager
import com.example.core_ai_offline.core.network.ReleaseTree
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import javax.inject.Inject
import com.example.core_ai_offline.BuildConfig
import com.example.core_ai_offline.data.ai.LlmInferenceDataSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import androidx.appcompat.app.AppCompatDelegate
import androidx.work.Configuration
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

@HiltAndroidApp
class MyApplication : Application(), Configuration.Provider {

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    @Inject lateinit var llmInferenceDataSource: LlmInferenceDataSource
    @Inject lateinit var themeManager: ThemeManager

    @Inject lateinit var workerFactory: HiltWorkerFactory

    // ── Configuration.Provider ────────────────────────────────────────────────

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    // ── Application lifecycle ─────────────────────────────────────────────────

    override fun onCreate() {
        super.onCreate()
        initTimber()
        applyTheme()
//        initLlmModel()
    }

    private fun initTimber() {
        if (BuildConfig.ENABLE_LOGGING) {
            Timber.plant(Timber.DebugTree())
        } else {
            Timber.plant(ReleaseTree())
        }
    }

    private fun applyTheme() {
        themeManager.applyTheme(themeManager.getSavedTheme())
    }

//    private fun initLlmModel() {
//        appScope.launch {
//            runCatching { llmInferenceDataSource.initialize() }
//                .onFailure { e -> Timber.e(e, "LLM model initialization failed") }
//        }
//    }
}