package com.paradiseview.hotel.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.paradiseview.hotel.data.model.Hotel;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class HotelDao_Impl implements HotelDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Hotel> __insertionAdapterOfHotel;

  public HotelDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfHotel = new EntityInsertionAdapter<Hotel>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `hotels` (`id`,`name`,`location`,`pricePerNight`,`rating`,`category`,`imageResName`,`isAvailable`,`amenities`,`description`,`galleryImages`,`checkInTime`,`checkOutTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Hotel entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getLocation() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getLocation());
        }
        statement.bindLong(4, entity.getPricePerNight());
        statement.bindDouble(5, entity.getRating());
        if (entity.getCategory() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getCategory());
        }
        if (entity.getImageResName() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getImageResName());
        }
        final int _tmp = entity.isAvailable() ? 1 : 0;
        statement.bindLong(8, _tmp);
        if (entity.getAmenities() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAmenities());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getDescription());
        }
        if (entity.getGalleryImages() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getGalleryImages());
        }
        if (entity.getCheckInTime() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getCheckInTime());
        }
        if (entity.getCheckOutTime() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getCheckOutTime());
        }
      }
    };
  }

  @Override
  public Object insertAll(final List<Hotel> hotels, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfHotel.insert(hotels);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final Hotel hotel, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfHotel.insert(hotel);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<Hotel>> getAllHotels() {
    final String _sql = "SELECT * FROM hotels";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"hotels"}, false, new Callable<List<Hotel>>() {
      @Override
      @Nullable
      public List<Hotel> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerNight");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "imageResName");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfAmenities = CursorUtil.getColumnIndexOrThrow(_cursor, "amenities");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfGalleryImages = CursorUtil.getColumnIndexOrThrow(_cursor, "galleryImages");
          final int _cursorIndexOfCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInTime");
          final int _cursorIndexOfCheckOutTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkOutTime");
          final List<Hotel> _result = new ArrayList<Hotel>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Hotel _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final int _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getInt(_cursorIndexOfPricePerNight);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpImageResName;
            if (_cursor.isNull(_cursorIndexOfImageResName)) {
              _tmpImageResName = null;
            } else {
              _tmpImageResName = _cursor.getString(_cursorIndexOfImageResName);
            }
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final String _tmpAmenities;
            if (_cursor.isNull(_cursorIndexOfAmenities)) {
              _tmpAmenities = null;
            } else {
              _tmpAmenities = _cursor.getString(_cursorIndexOfAmenities);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpGalleryImages;
            if (_cursor.isNull(_cursorIndexOfGalleryImages)) {
              _tmpGalleryImages = null;
            } else {
              _tmpGalleryImages = _cursor.getString(_cursorIndexOfGalleryImages);
            }
            final String _tmpCheckInTime;
            if (_cursor.isNull(_cursorIndexOfCheckInTime)) {
              _tmpCheckInTime = null;
            } else {
              _tmpCheckInTime = _cursor.getString(_cursorIndexOfCheckInTime);
            }
            final String _tmpCheckOutTime;
            if (_cursor.isNull(_cursorIndexOfCheckOutTime)) {
              _tmpCheckOutTime = null;
            } else {
              _tmpCheckOutTime = _cursor.getString(_cursorIndexOfCheckOutTime);
            }
            _item = new Hotel(_tmpId,_tmpName,_tmpLocation,_tmpPricePerNight,_tmpRating,_tmpCategory,_tmpImageResName,_tmpIsAvailable,_tmpAmenities,_tmpDescription,_tmpGalleryImages,_tmpCheckInTime,_tmpCheckOutTime);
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
  public LiveData<List<Hotel>> getHotelsByCategory(final String category) {
    final String _sql = "SELECT * FROM hotels WHERE category = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (category == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, category);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"hotels"}, false, new Callable<List<Hotel>>() {
      @Override
      @Nullable
      public List<Hotel> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerNight");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "imageResName");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfAmenities = CursorUtil.getColumnIndexOrThrow(_cursor, "amenities");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfGalleryImages = CursorUtil.getColumnIndexOrThrow(_cursor, "galleryImages");
          final int _cursorIndexOfCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInTime");
          final int _cursorIndexOfCheckOutTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkOutTime");
          final List<Hotel> _result = new ArrayList<Hotel>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Hotel _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final int _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getInt(_cursorIndexOfPricePerNight);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpImageResName;
            if (_cursor.isNull(_cursorIndexOfImageResName)) {
              _tmpImageResName = null;
            } else {
              _tmpImageResName = _cursor.getString(_cursorIndexOfImageResName);
            }
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final String _tmpAmenities;
            if (_cursor.isNull(_cursorIndexOfAmenities)) {
              _tmpAmenities = null;
            } else {
              _tmpAmenities = _cursor.getString(_cursorIndexOfAmenities);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpGalleryImages;
            if (_cursor.isNull(_cursorIndexOfGalleryImages)) {
              _tmpGalleryImages = null;
            } else {
              _tmpGalleryImages = _cursor.getString(_cursorIndexOfGalleryImages);
            }
            final String _tmpCheckInTime;
            if (_cursor.isNull(_cursorIndexOfCheckInTime)) {
              _tmpCheckInTime = null;
            } else {
              _tmpCheckInTime = _cursor.getString(_cursorIndexOfCheckInTime);
            }
            final String _tmpCheckOutTime;
            if (_cursor.isNull(_cursorIndexOfCheckOutTime)) {
              _tmpCheckOutTime = null;
            } else {
              _tmpCheckOutTime = _cursor.getString(_cursorIndexOfCheckOutTime);
            }
            _item = new Hotel(_tmpId,_tmpName,_tmpLocation,_tmpPricePerNight,_tmpRating,_tmpCategory,_tmpImageResName,_tmpIsAvailable,_tmpAmenities,_tmpDescription,_tmpGalleryImages,_tmpCheckInTime,_tmpCheckOutTime);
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
  public LiveData<List<Hotel>> searchHotels(final String query) {
    final String _sql = "SELECT * FROM hotels WHERE name LIKE '%' || ? || '%' OR location LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 2;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"hotels"}, false, new Callable<List<Hotel>>() {
      @Override
      @Nullable
      public List<Hotel> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerNight");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "imageResName");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfAmenities = CursorUtil.getColumnIndexOrThrow(_cursor, "amenities");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfGalleryImages = CursorUtil.getColumnIndexOrThrow(_cursor, "galleryImages");
          final int _cursorIndexOfCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInTime");
          final int _cursorIndexOfCheckOutTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkOutTime");
          final List<Hotel> _result = new ArrayList<Hotel>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Hotel _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final int _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getInt(_cursorIndexOfPricePerNight);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpImageResName;
            if (_cursor.isNull(_cursorIndexOfImageResName)) {
              _tmpImageResName = null;
            } else {
              _tmpImageResName = _cursor.getString(_cursorIndexOfImageResName);
            }
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final String _tmpAmenities;
            if (_cursor.isNull(_cursorIndexOfAmenities)) {
              _tmpAmenities = null;
            } else {
              _tmpAmenities = _cursor.getString(_cursorIndexOfAmenities);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpGalleryImages;
            if (_cursor.isNull(_cursorIndexOfGalleryImages)) {
              _tmpGalleryImages = null;
            } else {
              _tmpGalleryImages = _cursor.getString(_cursorIndexOfGalleryImages);
            }
            final String _tmpCheckInTime;
            if (_cursor.isNull(_cursorIndexOfCheckInTime)) {
              _tmpCheckInTime = null;
            } else {
              _tmpCheckInTime = _cursor.getString(_cursorIndexOfCheckInTime);
            }
            final String _tmpCheckOutTime;
            if (_cursor.isNull(_cursorIndexOfCheckOutTime)) {
              _tmpCheckOutTime = null;
            } else {
              _tmpCheckOutTime = _cursor.getString(_cursorIndexOfCheckOutTime);
            }
            _item = new Hotel(_tmpId,_tmpName,_tmpLocation,_tmpPricePerNight,_tmpRating,_tmpCategory,_tmpImageResName,_tmpIsAvailable,_tmpAmenities,_tmpDescription,_tmpGalleryImages,_tmpCheckInTime,_tmpCheckOutTime);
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
  public Object getHotelById(final String hotelId, final Continuation<? super Hotel> $completion) {
    final String _sql = "SELECT * FROM hotels WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (hotelId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, hotelId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Hotel>() {
      @Override
      @Nullable
      public Hotel call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfPricePerNight = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerNight");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageResName = CursorUtil.getColumnIndexOrThrow(_cursor, "imageResName");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfAmenities = CursorUtil.getColumnIndexOrThrow(_cursor, "amenities");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfGalleryImages = CursorUtil.getColumnIndexOrThrow(_cursor, "galleryImages");
          final int _cursorIndexOfCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkInTime");
          final int _cursorIndexOfCheckOutTime = CursorUtil.getColumnIndexOrThrow(_cursor, "checkOutTime");
          final Hotel _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final int _tmpPricePerNight;
            _tmpPricePerNight = _cursor.getInt(_cursorIndexOfPricePerNight);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpImageResName;
            if (_cursor.isNull(_cursorIndexOfImageResName)) {
              _tmpImageResName = null;
            } else {
              _tmpImageResName = _cursor.getString(_cursorIndexOfImageResName);
            }
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final String _tmpAmenities;
            if (_cursor.isNull(_cursorIndexOfAmenities)) {
              _tmpAmenities = null;
            } else {
              _tmpAmenities = _cursor.getString(_cursorIndexOfAmenities);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpGalleryImages;
            if (_cursor.isNull(_cursorIndexOfGalleryImages)) {
              _tmpGalleryImages = null;
            } else {
              _tmpGalleryImages = _cursor.getString(_cursorIndexOfGalleryImages);
            }
            final String _tmpCheckInTime;
            if (_cursor.isNull(_cursorIndexOfCheckInTime)) {
              _tmpCheckInTime = null;
            } else {
              _tmpCheckInTime = _cursor.getString(_cursorIndexOfCheckInTime);
            }
            final String _tmpCheckOutTime;
            if (_cursor.isNull(_cursorIndexOfCheckOutTime)) {
              _tmpCheckOutTime = null;
            } else {
              _tmpCheckOutTime = _cursor.getString(_cursorIndexOfCheckOutTime);
            }
            _result = new Hotel(_tmpId,_tmpName,_tmpLocation,_tmpPricePerNight,_tmpRating,_tmpCategory,_tmpImageResName,_tmpIsAvailable,_tmpAmenities,_tmpDescription,_tmpGalleryImages,_tmpCheckInTime,_tmpCheckOutTime);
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

  @Override
  public Object getCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM hotels";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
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
