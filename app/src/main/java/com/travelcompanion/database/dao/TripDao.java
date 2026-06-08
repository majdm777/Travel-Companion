package com.travelcompanion.database.dao;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.travelcompanion.database.entities.Trip;

import java.util.List;
@Dao
public interface TripDao {
    
    // ==================== INSERT OPERATIONS ====================
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Trip trip);
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long[] insertAll(Trip... trips);
    
    // ==================== UPDATE OPERATIONS ====================

    @Update
    void update(Trip trip);
    @Query("UPDATE trips SET status = :status, updated_at = :updatedAt WHERE id = :tripId")
    void updateStatus(long tripId, String status, long updatedAt);
    @Query("UPDATE trips SET spent = :spent, updated_at = :updatedAt WHERE id = :tripId")
    void updateSpent(long tripId, double spent, long updatedAt);
    
    // ==================== DELETE OPERATIONS ====================
    @Delete
    void delete(Trip trip);
    @Query("DELETE FROM trips WHERE id = :tripId")
    void deleteById(long tripId);
    @Query("DELETE FROM trips")
    void deleteAll();
    // ==================== QUERY OPERATIONS ====================
    @Query("SELECT * FROM trips ORDER BY start_date DESC")
    LiveData<List<Trip>> getAllTrips();
    @Query("SELECT * FROM trips ORDER BY start_date DESC")
    List<Trip> getAllTripsSync();
    @Query("SELECT * FROM trips WHERE id = :tripId")
    LiveData<Trip> getTripById(long tripId);
    @Query("SELECT * FROM trips WHERE id = :tripId")
    Trip getTripByIdSync(long tripId);
    @Query("SELECT * FROM trips WHERE start_date > :currentTime AND status != 'cancelled' ORDER BY start_date ASC")
    LiveData<List<Trip>> getUpcomingTrips(long currentTime);
    @Query("SELECT * FROM trips WHERE start_date <= :currentTime AND end_date >= :currentTime AND status != 'cancelled' ORDER BY start_date ASC")
    LiveData<List<Trip>> getOngoingTrips(long currentTime);
    @Query("SELECT * FROM trips WHERE end_date < :currentTime OR status = 'completed' ORDER BY end_date DESC")
    LiveData<List<Trip>> getCompletedTrips(long currentTime);
    @Query("SELECT * FROM trips WHERE status = :status ORDER BY start_date DESC")
    LiveData<List<Trip>> getTripsByStatus(String status);
    @Query("SELECT * FROM trips WHERE destination LIKE '%' || :query || '%' ORDER BY start_date DESC")
    LiveData<List<Trip>> searchTrips(String query);
    @Query("SELECT * FROM trips WHERE start_date >= :startDate AND end_date <= :endDate ORDER BY start_date ASC")
    LiveData<List<Trip>> getTripsInDateRange(long startDate, long endDate);
    @Query("SELECT * FROM trips WHERE trip_type = :tripType ORDER BY start_date DESC")
    LiveData<List<Trip>> getTripsByType(String tripType);
    @Query("SELECT COUNT(*) FROM trips")
    int getTripCount();
    @Query("SELECT SUM(budget) FROM trips")
    double getTotalBudget();
    @Query("SELECT SUM(spent) FROM trips")
    double getTotalSpent();
    @Query("SELECT * FROM trips ORDER BY budget DESC")
    LiveData<List<Trip>> getTripsByBudgetDesc();
    @Query("SELECT * FROM trips ORDER BY budget ASC")
    LiveData<List<Trip>> getTripsByBudgetAsc();
    @Query("SELECT * FROM trips ORDER BY destination ASC")
    LiveData<List<Trip>> getTripsByDestinationAsc();
    @Query("SELECT * FROM trips ORDER BY destination DESC")
    LiveData<List<Trip>> getTripsByDestinationDesc();
    @Query("SELECT * FROM trips WHERE start_date > :currentTime AND status != 'cancelled' ORDER BY start_date ASC LIMIT 1")
    LiveData<Trip> getNextUpcomingTrip(long currentTime);
    @Query("SELECT EXISTS(SELECT 1 FROM trips WHERE id = :tripId)")
    boolean tripExists(long tripId);
}
