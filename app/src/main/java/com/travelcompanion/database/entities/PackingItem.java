package com.travelcompanion.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;


@Entity(
    tableName = "packing_items",
    foreignKeys = @ForeignKey(
        entity = Trip.class,
        parentColumns = "id",
        childColumns = "trip_id",
        onDelete = ForeignKey.CASCADE  // Delete items when trip is deleted
    ),
    indices = @Index(value = "trip_id")  // Index for faster queries
)
public class PackingItem {
    
    // Primary key with auto-generation
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    // Foreign key reference to Trip
    @ColumnInfo(name = "trip_id")
    private long tripId;
    
    // Item name (required)
    @ColumnInfo(name = "name")
    private String name;
    
    // Category: clothing, toiletries, electronics, documents, other
    @ColumnInfo(name = "category")
    private String category;
    
    // Quantity of items
    @ColumnInfo(name = "quantity")
    private int quantity;
    
    // Whether the item has been packed
    @ColumnInfo(name = "is_packed")
    private boolean isPacked;
    
    // Optional notes for the item
    @ColumnInfo(name = "notes")
    private String notes;
    
    // Priority: 1 = essential, 2 = important, 3 = optional
    @ColumnInfo(name = "priority")
    private int priority;
    
    // Sort order for custom ordering
    @ColumnInfo(name = "sort_order")
    private int sortOrder;
    
    // Timestamps
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    @ColumnInfo(name = "updated_at")
    private long updatedAt;
    

    

    public PackingItem() {
        this.quantity = 1;
        this.isPacked = false;
        this.priority = 2; // Default to important
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }
    

    public PackingItem(long tripId, String name, String category) {
        this();
        this.tripId = tripId;
        this.name = name;
        this.category = category;
    }
    

    public PackingItem(long tripId, String name, String category, int quantity) {
        this(tripId, name, category);
        this.quantity = quantity;
    }
    

    
    public long getId() {
        return id;
    }
    
    public void setId(long id) {
        this.id = id;
    }
    
    public long getTripId() {
        return tripId;
    }
    
    public void setTripId(long tripId) {
        this.tripId = tripId;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = Math.max(1, quantity); // Minimum 1
        this.updatedAt = System.currentTimeMillis();
    }
    
    public boolean isPacked() {
        return isPacked;
    }
    
    public void setPacked(boolean packed) {
        isPacked = packed;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public int getPriority() {
        return priority;
    }
    
    public void setPriority(int priority) {
        this.priority = Math.max(1, Math.min(3, priority)); // Clamp 1-3
        this.updatedAt = System.currentTimeMillis();
    }
    
    public int getSortOrder() {
        return sortOrder;
    }
    
    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public long getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }
    
    public long getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }
    

    

    public void togglePacked() {
        this.isPacked = !this.isPacked;
        this.updatedAt = System.currentTimeMillis();
    }
    

    public String getPriorityString() {
        switch (priority) {
            case 1: return "Essential";
            case 2: return "Important";
            case 3: return "Optional";
            default: return "Unknown";
        }
    }
    

    public String getCategoryColorName() {
        switch (category != null ? category.toLowerCase() : "") {
            case "clothing": return "category_clothing";
            case "toiletries": return "category_toiletries";
            case "electronics": return "category_electronics";
            case "documents": return "category_documents";
            default: return "category_other";
        }
    }
    
    @Override
    public String toString() {
        return "PackingItem{" +
                "id=" + id +
                ", tripId=" + tripId +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", quantity=" + quantity +
                ", isPacked=" + isPacked +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PackingItem that = (PackingItem) o;
        return id == that.id;
    }
    
    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }
}
