package com.example.core_ai_offline.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.core_ai_offline.database.entity.ActionItemEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ActionItemDao_Impl implements ActionItemDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ActionItemEntity> __insertionAdapterOfActionItemEntity;

  private final EntityDeletionOrUpdateAdapter<ActionItemEntity> __updateAdapterOfActionItemEntity;

  private final SharedSQLiteStatement __preparedStmtOfMarkDone;

  private final SharedSQLiteStatement __preparedStmtOfClearCompletedItems;

  public ActionItemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfActionItemEntity = new EntityInsertionAdapter<ActionItemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `action_items` (`item_id`,`title`,`priority`,`due_at_ms`,`is_done`,`work_manager_id`,`created_at_ms`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ActionItemEntity entity) {
        statement.bindString(1, entity.getItemId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getPriority());
        statement.bindLong(4, entity.getDueAtMs());
        final int _tmp = entity.isDone() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindString(6, entity.getWorkManagerId());
        statement.bindLong(7, entity.getCreatedAtMs());
      }
    };
    this.__updateAdapterOfActionItemEntity = new EntityDeletionOrUpdateAdapter<ActionItemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `action_items` SET `item_id` = ?,`title` = ?,`priority` = ?,`due_at_ms` = ?,`is_done` = ?,`work_manager_id` = ?,`created_at_ms` = ? WHERE `item_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ActionItemEntity entity) {
        statement.bindString(1, entity.getItemId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getPriority());
        statement.bindLong(4, entity.getDueAtMs());
        final int _tmp = entity.isDone() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindString(6, entity.getWorkManagerId());
        statement.bindLong(7, entity.getCreatedAtMs());
        statement.bindString(8, entity.getItemId());
      }
    };
    this.__preparedStmtOfMarkDone = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE action_items SET is_done = 1 WHERE item_id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearCompletedItems = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM action_items WHERE is_done = 1";
        return _query;
      }
    };
  }

  @Override
  public Object insertItems(final List<ActionItemEntity> items,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfActionItemEntity.insert(items);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateItem(final ActionItemEntity item,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfActionItemEntity.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markDone(final String itemId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkDone.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, itemId);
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
          __preparedStmtOfMarkDone.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearCompletedItems(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearCompletedItems.acquire();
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
          __preparedStmtOfClearCompletedItems.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ActionItemEntity>> getPendingItemsFlow() {
    final String _sql = "\n"
            + "        SELECT * FROM action_items\n"
            + "        WHERE is_done = 0\n"
            + "        ORDER BY\n"
            + "            CASE priority WHEN 'HIGH' THEN 1 WHEN 'MEDIUM' THEN 2 ELSE 3 END ASC,\n"
            + "            due_at_ms ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"action_items"}, new Callable<List<ActionItemEntity>>() {
      @Override
      @NonNull
      public List<ActionItemEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfItemId = CursorUtil.getColumnIndexOrThrow(_cursor, "item_id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfDueAtMs = CursorUtil.getColumnIndexOrThrow(_cursor, "due_at_ms");
          final int _cursorIndexOfIsDone = CursorUtil.getColumnIndexOrThrow(_cursor, "is_done");
          final int _cursorIndexOfWorkManagerId = CursorUtil.getColumnIndexOrThrow(_cursor, "work_manager_id");
          final int _cursorIndexOfCreatedAtMs = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at_ms");
          final List<ActionItemEntity> _result = new ArrayList<ActionItemEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ActionItemEntity _item;
            final String _tmpItemId;
            _tmpItemId = _cursor.getString(_cursorIndexOfItemId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpPriority;
            _tmpPriority = _cursor.getString(_cursorIndexOfPriority);
            final long _tmpDueAtMs;
            _tmpDueAtMs = _cursor.getLong(_cursorIndexOfDueAtMs);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final String _tmpWorkManagerId;
            _tmpWorkManagerId = _cursor.getString(_cursorIndexOfWorkManagerId);
            final long _tmpCreatedAtMs;
            _tmpCreatedAtMs = _cursor.getLong(_cursorIndexOfCreatedAtMs);
            _item = new ActionItemEntity(_tmpItemId,_tmpTitle,_tmpPriority,_tmpDueAtMs,_tmpIsDone,_tmpWorkManagerId,_tmpCreatedAtMs);
            _result.add(_item);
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
  public Object getItemById(final String itemId,
      final Continuation<? super ActionItemEntity> $completion) {
    final String _sql = "SELECT * FROM action_items WHERE item_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, itemId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ActionItemEntity>() {
      @Override
      @Nullable
      public ActionItemEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfItemId = CursorUtil.getColumnIndexOrThrow(_cursor, "item_id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfDueAtMs = CursorUtil.getColumnIndexOrThrow(_cursor, "due_at_ms");
          final int _cursorIndexOfIsDone = CursorUtil.getColumnIndexOrThrow(_cursor, "is_done");
          final int _cursorIndexOfWorkManagerId = CursorUtil.getColumnIndexOrThrow(_cursor, "work_manager_id");
          final int _cursorIndexOfCreatedAtMs = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at_ms");
          final ActionItemEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpItemId;
            _tmpItemId = _cursor.getString(_cursorIndexOfItemId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpPriority;
            _tmpPriority = _cursor.getString(_cursorIndexOfPriority);
            final long _tmpDueAtMs;
            _tmpDueAtMs = _cursor.getLong(_cursorIndexOfDueAtMs);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final String _tmpWorkManagerId;
            _tmpWorkManagerId = _cursor.getString(_cursorIndexOfWorkManagerId);
            final long _tmpCreatedAtMs;
            _tmpCreatedAtMs = _cursor.getLong(_cursorIndexOfCreatedAtMs);
            _result = new ActionItemEntity(_tmpItemId,_tmpTitle,_tmpPriority,_tmpDueAtMs,_tmpIsDone,_tmpWorkManagerId,_tmpCreatedAtMs);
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
