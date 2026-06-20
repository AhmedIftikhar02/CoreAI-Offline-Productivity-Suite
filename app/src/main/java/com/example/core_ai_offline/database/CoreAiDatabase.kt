package com.example.core_ai_offline.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import com.example.core_ai_offline.database.dao.ActionItemDao
import com.example.core_ai_offline.database.dao.ChatMessageDao
import com.example.core_ai_offline.database.dao.ChatSessionDao
import com.example.core_ai_offline.database.dao.FlashcardDeckDao
import com.example.core_ai_offline.database.dao.NoteDao
import com.example.core_ai_offline.database.entity.ActionItemEntity
import com.example.core_ai_offline.database.entity.ChatMessageEntity
import com.example.core_ai_offline.database.entity.ChatSessionEntity
import com.example.core_ai_offline.database.entity.FlashcardDeckEntity
import com.example.core_ai_offline.database.entity.NoteEntity
import net.sqlcipher.database.SQLiteDatabase
import net.sqlcipher.database.SupportFactory

@Database(
    entities = [
        ChatSessionEntity::class,
        ChatMessageEntity::class,
        NoteEntity::class,
        FlashcardDeckEntity::class,
        ActionItemEntity::class
    ],
    version = 1,
    exportSchema = true                         // Set to true — schema.json for migration auditing
)
abstract class CoreAiDatabase : RoomDatabase() {

    abstract fun chatSessionDao(): ChatSessionDao
    abstract fun chatMessageDao(): ChatMessageDao
    abstract fun noteDao(): NoteDao
    abstract fun flashcardDeckDao(): FlashcardDeckDao
    abstract fun actionItemDao(): ActionItemDao

    companion object {
        private const val DB_NAME = "core_ai_database"

        /**
         * Builds the encrypted Room database instance.
         * Called exclusively from [DatabaseModule] — never instantiate directly.
         *
         * Passphrase is retrieved from EncryptedSharedPreferences via [PassphraseManager]
         * and converted to bytes here so it never lives as a plain String beyond this scope.
         */
        fun buildDatabase(context: Context, passphrase: ByteArray): CoreAiDatabase {
            val factory = SupportFactory(passphrase)
            return Room.databaseBuilder(
                context.applicationContext,
                CoreAiDatabase::class.java,
                DB_NAME
            )
                .openHelperFactory(factory)
                .fallbackToDestructiveMigration()   // Replace with Migration objects before v1 → v2 ship
                .build()
        }
    }
}