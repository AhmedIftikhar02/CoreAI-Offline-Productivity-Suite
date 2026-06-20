package com.example.core_ai_offline.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.example.core_ai_offline.database.dao.ActionItemDao;
import com.example.core_ai_offline.database.dao.ActionItemDao_Impl;
import com.example.core_ai_offline.database.dao.ChatMessageDao;
import com.example.core_ai_offline.database.dao.ChatMessageDao_Impl;
import com.example.core_ai_offline.database.dao.ChatSessionDao;
import com.example.core_ai_offline.database.dao.ChatSessionDao_Impl;
import com.example.core_ai_offline.database.dao.FlashcardDeckDao;
import com.example.core_ai_offline.database.dao.FlashcardDeckDao_Impl;
import com.example.core_ai_offline.database.dao.NoteDao;
import com.example.core_ai_offline.database.dao.NoteDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CoreAiDatabase_Impl extends CoreAiDatabase {
  private volatile ChatSessionDao _chatSessionDao;

  private volatile ChatMessageDao _chatMessageDao;

  private volatile NoteDao _noteDao;

  private volatile FlashcardDeckDao _flashcardDeckDao;

  private volatile ActionItemDao _actionItemDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `chat_sessions` (`session_id` TEXT NOT NULL, `title` TEXT NOT NULL, `created_at_ms` INTEGER NOT NULL, `last_message_at_ms` INTEGER NOT NULL, `message_count` INTEGER NOT NULL, PRIMARY KEY(`session_id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `chat_messages` (`message_id` TEXT NOT NULL, `session_id` TEXT NOT NULL, `role` TEXT NOT NULL, `content` TEXT NOT NULL, `timestamp_ms` INTEGER NOT NULL, `token_speed` REAL NOT NULL, PRIMARY KEY(`message_id`), FOREIGN KEY(`session_id`) REFERENCES `chat_sessions`(`session_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_chat_messages_session_id` ON `chat_messages` (`session_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `notes` (`note_id` TEXT NOT NULL, `title` TEXT NOT NULL, `raw_content` TEXT NOT NULL, `ai_summary` TEXT NOT NULL, `keywords_json` TEXT NOT NULL, `created_at_ms` INTEGER NOT NULL, `updated_at_ms` INTEGER NOT NULL, PRIMARY KEY(`note_id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `flashcard_decks` (`deck_id` TEXT NOT NULL, `source_note_id` TEXT NOT NULL, `cards_json` TEXT NOT NULL, `created_at_ms` INTEGER NOT NULL, PRIMARY KEY(`deck_id`), FOREIGN KEY(`source_note_id`) REFERENCES `notes`(`note_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_flashcard_decks_source_note_id` ON `flashcard_decks` (`source_note_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `action_items` (`item_id` TEXT NOT NULL, `title` TEXT NOT NULL, `priority` TEXT NOT NULL, `due_at_ms` INTEGER NOT NULL, `is_done` INTEGER NOT NULL, `work_manager_id` TEXT NOT NULL, `created_at_ms` INTEGER NOT NULL, PRIMARY KEY(`item_id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '099e9cbb24488e54352d44c8a3c8cb65')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `chat_sessions`");
        db.execSQL("DROP TABLE IF EXISTS `chat_messages`");
        db.execSQL("DROP TABLE IF EXISTS `notes`");
        db.execSQL("DROP TABLE IF EXISTS `flashcard_decks`");
        db.execSQL("DROP TABLE IF EXISTS `action_items`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsChatSessions = new HashMap<String, TableInfo.Column>(5);
        _columnsChatSessions.put("session_id", new TableInfo.Column("session_id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatSessions.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatSessions.put("created_at_ms", new TableInfo.Column("created_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatSessions.put("last_message_at_ms", new TableInfo.Column("last_message_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatSessions.put("message_count", new TableInfo.Column("message_count", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysChatSessions = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesChatSessions = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoChatSessions = new TableInfo("chat_sessions", _columnsChatSessions, _foreignKeysChatSessions, _indicesChatSessions);
        final TableInfo _existingChatSessions = TableInfo.read(db, "chat_sessions");
        if (!_infoChatSessions.equals(_existingChatSessions)) {
          return new RoomOpenHelper.ValidationResult(false, "chat_sessions(com.example.core_ai_offline.database.entity.ChatSessionEntity).\n"
                  + " Expected:\n" + _infoChatSessions + "\n"
                  + " Found:\n" + _existingChatSessions);
        }
        final HashMap<String, TableInfo.Column> _columnsChatMessages = new HashMap<String, TableInfo.Column>(6);
        _columnsChatMessages.put("message_id", new TableInfo.Column("message_id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("session_id", new TableInfo.Column("session_id", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("timestamp_ms", new TableInfo.Column("timestamp_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChatMessages.put("token_speed", new TableInfo.Column("token_speed", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysChatMessages = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysChatMessages.add(new TableInfo.ForeignKey("chat_sessions", "CASCADE", "NO ACTION", Arrays.asList("session_id"), Arrays.asList("session_id")));
        final HashSet<TableInfo.Index> _indicesChatMessages = new HashSet<TableInfo.Index>(1);
        _indicesChatMessages.add(new TableInfo.Index("index_chat_messages_session_id", false, Arrays.asList("session_id"), Arrays.asList("ASC")));
        final TableInfo _infoChatMessages = new TableInfo("chat_messages", _columnsChatMessages, _foreignKeysChatMessages, _indicesChatMessages);
        final TableInfo _existingChatMessages = TableInfo.read(db, "chat_messages");
        if (!_infoChatMessages.equals(_existingChatMessages)) {
          return new RoomOpenHelper.ValidationResult(false, "chat_messages(com.example.core_ai_offline.database.entity.ChatMessageEntity).\n"
                  + " Expected:\n" + _infoChatMessages + "\n"
                  + " Found:\n" + _existingChatMessages);
        }
        final HashMap<String, TableInfo.Column> _columnsNotes = new HashMap<String, TableInfo.Column>(7);
        _columnsNotes.put("note_id", new TableInfo.Column("note_id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotes.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotes.put("raw_content", new TableInfo.Column("raw_content", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotes.put("ai_summary", new TableInfo.Column("ai_summary", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotes.put("keywords_json", new TableInfo.Column("keywords_json", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotes.put("created_at_ms", new TableInfo.Column("created_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotes.put("updated_at_ms", new TableInfo.Column("updated_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNotes = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesNotes = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoNotes = new TableInfo("notes", _columnsNotes, _foreignKeysNotes, _indicesNotes);
        final TableInfo _existingNotes = TableInfo.read(db, "notes");
        if (!_infoNotes.equals(_existingNotes)) {
          return new RoomOpenHelper.ValidationResult(false, "notes(com.example.core_ai_offline.database.entity.NoteEntity).\n"
                  + " Expected:\n" + _infoNotes + "\n"
                  + " Found:\n" + _existingNotes);
        }
        final HashMap<String, TableInfo.Column> _columnsFlashcardDecks = new HashMap<String, TableInfo.Column>(4);
        _columnsFlashcardDecks.put("deck_id", new TableInfo.Column("deck_id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFlashcardDecks.put("source_note_id", new TableInfo.Column("source_note_id", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFlashcardDecks.put("cards_json", new TableInfo.Column("cards_json", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFlashcardDecks.put("created_at_ms", new TableInfo.Column("created_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFlashcardDecks = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysFlashcardDecks.add(new TableInfo.ForeignKey("notes", "CASCADE", "NO ACTION", Arrays.asList("source_note_id"), Arrays.asList("note_id")));
        final HashSet<TableInfo.Index> _indicesFlashcardDecks = new HashSet<TableInfo.Index>(1);
        _indicesFlashcardDecks.add(new TableInfo.Index("index_flashcard_decks_source_note_id", false, Arrays.asList("source_note_id"), Arrays.asList("ASC")));
        final TableInfo _infoFlashcardDecks = new TableInfo("flashcard_decks", _columnsFlashcardDecks, _foreignKeysFlashcardDecks, _indicesFlashcardDecks);
        final TableInfo _existingFlashcardDecks = TableInfo.read(db, "flashcard_decks");
        if (!_infoFlashcardDecks.equals(_existingFlashcardDecks)) {
          return new RoomOpenHelper.ValidationResult(false, "flashcard_decks(com.example.core_ai_offline.database.entity.FlashcardDeckEntity).\n"
                  + " Expected:\n" + _infoFlashcardDecks + "\n"
                  + " Found:\n" + _existingFlashcardDecks);
        }
        final HashMap<String, TableInfo.Column> _columnsActionItems = new HashMap<String, TableInfo.Column>(7);
        _columnsActionItems.put("item_id", new TableInfo.Column("item_id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActionItems.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActionItems.put("priority", new TableInfo.Column("priority", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActionItems.put("due_at_ms", new TableInfo.Column("due_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActionItems.put("is_done", new TableInfo.Column("is_done", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActionItems.put("work_manager_id", new TableInfo.Column("work_manager_id", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActionItems.put("created_at_ms", new TableInfo.Column("created_at_ms", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysActionItems = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesActionItems = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoActionItems = new TableInfo("action_items", _columnsActionItems, _foreignKeysActionItems, _indicesActionItems);
        final TableInfo _existingActionItems = TableInfo.read(db, "action_items");
        if (!_infoActionItems.equals(_existingActionItems)) {
          return new RoomOpenHelper.ValidationResult(false, "action_items(com.example.core_ai_offline.database.entity.ActionItemEntity).\n"
                  + " Expected:\n" + _infoActionItems + "\n"
                  + " Found:\n" + _existingActionItems);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "099e9cbb24488e54352d44c8a3c8cb65", "1b46890a1f7c60723aa9301c22dab673");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "chat_sessions","chat_messages","notes","flashcard_decks","action_items");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `chat_sessions`");
      _db.execSQL("DELETE FROM `chat_messages`");
      _db.execSQL("DELETE FROM `notes`");
      _db.execSQL("DELETE FROM `flashcard_decks`");
      _db.execSQL("DELETE FROM `action_items`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ChatSessionDao.class, ChatSessionDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ChatMessageDao.class, ChatMessageDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NoteDao.class, NoteDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(FlashcardDeckDao.class, FlashcardDeckDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ActionItemDao.class, ActionItemDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ChatSessionDao chatSessionDao() {
    if (_chatSessionDao != null) {
      return _chatSessionDao;
    } else {
      synchronized(this) {
        if(_chatSessionDao == null) {
          _chatSessionDao = new ChatSessionDao_Impl(this);
        }
        return _chatSessionDao;
      }
    }
  }

  @Override
  public ChatMessageDao chatMessageDao() {
    if (_chatMessageDao != null) {
      return _chatMessageDao;
    } else {
      synchronized(this) {
        if(_chatMessageDao == null) {
          _chatMessageDao = new ChatMessageDao_Impl(this);
        }
        return _chatMessageDao;
      }
    }
  }

  @Override
  public NoteDao noteDao() {
    if (_noteDao != null) {
      return _noteDao;
    } else {
      synchronized(this) {
        if(_noteDao == null) {
          _noteDao = new NoteDao_Impl(this);
        }
        return _noteDao;
      }
    }
  }

  @Override
  public FlashcardDeckDao flashcardDeckDao() {
    if (_flashcardDeckDao != null) {
      return _flashcardDeckDao;
    } else {
      synchronized(this) {
        if(_flashcardDeckDao == null) {
          _flashcardDeckDao = new FlashcardDeckDao_Impl(this);
        }
        return _flashcardDeckDao;
      }
    }
  }

  @Override
  public ActionItemDao actionItemDao() {
    if (_actionItemDao != null) {
      return _actionItemDao;
    } else {
      synchronized(this) {
        if(_actionItemDao == null) {
          _actionItemDao = new ActionItemDao_Impl(this);
        }
        return _actionItemDao;
      }
    }
  }
}
