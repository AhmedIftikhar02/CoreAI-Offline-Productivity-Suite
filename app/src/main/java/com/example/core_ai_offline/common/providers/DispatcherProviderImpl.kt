package com.example.core_ai_offline.common.providers

import kotlinx.coroutines.Dispatchers
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DispatcherProviderImpl @Inject constructor() : DispatcherProvider {
    override val main = Dispatchers.Main
    override val io   = Dispatchers.IO
    override val default = Dispatchers.Default
}