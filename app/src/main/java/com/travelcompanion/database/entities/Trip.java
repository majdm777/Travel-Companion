package com.travelcompanion.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;


@Entity(tableName = "trips")
public class Trip {
    
    // Primary key with auto-generation
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    // Trip destination (required)
    @ColumnInfo(name = "destination")
    private String destination;
    
    // Trip dates stored as timestamps (milliseconds since epoch)
    @ColumnInfo(name = "start_date")
    private long startDate;
    
    @ColumnInfo(name = "end_date")
    private long endDate;
    
    // Budget in user's preferred currency
    @ColumnInfo(name = "budget")
    private double budget;
    
    // Amount spent so far
    @ColumnInfo(name = "spent")
    private double spent;
    
    // Trip type: leisure, business, adventure, family
    @ColumnInfo(name = "trip_type")
    private String tripType;
    
    // Transportation method
    @ColumnInfo(name = "transportation")
    private String transportation;
    
    // Accommodation type
    @ColumnInfo(name = "accommodation")
    private String accommodation;
    
    // Additional notes
    @ColumnInfo(name = "notes")
    private String notes;
    
    // Feature flags (stored as booleans)
    @ColumnInfo(name = "needs_wifi")
    private boolean needsWifi;
    
    @ColumnInfo(name = "needs_parking")
    private boolean needsParking;
    
    @ColumnInfo(name = "breakfast_included")
    private boolean breakfastIncluded;
    
    @ColumnInfo(name = "pet_friendly")
    private boolean petFriendly;
    
    // Cover image path (optional)
    @ColumnInfo(name = "image_path")
    private String imagePath;
    
    // Timestamps for record keeping
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    @ColumnInfo(name = "updated_at")
    private long updatedAt;
    

    @ColumnInfo(name = "status")
    private String status;
    

    public Trip() {
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
        this.status = "upcoming";
        this.spent = 0.0;
    }
    

    public Trip(String destination, long startDate, long endDate, double budget) {
        this();
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
    }
    
    // ==================== GETTERS AND SETTERS ====================
    
    public long getId() {
        return id;
    }
    
    public void setId(long id) {
        this.id = id;
    }
    
    public String getDestination() {
        return destination;
    }
    
    public void setDestination(String destination) {
        this.destination = destination;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public long getStartDate() {
        return startDate;
    }
    
    public void setStartDate(long startDate) {
        this.startDate = startDate;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public long getEndDate() {
        return endDate;
    }
    
    public void setEndDate(long endDate) {
        this.endDate = endDate;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public double getBudget() {
        return budget;
    }
    
    public void setBudget(double budget) {
        this.budget = budget;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public double getSpent() {
        return spent;
    }
    
    public void setSpent(double spent) {
        this.spent = spent;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getTripType() {
        return tripType;
    }
    
    public void setTripType(String tripType) {
        this.tripType = tripType;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getTransportation() {
        return transportation;
    }
    
    public void setTransportation(String transportation) {
        this.transportation = transportation;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getAccommodation() {
        return accommodation;
    }
    
    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public boolean isNeedsWifi() {
        return needsWifi;
    }
    
    public void setNeedsWifi(boolean needsWifi) {
        this.needsWifi = needsWifi;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public boolean isNeedsParking() {
        return needsParking;
    }
    
    public void setNeedsParking(boolean needsParking) {
        this.needsParking = needsParking;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public boolean isBreakfastIncluded() {
        return breakfastIncluded;
    }
    
    public void setBreakfastIncluded(boolean breakfastIncluded) {
        this.breakfastIncluded = breakfastIncluded;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public boolean isPetFriendly() {
        return petFriendly;
    }
    
    public void setPetFriendly(boolean petFriendly) {
        this.petFriendly = petFriendly;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getImagePath() {
        return imagePath;
    }
    
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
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
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
        this.updatedAt = System.currentTimeMillis();
    }
    

    public int getDaysUntilTrip() {
        long now = System.currentTimeMillis();
        long diff = startDate - now;
        return (int) (diff / (1000 * 60 * 60 * 24));
    }
    

    public int getTripDuration() {
        long diff = endDate - startDate;
        return (int) (diff / (1000 * 60 * 60 * 24)) + 1;
    }
    

    public double getRemainingBudget() {
        return budget - spent;
    }
    

    public int getBudgetPercentage() {
        if (budget <= 0) return 0;
        return (int) ((spent / budget) * 100);
    }
    

    public boolean isOngoing() {
        long now = System.currentTimeMillis();
        return now >= startDate && now <= endDate;
    }
    

    public boolean isCompleted() {
        return System.currentTimeMillis() > endDate;
    }
    

    public void updateStatus() {
        if ("cancelled".equals(status)) {
            return; // Don't change cancelled status
        }
        
        long now = System.currentTimeMillis();
        if (now < startDate) {
            status = "upcoming";
        } else if (now >= startDate && now <= endDate) {
            status = "ongoing";
        } else {
            status = "completed";
        }
    }
    
    @Override
    public String toString() {
        return "Trip{" +
                "id=" + id +
                ", destination='" + destination + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", budget=" + budget +
                ", status='" + status + '\'' +
                '}';
    }
}
