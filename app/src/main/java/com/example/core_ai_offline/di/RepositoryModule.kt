package com.example.core_ai_offline.di

import com.example.core_ai_offline.data.repository.ActionItemRepositoryImpl
import com.example.core_ai_offline.data.repository.ChatRepositoryImpl
import com.example.core_ai_offline.data.repository.NoteRepositoryImpl
import com.example.core_ai_offline.data.repository.ReminderRepositoryImpl
import com.example.core_ai_offline.domain.repository.ActionItemRepository
import com.example.core_ai_offline.domain.repository.ChatRepository
import com.example.core_ai_offline.domain.repository.LlmRepository
import com.example.core_ai_offline.domain.repository.NoteRepository
import com.example.core_ai_offline.domain.repository.ReminderRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindChatRepository(impl: ChatRepositoryImpl): ChatRepository

    @Binds @Singleton
    abstract fun bindLlmRepository(impl: ChatRepositoryImpl): LlmRepository

    @Binds @Singleton
    abstract fun bindNoteRepository(impl: NoteRepositoryImpl): NoteRepository

    @Binds @Singleton
    abstract fun bindActionItemRepository(impl: ActionItemRepositoryImpl): ActionItemRepository

    @Binds @Singleton
    abstract fun bindReminderRepository(impl: ReminderRepositoryImpl): ReminderRepository

    // ── Moshi companion block REMOVED ──────────────────────────────────────
    // Moshi is already provided by NetworkModule.provideMoshi().
    // NoteRepositoryImpl receives it via @Inject constructor — Hilt
    // resolves it from NetworkModule automatically. No duplicate needed.
}