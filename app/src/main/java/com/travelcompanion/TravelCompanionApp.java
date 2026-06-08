package com.travelcompanion;

import android.app.Application;

import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.notifications.NotificationHelper;
import com.travelcompanion.utils.PreferencesManager;

/**
 * TravelCompanionApp.java - Application Class
 * 
 * CONCEPT: Application Class
 * - Extends Application to provide app-wide initialization
 * - Singleton pattern for accessing app-wide resources
 * - Initializes database, preferences, and notification channels on app start
 * 
 * This class is specified in AndroidManifest.xml as the application class.
 */
public class TravelCompanionApp extends Application {
    
    // Singleton instance
    private static TravelCompanionApp instance;
    
    // App-wide resources
    private AppDatabase database;
    private PreferencesManager preferencesManager;
    private NotificationHelper notificationHelper;
    
    @Override
    public void onCreate() {
        super.onCreate();
        
        // Store singleton instance
        instance = this;
        
        // Initialize database (lazy initialization in AppDatabase)
        database = AppDatabase.getInstance(this);
        
        // Initialize preferences manager
        preferencesManager = PreferencesManager.getInstance(this);
        
        // Initialize notification helper (creates notification channels)
        // CONCEPT: Notification Channels must be created before posting notifications
        notificationHelper = new NotificationHelper(this);
        
        // Apply saved theme
        applyTheme();
    }
    
    /**
     * Get the application instance
     * @return TravelCompanionApp singleton
     */
    public static TravelCompanionApp getInstance() {
        return instance;
    }
    
    /**
     * Get the database instance
     * @return AppDatabase instance
     */
    public AppDatabase getDatabase() {
        return database;
    }
    
    /**
     * Get the preferences manager
     * @return PreferencesManager instance
     */
    public PreferencesManager getPreferencesManager() {
        return preferencesManager;
    }
    
    /**
     * Get the notification helper
     * @return NotificationHelper instance
     */
    public NotificationHelper getNotificationHelper() {
        return notificationHelper;
    }
    
    /**
     * Apply the saved theme setting
     */
    private void applyTheme() {
        String theme = preferencesManager.getTheme();
        switch (theme) {
            case "light":
                androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(
                        androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO);
                break;
            case "dark":
                androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(
                        androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_YES);
                break;
            default:
                androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(
                        androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                break;
        }
    }
    
    @Override
    public void onTerminate() {
        super.onTerminate();
        // Clean up resources
        AppDatabase.destroyInstance();
    }
}
