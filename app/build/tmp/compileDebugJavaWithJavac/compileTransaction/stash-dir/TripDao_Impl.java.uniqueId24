package com.travelcompanion.database.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.travelcompanion.database.entities.Trip;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class TripDao_Impl implements TripDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Trip> __insertionAdapterOfTrip;

  private final EntityDeletionOrUpdateAdapter<Trip> __deletionAdapterOfTrip;

  private final EntityDeletionOrUpdateAdapter<Trip> __updateAdapterOfTrip;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSpent;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public TripDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTrip = new EntityInsertionAdapter<Trip>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `trips` (`id`,`destination`,`start_date`,`end_date`,`budget`,`spent`,`trip_type`,`transportation`,`accommodation`,`notes`,`needs_wifi`,`needs_parking`,`breakfast_included`,`pet_friendly`,`image_path`,`created_at`,`updated_at`,`status`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Trip entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getDestination() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getDestination());
        }
        statement.bindLong(3, entity.getStartDate());
        statement.bindLong(4, entity.getEndDate());
        statement.bindDouble(5, entity.getBudget());
        statement.bindDouble(6, entity.getSpent());
        if (entity.getTripType() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getTripType());
        }
        if (entity.getTransportation() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getTransportation());
        }
        if (entity.getAccommodation() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAccommodation());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getNotes());
        }
        final int _tmp = entity.isNeedsWifi() ? 1 : 0;
        statement.bindLong(11, _tmp);
        final int _tmp_1 = entity.isNeedsParking() ? 1 : 0;
        statement.bindLong(12, _tmp_1);
        final int _tmp_2 = entity.isBreakfastIncluded() ? 1 : 0;
        statement.bindLong(13, _tmp_2);
        final int _tmp_3 = entity.isPetFriendly() ? 1 : 0;
        statement.bindLong(14, _tmp_3);
        if (entity.getImagePath() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getImagePath());
        }
        statement.bindLong(16, entity.getCreatedAt());
        statement.bindLong(17, entity.getUpdatedAt());
        if (entity.getStatus() == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.getStatus());
        }
      }
    };
    this.__deletionAdapterOfTrip = new EntityDeletionOrUpdateAdapter<Trip>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `trips` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Trip entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfTrip = new EntityDeletionOrUpdateAdapter<Trip>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `trips` SET `id` = ?,`destination` = ?,`start_date` = ?,`end_date` = ?,`budget` = ?,`spent` = ?,`trip_type` = ?,`transportation` = ?,`accommodation` = ?,`notes` = ?,`needs_wifi` = ?,`needs_parking` = ?,`breakfast_included` = ?,`pet_friendly` = ?,`image_path` = ?,`created_at` = ?,`updated_at` = ?,`status` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Trip entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getDestination() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getDestination());
        }
        statement.bindLong(3, entity.getStartDate());
        statement.bindLong(4, entity.getEndDate());
        statement.bindDouble(5, entity.getBudget());
        statement.bindDouble(6, entity.getSpent());
        if (entity.getTripType() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getTripType());
        }
        if (entity.getTransportation() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getTransportation());
        }
        if (entity.getAccommodation() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAccommodation());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getNotes());
        }
        final int _tmp = entity.isNeedsWifi() ? 1 : 0;
        statement.bindLong(11, _tmp);
        final int _tmp_1 = entity.isNeedsParking() ? 1 : 0;
        statement.bindLong(12, _tmp_1);
        final int _tmp_2 = entity.isBreakfastIncluded() ? 1 : 0;
        statement.bindLong(13, _tmp_2);
        final int _tmp_3 = entity.isPetFriendly() ? 1 : 0;
        statement.bindLong(14, _tmp_3);
        if (entity.getImagePath() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getImagePath());
        }
        statement.bindLong(16, entity.getCreatedAt());
        statement.bindLong(17, entity.getUpdatedAt());
        if (entity.getStatus() == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.getStatus());
        }
        statement.bindLong(19, entity.getId());
      }
    };
    this.__preparedStmtOfUpdateStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE trips SET status = ?, updated_at = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateSpent = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE trips SET spent = ?, updated_at = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM trips WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM trips";
        return _query;
      }
    };
  }

  @Override
  public long insert(final Trip trip) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfTrip.insertAndReturnId(trip);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public long[] insertAll(final Trip... trips) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long[] _result = __insertionAdapterOfTrip.insertAndReturnIdsArray(trips);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Trip trip) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfTrip.handle(trip);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Trip trip) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfTrip.handle(trip);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateStatus(final long tripId, final String status, final long updatedAt) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStatus.acquire();
    int _argIndex = 1;
    if (status == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, status);
    }
    _argIndex = 2;
    _stmt.bindLong(_argIndex, updatedAt);
    _argIndex = 3;
    _stmt.bindLong(_argIndex, tripId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfUpdateStatus.release(_stmt);
    }
  }

  @Override
  public void updateSpent(final long tripId, final double spent, final long updatedAt) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSpent.acquire();
    int _argIndex = 1;
    _stmt.bindDouble(_argIndex, spent);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, updatedAt);
    _argIndex = 3;
    _stmt.bindLong(_argIndex, tripId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfUpdateSpent.release(_stmt);
    }
  }

  @Override
  public void deleteById(final long tripId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, tripId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteById.release(_stmt);
    }
  }

  @Override
  public void deleteAll() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAll.acquire();
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteAll.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Trip>> getAllTrips() {
    final String _sql = "SELECT * FROM trips ORDER BY start_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public List<Trip> getAllTripsSync() {
    final String _sql = "SELECT * FROM trips ORDER BY start_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
      final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
      final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
      final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
      final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
      final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
      final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
      final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
      final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
      final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
      final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
      final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
      final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
      final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
      final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Trip _item;
        _item = new Trip();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpDestination;
        if (_cursor.isNull(_cursorIndexOfDestination)) {
          _tmpDestination = null;
        } else {
          _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
        }
        _item.setDestination(_tmpDestination);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _item.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _item.setEndDate(_tmpEndDate);
        final double _tmpBudget;
        _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
        _item.setBudget(_tmpBudget);
        final double _tmpSpent;
        _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
        _item.setSpent(_tmpSpent);
        final String _tmpTripType;
        if (_cursor.isNull(_cursorIndexOfTripType)) {
          _tmpTripType = null;
        } else {
          _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
        }
        _item.setTripType(_tmpTripType);
        final String _tmpTransportation;
        if (_cursor.isNull(_cursorIndexOfTransportation)) {
          _tmpTransportation = null;
        } else {
          _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
        }
        _item.setTransportation(_tmpTransportation);
        final String _tmpAccommodation;
        if (_cursor.isNull(_cursorIndexOfAccommodation)) {
          _tmpAccommodation = null;
        } else {
          _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
        }
        _item.setAccommodation(_tmpAccommodation);
        final String _tmpNotes;
        if (_cursor.isNull(_cursorIndexOfNotes)) {
          _tmpNotes = null;
        } else {
          _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
        }
        _item.setNotes(_tmpNotes);
        final boolean _tmpNeedsWifi;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
        _tmpNeedsWifi = _tmp != 0;
        _item.setNeedsWifi(_tmpNeedsWifi);
        final boolean _tmpNeedsParking;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
        _tmpNeedsParking = _tmp_1 != 0;
        _item.setNeedsParking(_tmpNeedsParking);
        final boolean _tmpBreakfastIncluded;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
        _tmpBreakfastIncluded = _tmp_2 != 0;
        _item.setBreakfastIncluded(_tmpBreakfastIncluded);
        final boolean _tmpPetFriendly;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
        _tmpPetFriendly = _tmp_3 != 0;
        _item.setPetFriendly(_tmpPetFriendly);
        final String _tmpImagePath;
        if (_cursor.isNull(_cursorIndexOfImagePath)) {
          _tmpImagePath = null;
        } else {
          _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
        }
        _item.setImagePath(_tmpImagePath);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item.setCreatedAt(_tmpCreatedAt);
        final long _tmpUpdatedAt;
        _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
        _item.setUpdatedAt(_tmpUpdatedAt);
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        _item.setStatus(_tmpStatus);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<Trip> getTripById(final long tripId) {
    final String _sql = "SELECT * FROM trips WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<Trip>() {
      @Override
      @Nullable
      public Trip call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final Trip _result;
          if (_cursor.moveToFirst()) {
            _result = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _result.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _result.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _result.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _result.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _result.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _result.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _result.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _result.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _result.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _result.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _result.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _result.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _result.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _result.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _result.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _result.setStatus(_tmpStatus);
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
  public Trip getTripByIdSync(final long tripId) {
    final String _sql = "SELECT * FROM trips WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
      final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
      final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
      final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
      final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
      final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
      final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
      final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
      final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
      final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
      final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
      final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
      final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
      final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
      final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final Trip _result;
      if (_cursor.moveToFirst()) {
        _result = new Trip();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpDestination;
        if (_cursor.isNull(_cursorIndexOfDestination)) {
          _tmpDestination = null;
        } else {
          _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
        }
        _result.setDestination(_tmpDestination);
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        _result.setStartDate(_tmpStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        _result.setEndDate(_tmpEndDate);
        final double _tmpBudget;
        _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
        _result.setBudget(_tmpBudget);
        final double _tmpSpent;
        _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
        _result.setSpent(_tmpSpent);
        final String _tmpTripType;
        if (_cursor.isNull(_cursorIndexOfTripType)) {
          _tmpTripType = null;
        } else {
          _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
        }
        _result.setTripType(_tmpTripType);
        final String _tmpTransportation;
        if (_cursor.isNull(_cursorIndexOfTransportation)) {
          _tmpTransportation = null;
        } else {
          _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
        }
        _result.setTransportation(_tmpTransportation);
        final String _tmpAccommodation;
        if (_cursor.isNull(_cursorIndexOfAccommodation)) {
          _tmpAccommodation = null;
        } else {
          _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
        }
        _result.setAccommodation(_tmpAccommodation);
        final String _tmpNotes;
        if (_cursor.isNull(_cursorIndexOfNotes)) {
          _tmpNotes = null;
        } else {
          _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
        }
        _result.setNotes(_tmpNotes);
        final boolean _tmpNeedsWifi;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
        _tmpNeedsWifi = _tmp != 0;
        _result.setNeedsWifi(_tmpNeedsWifi);
        final boolean _tmpNeedsParking;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
        _tmpNeedsParking = _tmp_1 != 0;
        _result.setNeedsParking(_tmpNeedsParking);
        final boolean _tmpBreakfastIncluded;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
        _tmpBreakfastIncluded = _tmp_2 != 0;
        _result.setBreakfastIncluded(_tmpBreakfastIncluded);
        final boolean _tmpPetFriendly;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
        _tmpPetFriendly = _tmp_3 != 0;
        _result.setPetFriendly(_tmpPetFriendly);
        final String _tmpImagePath;
        if (_cursor.isNull(_cursorIndexOfImagePath)) {
          _tmpImagePath = null;
        } else {
          _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
        }
        _result.setImagePath(_tmpImagePath);
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result.setCreatedAt(_tmpCreatedAt);
        final long _tmpUpdatedAt;
        _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
        _result.setUpdatedAt(_tmpUpdatedAt);
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        _result.setStatus(_tmpStatus);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<Trip>> getUpcomingTrips(final long currentTime) {
    final String _sql = "SELECT * FROM trips WHERE start_date > ? AND status != 'cancelled' ORDER BY start_date ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTime);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<List<Trip>> getOngoingTrips(final long currentTime) {
    final String _sql = "SELECT * FROM trips WHERE start_date <= ? AND end_date >= ? AND status != 'cancelled' ORDER BY start_date ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTime);
    _argIndex = 2;
    _statement.bindLong(_argIndex, currentTime);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<List<Trip>> getCompletedTrips(final long currentTime) {
    final String _sql = "SELECT * FROM trips WHERE end_date < ? OR status = 'completed' ORDER BY end_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTime);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<List<Trip>> getTripsByStatus(final String status) {
    final String _sql = "SELECT * FROM trips WHERE status = ? ORDER BY start_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (status == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, status);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<List<Trip>> searchTrips(final String query) {
    final String _sql = "SELECT * FROM trips WHERE destination LIKE '%' || ? || '%' ORDER BY start_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<List<Trip>> getTripsInDateRange(final long startDate, final long endDate) {
    final String _sql = "SELECT * FROM trips WHERE start_date >= ? AND end_date <= ? ORDER BY start_date ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startDate);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endDate);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<List<Trip>> getTripsByType(final String tripType) {
    final String _sql = "SELECT * FROM trips WHERE trip_type = ? ORDER BY start_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (tripType == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, tripType);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public int getTripCount() {
    final String _sql = "SELECT COUNT(*) FROM trips";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public double getTotalBudget() {
    final String _sql = "SELECT SUM(budget) FROM trips";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final double _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getDouble(0);
      } else {
        _result = 0.0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public double getTotalSpent() {
    final String _sql = "SELECT SUM(spent) FROM trips";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final double _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getDouble(0);
      } else {
        _result = 0.0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<Trip>> getTripsByBudgetDesc() {
    final String _sql = "SELECT * FROM trips ORDER BY budget DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<List<Trip>> getTripsByBudgetAsc() {
    final String _sql = "SELECT * FROM trips ORDER BY budget ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<List<Trip>> getTripsByDestinationAsc() {
    final String _sql = "SELECT * FROM trips ORDER BY destination ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<List<Trip>> getTripsByDestinationDesc() {
    final String _sql = "SELECT * FROM trips ORDER BY destination DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<List<Trip>>() {
      @Override
      @Nullable
      public List<Trip> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Trip> _result = new ArrayList<Trip>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Trip _item;
            _item = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _item.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _item.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _item.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _item.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _item.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _item.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _item.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _item.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _item.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _item.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _item.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _item.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _item.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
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
  public LiveData<Trip> getNextUpcomingTrip(final long currentTime) {
    final String _sql = "SELECT * FROM trips WHERE start_date > ? AND status != 'cancelled' ORDER BY start_date ASC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTime);
    return __db.getInvalidationTracker().createLiveData(new String[] {"trips"}, false, new Callable<Trip>() {
      @Override
      @Nullable
      public Trip call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDestination = CursorUtil.getColumnIndexOrThrow(_cursor, "destination");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "start_date");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date");
          final int _cursorIndexOfBudget = CursorUtil.getColumnIndexOrThrow(_cursor, "budget");
          final int _cursorIndexOfSpent = CursorUtil.getColumnIndexOrThrow(_cursor, "spent");
          final int _cursorIndexOfTripType = CursorUtil.getColumnIndexOrThrow(_cursor, "trip_type");
          final int _cursorIndexOfTransportation = CursorUtil.getColumnIndexOrThrow(_cursor, "transportation");
          final int _cursorIndexOfAccommodation = CursorUtil.getColumnIndexOrThrow(_cursor, "accommodation");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfNeedsWifi = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_wifi");
          final int _cursorIndexOfNeedsParking = CursorUtil.getColumnIndexOrThrow(_cursor, "needs_parking");
          final int _cursorIndexOfBreakfastIncluded = CursorUtil.getColumnIndexOrThrow(_cursor, "breakfast_included");
          final int _cursorIndexOfPetFriendly = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_friendly");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "image_path");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final Trip _result;
          if (_cursor.moveToFirst()) {
            _result = new Trip();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _result.setId(_tmpId);
            final String _tmpDestination;
            if (_cursor.isNull(_cursorIndexOfDestination)) {
              _tmpDestination = null;
            } else {
              _tmpDestination = _cursor.getString(_cursorIndexOfDestination);
            }
            _result.setDestination(_tmpDestination);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            _result.setStartDate(_tmpStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            _result.setEndDate(_tmpEndDate);
            final double _tmpBudget;
            _tmpBudget = _cursor.getDouble(_cursorIndexOfBudget);
            _result.setBudget(_tmpBudget);
            final double _tmpSpent;
            _tmpSpent = _cursor.getDouble(_cursorIndexOfSpent);
            _result.setSpent(_tmpSpent);
            final String _tmpTripType;
            if (_cursor.isNull(_cursorIndexOfTripType)) {
              _tmpTripType = null;
            } else {
              _tmpTripType = _cursor.getString(_cursorIndexOfTripType);
            }
            _result.setTripType(_tmpTripType);
            final String _tmpTransportation;
            if (_cursor.isNull(_cursorIndexOfTransportation)) {
              _tmpTransportation = null;
            } else {
              _tmpTransportation = _cursor.getString(_cursorIndexOfTransportation);
            }
            _result.setTransportation(_tmpTransportation);
            final String _tmpAccommodation;
            if (_cursor.isNull(_cursorIndexOfAccommodation)) {
              _tmpAccommodation = null;
            } else {
              _tmpAccommodation = _cursor.getString(_cursorIndexOfAccommodation);
            }
            _result.setAccommodation(_tmpAccommodation);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _result.setNotes(_tmpNotes);
            final boolean _tmpNeedsWifi;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfNeedsWifi);
            _tmpNeedsWifi = _tmp != 0;
            _result.setNeedsWifi(_tmpNeedsWifi);
            final boolean _tmpNeedsParking;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfNeedsParking);
            _tmpNeedsParking = _tmp_1 != 0;
            _result.setNeedsParking(_tmpNeedsParking);
            final boolean _tmpBreakfastIncluded;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfBreakfastIncluded);
            _tmpBreakfastIncluded = _tmp_2 != 0;
            _result.setBreakfastIncluded(_tmpBreakfastIncluded);
            final boolean _tmpPetFriendly;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfPetFriendly);
            _tmpPetFriendly = _tmp_3 != 0;
            _result.setPetFriendly(_tmpPetFriendly);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            _result.setImagePath(_tmpImagePath);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result.setCreatedAt(_tmpCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result.setUpdatedAt(_tmpUpdatedAt);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _result.setStatus(_tmpStatus);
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
  public boolean tripExists(final long tripId) {
    final String _sql = "SELECT EXISTS(SELECT 1 FROM trips WHERE id = ?)";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final boolean _result;
      if (_cursor.moveToFirst()) {
        final int _tmp;
        _tmp = _cursor.getInt(0);
        _result = _tmp != 0;
      } else {
        _result = false;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
