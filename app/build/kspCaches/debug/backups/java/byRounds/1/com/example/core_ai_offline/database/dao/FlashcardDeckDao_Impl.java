package com.example.core_ai_offline.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.core_ai_offline.database.entity.FlashcardDeckEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class FlashcardDeckDao_Impl implements FlashcardDeckDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FlashcardDeckEntity> __insertionAdapterOfFlashcardDeckEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteDeckForNote;

  public FlashcardDeckDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFlashcardDeckEntity = new EntityInsertionAdapter<FlashcardDeckEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `flashcard_decks` (`deck_id`,`source_note_id`,`cards_json`,`created_at_ms`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FlashcardDeckEntity entity) {
        statement.bindString(1, entity.getDeckId());
        statement.bindString(2, entity.getSourceNoteId());
        statement.bindString(3, entity.getCardsJson());
        statement.bindLong(4, entity.getCreatedAtMs());
      }
    };
    this.__preparedStmtOfDeleteDeckForNote = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM flashcard_decks WHERE source_note_id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertDeck(final FlashcardDeckEntity deck,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfFlashcardDeckEntity.insert(deck);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteDeckForNote(final String noteId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteDeckForNote.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, noteId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteDeckForNote.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<FlashcardDeckEntity> getDeckForNoteFlow(final String noteId) {
    final String _sql = "SELECT * FROM flashcard_decks WHERE source_note_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, noteId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"flashcard_decks"}, new Callable<FlashcardDeckEntity>() {
      @Override
      @Nullable
      public FlashcardDeckEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDeckId = CursorUtil.getColumnIndexOrThrow(_cursor, "deck_id");
          final int _cursorIndexOfSourceNoteId = CursorUtil.getColumnIndexOrThrow(_cursor, "source_note_id");
          final int _cursorIndexOfCardsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "cards_json");
          final int _cursorIndexOfCreatedAtMs = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at_ms");
          final FlashcardDeckEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpDeckId;
            _tmpDeckId = _cursor.getString(_cursorIndexOfDeckId);
            final String _tmpSourceNoteId;
            _tmpSourceNoteId = _cursor.getString(_cursorIndexOfSourceNoteId);
            final String _tmpCardsJson;
            _tmpCardsJson = _cursor.getString(_cursorIndexOfCardsJson);
            final long _tmpCreatedAtMs;
            _tmpCreatedAtMs = _cursor.getLong(_cursorIndexOfCreatedAtMs);
            _result = new FlashcardDeckEntity(_tmpDeckId,_tmpSourceNoteId,_tmpCardsJson,_tmpCreatedAtMs);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getDeckById(final String deckId,
      final Continuation<? super FlashcardDeckEntity> $completion) {
    final String _sql = "SELECT * FROM flashcard_decks WHERE deck_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, deckId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<FlashcardDeckEntity>() {
      @Override
      @Nullable
      public FlashcardDeckEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDeckId = CursorUtil.getColumnIndexOrThrow(_cursor, "deck_id");
          final int _cursorIndexOfSourceNoteId = CursorUtil.getColumnIndexOrThrow(_cursor, "source_note_id");
          final int _cursorIndexOfCardsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "cards_json");
          final int _cursorIndexOfCreatedAtMs = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at_ms");
          final FlashcardDeckEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpDeckId;
            _tmpDeckId = _cursor.getString(_cursorIndexOfDeckId);
            final String _tmpSourceNoteId;
            _tmpSourceNoteId = _cursor.getString(_cursorIndexOfSourceNoteId);
            final String _tmpCardsJson;
            _tmpCardsJson = _cursor.getString(_cursorIndexOfCardsJson);
            final long _tmpCreatedAtMs;
            _tmpCreatedAtMs = _cursor.getLong(_cursorIndexOfCreatedAtMs);
            _result = new FlashcardDeckEntity(_tmpDeckId,_tmpSourceNoteId,_tmpCardsJson,_tmpCreatedAtMs);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
