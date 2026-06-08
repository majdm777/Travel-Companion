package com.travelcompanion.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.travelcompanion.database.entities.JournalEntry;

import java.util.List;

@Dao
public interface JournalEntryDao {
    

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(JournalEntry entry);
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long[] insertAll(JournalEntry... entries);
    @Update
    void update(JournalEntry entry);
    @Query("UPDATE journal_entries SET is_favorite = :isFavorite, updated_at = :updatedAt WHERE id = :entryId")
    void updateFavoriteStatus(long entryId, boolean isFavorite, long updatedAt);
    @Query("UPDATE journal_entries SET photo_path = :photoPath, updated_at = :updatedAt WHERE id = :entryId")
    void updatePhotoPath(long entryId, String photoPath, long updatedAt);
    
    // ==================== DELETE OPERATIONS ====================

    @Delete
    void delete(JournalEntry entry);
    @Query("DELETE FROM journal_entries WHERE id = :entryId")
    void deleteById(long entryId);
    @Query("DELETE FROM journal_entries WHERE trip_id = :tripId")
    void deleteAllForTrip(long tripId);
    @Query("DELETE FROM journal_entries")
    void deleteAll();
    
    // ==================== QUERY OPERATIONS ====================
    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getEntriesForTrip(long tripId);
    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId ORDER BY entry_date DESC")
    List<JournalEntry> getEntriesForTripSync(long tripId);
    @Query("SELECT * FROM journal_entries WHERE id = :entryId")
    LiveData<JournalEntry> getEntryById(long entryId);
    @Query("SELECT * FROM journal_entries WHERE id = :entryId")
    JournalEntry getEntryByIdSync(long entryId);
    @Query("SELECT * FROM journal_entries ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getAllEntries();
    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId AND is_favorite = 1 ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getFavoriteEntries(long tripId);
    @Query("SELECT * FROM journal_entries WHERE is_favorite = 1 ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getAllFavoriteEntries();
    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId AND photo_path IS NOT NULL AND photo_path != '' ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getEntriesWithPhotos(long tripId);
    @Query("SELECT * FROM journal_entries WHERE photo_path IS NOT NULL AND photo_path != '' ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getAllEntriesWithPhotos();
    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId AND location LIKE '%' || :location || '%' ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getEntriesByLocation(long tripId, String location);
    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId AND entry_date >= :startDate AND entry_date <= :endDate ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getEntriesInDateRange(long tripId, long startDate, long endDate);
    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId AND (title LIKE '%' || :query || '%' OR content LIKE '%' || :query || '%') ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> searchEntries(long tripId, String query);

    @Query("SELECT * FROM journal_entries WHERE title LIKE '%' || :query || '%' OR content LIKE '%' || :query || '%' ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> searchAllEntries(String query);

    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId AND mood = :mood ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getEntriesByMood(long tripId, int mood);
    @Query("SELECT COUNT(*) FROM journal_entries WHERE trip_id = :tripId")
    int getEntryCount(long tripId);

    @Query("SELECT COUNT(*) FROM journal_entries WHERE trip_id = :tripId AND photo_path IS NOT NULL AND photo_path != ''")
    int getPhotoCount(long tripId);

    @Query("SELECT COUNT(*) FROM journal_entries")
    int getTotalEntryCount();

    @Query("SELECT COUNT(*) FROM journal_entries WHERE photo_path IS NOT NULL AND photo_path != ''")
    int getTotalPhotoCount();

    @Query("SELECT DISTINCT location FROM journal_entries WHERE trip_id = :tripId AND location IS NOT NULL AND location != '' ORDER BY location")
    List<String> getLocationsForTrip(long tripId);

    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId ORDER BY entry_date DESC LIMIT 1")
    JournalEntry getMostRecentEntry(long tripId);

    @Query("SELECT * FROM journal_entries WHERE trip_id = :tripId AND latitude IS NOT NULL AND longitude IS NOT NULL ORDER BY entry_date DESC")
    LiveData<List<JournalEntry>> getEntriesWithCoordinates(long tripId);
}
