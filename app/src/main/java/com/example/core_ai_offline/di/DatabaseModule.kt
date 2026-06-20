package com.example.core_ai_offline.di

//import com.example.my_boilerplate.database.AppDatabase
import android.content.Context
import com.example.core_ai_offline.core.security.PassphraseManager
import com.example.core_ai_offline.database.CoreAiDatabase
import com.example.core_ai_offline.database.dao.ActionItemDao
import com.example.core_ai_offline.database.dao.ChatMessageDao
import com.example.core_ai_offline.database.dao.ChatSessionDao
import com.example.core_ai_offline.database.dao.FlashcardDeckDao
import com.example.core_ai_offline.database.dao.NoteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Room scaffold DI - the database instance is ready to inject anywhere. When you add your
 * first @Dao (see database/AppDatabase.kt for the steps), add a @Provides function here:
 *
 *   @Provides
 *   @Singleton
 *   fun provideProductDao(db: AppDatabase): ProductDao = db.productDao()
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideCoreAiDatabase(
        @ApplicationContext context: Context,
        passphraseManager: PassphraseManager
    ): CoreAiDatabase {
        val passphrase = passphraseManager.getOrCreatePassphrase()
        val db = CoreAiDatabase.buildDatabase(context, passphrase)
        passphrase.fill(0)          // Zero out immediately after handoff — don't leave key in heap
        return db
    }

    @Provides
    @Singleton
    fun provideChatSessionDao(db: CoreAiDatabase): ChatSessionDao = db.chatSessionDao()

    @Provides
    @Singleton
    fun provideChatMessageDao(db: CoreAiDatabase): ChatMessageDao = db.chatMessageDao()

    @Provides
    @Singleton
    fun provideNoteDao(db: CoreAiDatabase): NoteDao = db.noteDao()

    @Provides
    @Singleton
    fun provideFlashcardDeckDao(db: CoreAiDatabase): FlashcardDeckDao = db.flashcardDeckDao()

    @Provides
    @Singleton
    fun provideActionItemDao(db: CoreAiDatabase): ActionItemDao = db.actionItemDao()
}
