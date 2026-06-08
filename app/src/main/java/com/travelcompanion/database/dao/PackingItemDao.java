package com.travelcompanion.database.dao;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.travelcompanion.database.entities.PackingItem;

import java.util.List;
@Dao
public interface PackingItemDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(PackingItem item);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long[] insertAll(PackingItem... items);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<PackingItem> items);
    
    // ==================== UPDATE OPERATIONS ====================
    @Update
    void update(PackingItem item);

    @Query("UPDATE packing_items SET is_packed = :isPacked, updated_at = :updatedAt WHERE id = :itemId")
    void updatePackedStatus(long itemId, boolean isPacked, long updatedAt);
    @Query("UPDATE packing_items SET quantity = :quantity, updated_at = :updatedAt WHERE id = :itemId")
    void updateQuantity(long itemId, int quantity, long updatedAt);
    @Query("UPDATE packing_items SET is_packed = 1, updated_at = :updatedAt WHERE trip_id = :tripId")
    void markAllAsPacked(long tripId, long updatedAt);
    @Query("UPDATE packing_items SET is_packed = 0, updated_at = :updatedAt WHERE trip_id = :tripId")
    void markAllAsUnpacked(long tripId, long updatedAt);
    
    // ==================== DELETE OPERATIONS ===================
    @Delete
    void delete(PackingItem item);
    @Query("DELETE FROM packing_items WHERE id = :itemId")
    void deleteById(long itemId);
    @Query("DELETE FROM packing_items WHERE trip_id = :tripId")
    void deleteAllForTrip(long tripId);
    @Query("DELETE FROM packing_items WHERE trip_id = :tripId AND is_packed = 1")
    void deletePackedItems(long tripId);
    @Query("DELETE FROM packing_items")
    void deleteAll();
    @Query("SELECT * FROM packing_items WHERE trip_id = :tripId ORDER BY category, sort_order, name")
    LiveData<List<PackingItem>> getItemsForTrip(long tripId);

    @Query("SELECT * FROM packing_items WHERE trip_id = :tripId ORDER BY category, sort_order, name")
    List<PackingItem> getItemsForTripSync(long tripId);
    @Query("SELECT * FROM packing_items WHERE id = :itemId")
    LiveData<PackingItem> getItemById(long itemId);
    @Query("SELECT * FROM packing_items WHERE id = :itemId")
    PackingItem getItemByIdSync(long itemId);

    @Query("SELECT * FROM packing_items WHERE trip_id = :tripId AND category = :category ORDER BY sort_order, name")
    LiveData<List<PackingItem>> getItemsByCategory(long tripId, String category);
    @Query("SELECT * FROM packing_items WHERE trip_id = :tripId AND is_packed = 0 ORDER BY priority, category, name")
    LiveData<List<PackingItem>> getUnpackedItems(long tripId);
    @Query("SELECT * FROM packing_items WHERE trip_id = :tripId AND is_packed = 1 ORDER BY category, name")
    LiveData<List<PackingItem>> getPackedItems(long tripId);
    @Query("SELECT * FROM packing_items WHERE trip_id = :tripId AND priority = 1 ORDER BY category, name")
    LiveData<List<PackingItem>> getEssentialItems(long tripId);
    @Query("SELECT * FROM packing_items WHERE trip_id = :tripId AND name LIKE '%' || :query || '%' ORDER BY category, name")
    LiveData<List<PackingItem>> searchItems(long tripId, String query);
    @Query("SELECT COUNT(*) FROM packing_items WHERE trip_id = :tripId")
    int getItemCount(long tripId);
    @Query("SELECT COUNT(*) FROM packing_items WHERE trip_id = :tripId AND is_packed = 1")
    int getPackedItemCount(long tripId);
    @Query("SELECT COUNT(*) FROM packing_items WHERE trip_id = :tripId AND is_packed = 0")
    int getUnpackedItemCount(long tripId);
    @Query("SELECT COUNT(*) FROM packing_items WHERE trip_id = :tripId AND category = :category")
    int getItemCountByCategory(long tripId, String category);
    @Query("SELECT COUNT(*) FROM packing_items WHERE trip_id = :tripId AND category = :category AND is_packed = 1")
    int getPackedItemCountByCategory(long tripId, String category);
    @Query("SELECT DISTINCT category FROM packing_items WHERE trip_id = :tripId ORDER BY category")
    List<String> getCategoriesForTrip(long tripId);
    @Query("SELECT NOT EXISTS(SELECT 1 FROM packing_items WHERE trip_id = :tripId AND is_packed = 0)")
    boolean areAllItemsPacked(long tripId);
}
