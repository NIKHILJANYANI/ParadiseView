package com.paradiseview.hotel.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.paradiseview.hotel.data.model.Booking;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class BookingDao_Impl implements BookingDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Booking> __insertionAdapterOfBooking;

  private final EntityDeletionOrUpdateAdapter<Booking> __deletionAdapterOfBooking;

  private final EntityDeletionOrUpdateAdapter<Booking> __updateAdapterOfBooking;

  private final SharedSQLiteStatement __preparedStmtOfMarkAsPaid;

  public BookingDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBooking = new EntityInsertionAdapter<Booking>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `bookings` (`id`,`userId`,`hotelId`,`hotelName`,`hotelImageResName`,`pricePerNight`,`rating`,`checkIn`,`checkOut`,`isPaid`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Booking entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getUserId());
        }
        if (entity.getHotelId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getHotelId());
        }
        if (entity.getHotelName() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getHotelName());
        }
        if (entity.getHotelImageResName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getHotelImageResName());
        }
        statement.bindLong(6, entity.getPricePerNight());
        statement.bindDouble(7, entity.getRating());
        if (entity.getCheckIn() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getCheckIn());
        }
        if (entity.getCheckOut() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getCheckOut());
        }
        final int _tmp = entity.isPaid() ? 1 : 0;
        statement.bindLong(10, _tmp);
        statement.bindLong(11, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfBooking = new EntityDeletionOrUpdateAdapter<Booking>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `bookings` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Booking entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfBooking = new EntityDeletionOrUpdateAdapter<Booking>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `bookings` SET `id` = ?,`userId` = ?,`hotelId` = ?,`hotelName` = ?,`hotelImageResName` = ?,`pricePerNight` = ?,`rating` = ?,`checkIn` = ?,`checkOut` = ?,`isPaid` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Booking entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getUserId());
        }
        if (entity.getHotelId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getHotelId());
        }
        if (entity.getHotelName() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getHotelName());
        }
        if (entity.getHotelImageResName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getHotelImageResName());
        }
        statement.bindLong(6, entity.getPricePerNight());
        statement.bindDouble(7, entity.getRating());
        if (entity.getCheckIn() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getCheckIn());
        }
        if (entity.getCheckOut() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getCheckOut());
        }
        final int _tmp = entity.isPaid() ? 1 : 0;
        statement.bindLong(10, _tmp);
        statement.bindLong(11, entity.getCreatedAt());
        if (entity.getId() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getId());
        }
      }
    };
    this.__preparedStmtOfMarkAsPaid = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE bookings SET isPaid = 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final Booking booking, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBooking.insert(booking);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Booking booking, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfBooking.handle(booking);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Booking booking, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfBooking.handle(booking);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markAsPaid(final String bookingId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkAsPaid.acquire();
        int _argIndex = 1;
        if (bookingId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, bookingId);
        }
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
          __preparedStmtOfMarkAsPaid.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<Booking>> getBookingsByUser(final String userId) {
    final String _sql = "SELECT * FROM bookings WHERE userId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"bookings"}, false, new Callable<List<Booking>>() {
      @Override
      @Nullable
      public List<Booking> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfHotelId = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelId");
          final int _cursorIndexOfHotelName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelName");
          final int _cursorIndexOfHotelImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelImageResName");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerNight");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCheckIn = CursorUtil.getColumnIndexOrThrow(_cursor, "checkIn");
          final int _cursorIndexOfCheckOut = CursorUtil.getColumnIndexOrThrow(_cursor, "checkOut");
          final int _cursorIndexOfIsPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaid");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Booking> _result = new ArrayList<Booking>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Booking _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpHotelId;
            if (_cursor.isNull(_cursorIndexOfHotelId)) {
              _tmpHotelId = null;
            } else {
              _tmpHotelId = _cursor.getString(_cursorIndexOfHotelId);
            }
            final String _tmpHotelName;
            if (_cursor.isNull(_cursorIndexOfHotelName)) {
              _tmpHotelName = null;
            } else {
              _tmpHotelName = _cursor.getString(_cursorIndexOfHotelName);
            }
            final String _tmpHotelImageResName;
            if (_cursor.isNull(_cursorIndexOfHotelImageResName)) {
              _tmpHotelImageResName = null;
            } else {
              _tmpHotelImageResName = _cursor.getString(_cursorIndexOfHotelImageResName);
            }
            final int _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getInt(_cursorIndexOfPricePerNight);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpCheckIn;
            if (_cursor.isNull(_cursorIndexOfCheckIn)) {
              _tmpCheckIn = null;
            } else {
              _tmpCheckIn = _cursor.getString(_cursorIndexOfCheckIn);
            }
            final String _tmpCheckOut;
            if (_cursor.isNull(_cursorIndexOfCheckOut)) {
              _tmpCheckOut = null;
            } else {
              _tmpCheckOut = _cursor.getString(_cursorIndexOfCheckOut);
            }
            final boolean _tmpIsPaid;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPaid);
            _tmpIsPaid = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Booking(_tmpId,_tmpUserId,_tmpHotelId,_tmpHotelName,_tmpHotelImageResName,_tmpPricePerNight,_tmpRating,_tmpCheckIn,_tmpCheckOut,_tmpIsPaid,_tmpCreatedAt);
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
  public LiveData<List<Booking>> getPendingBookings(final String userId) {
    final String _sql = "SELECT * FROM bookings WHERE userId = ? AND isPaid = 0 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"bookings"}, false, new Callable<List<Booking>>() {
      @Override
      @Nullable
      public List<Booking> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfHotelId = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelId");
          final int _cursorIndexOfHotelName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelName");
          final int _cursorIndexOfHotelImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelImageResName");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerNight");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCheckIn = CursorUtil.getColumnIndexOrThrow(_cursor, "checkIn");
          final int _cursorIndexOfCheckOut = CursorUtil.getColumnIndexOrThrow(_cursor, "checkOut");
          final int _cursorIndexOfIsPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaid");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Booking> _result = new ArrayList<Booking>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Booking _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpHotelId;
            if (_cursor.isNull(_cursorIndexOfHotelId)) {
              _tmpHotelId = null;
            } else {
              _tmpHotelId = _cursor.getString(_cursorIndexOfHotelId);
            }
            final String _tmpHotelName;
            if (_cursor.isNull(_cursorIndexOfHotelName)) {
              _tmpHotelName = null;
            } else {
              _tmpHotelName = _cursor.getString(_cursorIndexOfHotelName);
            }
            final String _tmpHotelImageResName;
            if (_cursor.isNull(_cursorIndexOfHotelImageResName)) {
              _tmpHotelImageResName = null;
            } else {
              _tmpHotelImageResName = _cursor.getString(_cursorIndexOfHotelImageResName);
            }
            final int _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getInt(_cursorIndexOfPricePerNight);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpCheckIn;
            if (_cursor.isNull(_cursorIndexOfCheckIn)) {
              _tmpCheckIn = null;
            } else {
              _tmpCheckIn = _cursor.getString(_cursorIndexOfCheckIn);
            }
            final String _tmpCheckOut;
            if (_cursor.isNull(_cursorIndexOfCheckOut)) {
              _tmpCheckOut = null;
            } else {
              _tmpCheckOut = _cursor.getString(_cursorIndexOfCheckOut);
            }
            final boolean _tmpIsPaid;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPaid);
            _tmpIsPaid = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Booking(_tmpId,_tmpUserId,_tmpHotelId,_tmpHotelName,_tmpHotelImageResName,_tmpPricePerNight,_tmpRating,_tmpCheckIn,_tmpCheckOut,_tmpIsPaid,_tmpCreatedAt);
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
  public LiveData<List<Booking>> getPaidBookings(final String userId) {
    final String _sql = "SELECT * FROM bookings WHERE userId = ? AND isPaid = 1 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"bookings"}, false, new Callable<List<Booking>>() {
      @Override
      @Nullable
      public List<Booking> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfHotelId = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelId");
          final int _cursorIndexOfHotelName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelName");
          final int _cursorIndexOfHotelImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelImageResName");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerNight");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCheckIn = CursorUtil.getColumnIndexOrThrow(_cursor, "checkIn");
          final int _cursorIndexOfCheckOut = CursorUtil.getColumnIndexOrThrow(_cursor, "checkOut");
          final int _cursorIndexOfIsPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaid");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Booking> _result = new ArrayList<Booking>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Booking _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpHotelId;
            if (_cursor.isNull(_cursorIndexOfHotelId)) {
              _tmpHotelId = null;
            } else {
              _tmpHotelId = _cursor.getString(_cursorIndexOfHotelId);
            }
            final String _tmpHotelName;
            if (_cursor.isNull(_cursorIndexOfHotelName)) {
              _tmpHotelName = null;
            } else {
              _tmpHotelName = _cursor.getString(_cursorIndexOfHotelName);
            }
            final String _tmpHotelImageResName;
            if (_cursor.isNull(_cursorIndexOfHotelImageResName)) {
              _tmpHotelImageResName = null;
            } else {
              _tmpHotelImageResName = _cursor.getString(_cursorIndexOfHotelImageResName);
            }
            final int _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getInt(_cursorIndexOfPricePerNight);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpCheckIn;
            if (_cursor.isNull(_cursorIndexOfCheckIn)) {
              _tmpCheckIn = null;
            } else {
              _tmpCheckIn = _cursor.getString(_cursorIndexOfCheckIn);
            }
            final String _tmpCheckOut;
            if (_cursor.isNull(_cursorIndexOfCheckOut)) {
              _tmpCheckOut = null;
            } else {
              _tmpCheckOut = _cursor.getString(_cursorIndexOfCheckOut);
            }
            final boolean _tmpIsPaid;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPaid);
            _tmpIsPaid = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Booking(_tmpId,_tmpUserId,_tmpHotelId,_tmpHotelName,_tmpHotelImageResName,_tmpPricePerNight,_tmpRating,_tmpCheckIn,_tmpCheckOut,_tmpIsPaid,_tmpCreatedAt);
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
  public Object getBookingById(final String id, final Continuation<? super Booking> $completion) {
    final String _sql = "SELECT * FROM bookings WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Booking>() {
      @Override
      @Nullable
      public Booking call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfHotelId = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelId");
          final int _cursorIndexOfHotelName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelName");
          final int _cursorIndexOfHotelImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "hotelImageResName");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerNight");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCheckIn = CursorUtil.getColumnIndexOrThrow(_cursor, "checkIn");
          final int _cursorIndexOfCheckOut = CursorUtil.getColumnIndexOrThrow(_cursor, "checkOut");
          final int _cursorIndexOfIsPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaid");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final Booking _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpHotelId;
            if (_cursor.isNull(_cursorIndexOfHotelId)) {
              _tmpHotelId = null;
            } else {
              _tmpHotelId = _cursor.getString(_cursorIndexOfHotelId);
            }
            final String _tmpHotelName;
            if (_cursor.isNull(_cursorIndexOfHotelName)) {
              _tmpHotelName = null;
            } else {
              _tmpHotelName = _cursor.getString(_cursorIndexOfHotelName);
            }
            final String _tmpHotelImageResName;
            if (_cursor.isNull(_cursorIndexOfHotelImageResName)) {
              _tmpHotelImageResName = null;
            } else {
              _tmpHotelImageResName = _cursor.getString(_cursorIndexOfHotelImageResName);
            }
            final int _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getInt(_cursorIndexOfPricePerNight);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpCheckIn;
            if (_cursor.isNull(_cursorIndexOfCheckIn)) {
              _tmpCheckIn = null;
            } else {
              _tmpCheckIn = _cursor.getString(_cursorIndexOfCheckIn);
            }
            final String _tmpCheckOut;
            if (_cursor.isNull(_cursorIndexOfCheckOut)) {
              _tmpCheckOut = null;
            } else {
              _tmpCheckOut = _cursor.getString(_cursorIndexOfCheckOut);
            }
            final boolean _tmpIsPaid;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPaid);
            _tmpIsPaid = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new Booking(_tmpId,_tmpUserId,_tmpHotelId,_tmpHotelName,_tmpHotelImageResName,_tmpPricePerNight,_tmpRating,_tmpCheckIn,_tmpCheckOut,_tmpIsPaid,_tmpCreatedAt);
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
