package com.example.fipegarage.data.db;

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
public final class SavedCarDao_Impl implements SavedCarDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SavedCarEntity> __insertionAdapterOfSavedCarEntity;

  private final EntityDeletionOrUpdateAdapter<SavedCarEntity> __deletionAdapterOfSavedCarEntity;

  private final EntityDeletionOrUpdateAdapter<SavedCarEntity> __updateAdapterOfSavedCarEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateNotes;

  public SavedCarDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSavedCarEntity = new EntityInsertionAdapter<SavedCarEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `saved_cars` (`id`,`brandName`,`modelName`,`yearLabel`,`fuel`,`fipeCode`,`fipePrice`,`quotedAt`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SavedCarEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getBrandName());
        statement.bindString(3, entity.getModelName());
        statement.bindString(4, entity.getYearLabel());
        statement.bindString(5, entity.getFuel());
        statement.bindString(6, entity.getFipeCode());
        statement.bindString(7, entity.getFipePrice());
        statement.bindLong(8, entity.getQuotedAt());
        statement.bindString(9, entity.getNotes());
      }
    };
    this.__deletionAdapterOfSavedCarEntity = new EntityDeletionOrUpdateAdapter<SavedCarEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `saved_cars` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SavedCarEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfSavedCarEntity = new EntityDeletionOrUpdateAdapter<SavedCarEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `saved_cars` SET `id` = ?,`brandName` = ?,`modelName` = ?,`yearLabel` = ?,`fuel` = ?,`fipeCode` = ?,`fipePrice` = ?,`quotedAt` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SavedCarEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getBrandName());
        statement.bindString(3, entity.getModelName());
        statement.bindString(4, entity.getYearLabel());
        statement.bindString(5, entity.getFuel());
        statement.bindString(6, entity.getFipeCode());
        statement.bindString(7, entity.getFipePrice());
        statement.bindLong(8, entity.getQuotedAt());
        statement.bindString(9, entity.getNotes());
        statement.bindLong(10, entity.getId());
      }
    };
    this.__preparedStmtOfUpdateNotes = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE saved_cars SET notes = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final SavedCarEntity entity, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSavedCarEntity.insert(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final SavedCarEntity entity, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfSavedCarEntity.handle(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final SavedCarEntity entity, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSavedCarEntity.handle(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateNotes(final long id, final String notes,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateNotes.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, notes);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfUpdateNotes.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SavedCarEntity>> observeAll() {
    final String _sql = "SELECT * FROM saved_cars ORDER BY quotedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"saved_cars"}, new Callable<List<SavedCarEntity>>() {
      @Override
      @NonNull
      public List<SavedCarEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBrandName = CursorUtil.getColumnIndexOrThrow(_cursor, "brandName");
          final int _cursorIndexOfModelName = CursorUtil.getColumnIndexOrThrow(_cursor, "modelName");
          final int _cursorIndexOfYearLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "yearLabel");
          final int _cursorIndexOfFuel = CursorUtil.getColumnIndexOrThrow(_cursor, "fuel");
          final int _cursorIndexOfFipeCode = CursorUtil.getColumnIndexOrThrow(_cursor, "fipeCode");
          final int _cursorIndexOfFipePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "fipePrice");
          final int _cursorIndexOfQuotedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "quotedAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SavedCarEntity> _result = new ArrayList<SavedCarEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SavedCarEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpBrandName;
            _tmpBrandName = _cursor.getString(_cursorIndexOfBrandName);
            final String _tmpModelName;
            _tmpModelName = _cursor.getString(_cursorIndexOfModelName);
            final String _tmpYearLabel;
            _tmpYearLabel = _cursor.getString(_cursorIndexOfYearLabel);
            final String _tmpFuel;
            _tmpFuel = _cursor.getString(_cursorIndexOfFuel);
            final String _tmpFipeCode;
            _tmpFipeCode = _cursor.getString(_cursorIndexOfFipeCode);
            final String _tmpFipePrice;
            _tmpFipePrice = _cursor.getString(_cursorIndexOfFipePrice);
            final long _tmpQuotedAt;
            _tmpQuotedAt = _cursor.getLong(_cursorIndexOfQuotedAt);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SavedCarEntity(_tmpId,_tmpBrandName,_tmpModelName,_tmpYearLabel,_tmpFuel,_tmpFipeCode,_tmpFipePrice,_tmpQuotedAt,_tmpNotes);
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
  public Object getById(final long id, final Continuation<? super SavedCarEntity> $completion) {
    final String _sql = "SELECT * FROM saved_cars WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SavedCarEntity>() {
      @Override
      @Nullable
      public SavedCarEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBrandName = CursorUtil.getColumnIndexOrThrow(_cursor, "brandName");
          final int _cursorIndexOfModelName = CursorUtil.getColumnIndexOrThrow(_cursor, "modelName");
          final int _cursorIndexOfYearLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "yearLabel");
          final int _cursorIndexOfFuel = CursorUtil.getColumnIndexOrThrow(_cursor, "fuel");
          final int _cursorIndexOfFipeCode = CursorUtil.getColumnIndexOrThrow(_cursor, "fipeCode");
          final int _cursorIndexOfFipePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "fipePrice");
          final int _cursorIndexOfQuotedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "quotedAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final SavedCarEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpBrandName;
            _tmpBrandName = _cursor.getString(_cursorIndexOfBrandName);
            final String _tmpModelName;
            _tmpModelName = _cursor.getString(_cursorIndexOfModelName);
            final String _tmpYearLabel;
            _tmpYearLabel = _cursor.getString(_cursorIndexOfYearLabel);
            final String _tmpFuel;
            _tmpFuel = _cursor.getString(_cursorIndexOfFuel);
            final String _tmpFipeCode;
            _tmpFipeCode = _cursor.getString(_cursorIndexOfFipeCode);
            final String _tmpFipePrice;
            _tmpFipePrice = _cursor.getString(_cursorIndexOfFipePrice);
            final long _tmpQuotedAt;
            _tmpQuotedAt = _cursor.getLong(_cursorIndexOfQuotedAt);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new SavedCarEntity(_tmpId,_tmpBrandName,_tmpModelName,_tmpYearLabel,_tmpFuel,_tmpFipeCode,_tmpFipePrice,_tmpQuotedAt,_tmpNotes);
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
