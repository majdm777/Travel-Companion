package com.travelcompanion.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;


@Entity(
    tableName = "journal_entries",
    foreignKeys = @ForeignKey(
        entity = Trip.class,
        parentColumns = "id",
        childColumns = "trip_id",
        onDelete = ForeignKey.CASCADE
    ),
    indices = @Index(value = "trip_id")
)
public class JournalEntry {
    
    // Primary key with auto-generation
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    // Foreign key reference to Trip
    @ColumnInfo(name = "trip_id")
    private long tripId;
    
    // Entry title
    @ColumnInfo(name = "title")
    private String title;
    
    // Entry content/body text
    @ColumnInfo(name = "content")
    private String content;
    
    // Photo file path (from camera or gallery)
    @ColumnInfo(name = "photo_path")
    private String photoPath;
    
    // Location name (user-entered)
    @ColumnInfo(name = "location")
    private String location;
    
    // GPS coordinates (optional, for map integration)
    @ColumnInfo(name = "latitude")
    private Double latitude;
    
    @ColumnInfo(name = "longitude")
    private Double longitude;
    
    // Date of the entry (user-selected, not necessarily creation date)
    @ColumnInfo(name = "entry_date")
    private long entryDate;
    
    // Weather at the time (optional)
    @ColumnInfo(name = "weather")
    private String weather;
    
    // Mood/rating (1-5)
    @ColumnInfo(name = "mood")
    private int mood;
    
    // Tags for categorization (comma-separated)
    @ColumnInfo(name = "tags")
    private String tags;
    
    // Favorite flag
    @ColumnInfo(name = "is_favorite")
    private boolean isFavorite;
    
    // Timestamps
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    @ColumnInfo(name = "updated_at")
    private long updatedAt;
    
    // ==================== CONSTRUCTORS ====================
    

    public JournalEntry() {
        this.entryDate = System.currentTimeMillis();
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
        this.mood = 3; // Default neutral mood
        this.isFavorite = false;
    }

    public JournalEntry(long tripId, String title, String content) {
        this();
        this.tripId = tripId;
        this.title = title;
        this.content = content;
    }
    

    public JournalEntry(long tripId, String title, String content, String photoPath) {
        this(tripId, title, content);
        this.photoPath = photoPath;
    }
    
    // ==================== GETTERS AND SETTERS ====================
    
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
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getPhotoPath() {
        return photoPath;
    }
    
    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public Double getLatitude() {
        return latitude;
    }
    
    public void setLatitude(Double latitude) {
        this.latitude = latitude;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public Double getLongitude() {
        return longitude;
    }
    
    public void setLongitude(Double longitude) {
        this.longitude = longitude;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public long getEntryDate() {
        return entryDate;
    }
    
    public void setEntryDate(long entryDate) {
        this.entryDate = entryDate;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getWeather() {
        return weather;
    }
    
    public void setWeather(String weather) {
        this.weather = weather;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public int getMood() {
        return mood;
    }
    
    public void setMood(int mood) {
        this.mood = Math.max(1, Math.min(5, mood)); // Clamp 1-5
        this.updatedAt = System.currentTimeMillis();
    }
    
    public String getTags() {
        return tags;
    }
    
    public void setTags(String tags) {
        this.tags = tags;
        this.updatedAt = System.currentTimeMillis();
    }
    
    public boolean isFavorite() {
        return isFavorite;
    }
    
    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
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
    
    // ==================== HELPER METHODS ====================
    

    public boolean hasPhoto() {
        return photoPath != null && !photoPath.isEmpty();
    }
    

    public boolean hasCoordinates() {
        return latitude != null && longitude != null;
    }
    

    public void toggleFavorite() {
        this.isFavorite = !this.isFavorite;
        this.updatedAt = System.currentTimeMillis();
    }
    

    public String getMoodEmoji() {
        switch (mood) {
            case 1: return "Terrible";
            case 2: return "Bad";
            case 3: return "Okay";
            case 4: return "Good";
            case 5: return "Amazing";
            default: return "Neutral";
        }
    }
    

    public String getContentPreview() {
        if (content == null || content.isEmpty()) {
            return "";
        }
        if (content.length() <= 100) {
            return content;
        }
        return content.substring(0, 100) + "...";
    }
    

    public String[] getTagsArray() {
        if (tags == null || tags.isEmpty()) {
            return new String[0];
        }
        return tags.split(",");
    }
    

    public void setTagsFromArray(String[] tagsArray) {
        if (tagsArray == null || tagsArray.length == 0) {
            this.tags = null;
        } else {
            this.tags = String.join(",", tagsArray);
        }
        this.updatedAt = System.currentTimeMillis();
    }
    

    public String getGoogleMapsUrl() {
        if (hasCoordinates()) {
            return "https://www.google.com/maps/search/?api=1&query=" + latitude + "," + longitude;
        } else if (location != null && !location.isEmpty()) {
            return "https://www.google.com/maps/search/?api=1&query=" + location.replace(" ", "+");
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "JournalEntry{" +
                "id=" + id +
                ", tripId=" + tripId +
                ", title='" + title + '\'' +
                ", location='" + location + '\'' +
                ", hasPhoto=" + hasPhoto() +
                ", entryDate=" + entryDate +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JournalEntry that = (JournalEntry) o;
        return id == that.id;
    }
    
    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }
}
