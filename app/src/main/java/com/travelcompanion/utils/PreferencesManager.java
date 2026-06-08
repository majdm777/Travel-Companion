package com.travelcompanion.utils;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * PreferencesManager.java - SharedPreferences Wrapper
 * 
 * CONCEPT: SharedPreferences
 * - Stores small amounts of key-value data
 * - Persists across app restarts
 * - Perfect for user settings and preferences
 * 
 * This class provides a clean API for accessing SharedPreferences
 * throughout the app.
 */
public class PreferencesManager {
    
    // Preference file name
    private static final String PREF_NAME = "travel_companion_prefs";
    
    // Preference keys
    public static final String KEY_NOTIFICATIONS_ENABLED = "notifications_enabled";
    public static final String KEY_REMINDER_DAYS = "reminder_days";
    public static final String KEY_THEME = "theme";
    public static final String KEY_CURRENCY = "currency";
    public static final String KEY_DATE_FORMAT = "date_format";
    public static final String KEY_FIRST_LAUNCH = "first_launch";
    public static final String KEY_USER_NAME = "user_name";
    public static final String KEY_LAST_SYNC = "last_sync";
    public static final String KEY_SORT_ORDER = "sort_order";
    public static final String KEY_SHOW_COMPLETED_TRIPS = "show_completed_trips";
    
    // Default values
    private static final boolean DEFAULT_NOTIFICATIONS = true;
    private static final int DEFAULT_REMINDER_DAYS = 7;
    private static final String DEFAULT_THEME = "system";
    private static final String DEFAULT_CURRENCY = "USD";
    private static final String DEFAULT_DATE_FORMAT = "MMM dd, yyyy";
    private static final String DEFAULT_SORT_ORDER = "date_desc";
    
    // Singleton instance
    private static PreferencesManager instance;
    private final SharedPreferences preferences;
    private final SharedPreferences.Editor editor;
    
    // ==================== SINGLETON ====================
    
    /**
     * Private constructor for singleton
     * @param context Application context
     */
    private PreferencesManager(Context context) {
        preferences = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = preferences.edit();
    }
    
    /**
     * Get the singleton instance
     * @param context Application context
     * @return PreferencesManager instance
     */
    public static synchronized PreferencesManager getInstance(Context context) {
        if (instance == null) {
            instance = new PreferencesManager(context);
        }
        return instance;
    }
    
    // ==================== NOTIFICATION SETTINGS ====================
    
    /**
     * Check if notifications are enabled
     * @return true if notifications are enabled
     */
    public boolean areNotificationsEnabled() {
        return preferences.getBoolean(KEY_NOTIFICATIONS_ENABLED, DEFAULT_NOTIFICATIONS);
    }
    
    /**
     * Set notification enabled status
     * @param enabled true to enable notifications
     */
    public void setNotificationsEnabled(boolean enabled) {
        editor.putBoolean(KEY_NOTIFICATIONS_ENABLED, enabled).apply();
    }
    
    /**
     * Get reminder days before trip
     * @return Number of days before trip to remind
     */
    public int getReminderDays() {
        return preferences.getInt(KEY_REMINDER_DAYS, DEFAULT_REMINDER_DAYS);
    }
    
    /**
     * Set reminder days before trip
     * @param days Number of days
     */
    public void setReminderDays(int days) {
        editor.putInt(KEY_REMINDER_DAYS, days).apply();
    }
    
    // ==================== THEME SETTINGS ====================
    
    /**
     * Get current theme setting
     * @return Theme name: "light", "dark", or "system"
     */
    public String getTheme() {
        return preferences.getString(KEY_THEME, DEFAULT_THEME);
    }
    
    /**
     * Set theme
     * @param theme Theme name
     */
    public void setTheme(String theme) {
        editor.putString(KEY_THEME, theme).apply();
    }
    
    /**
     * Check if dark theme is enabled
     * @return true if theme is "dark"
     */
    public boolean isDarkTheme() {
        return "dark".equals(getTheme());
    }
    
    // ==================== CURRENCY SETTINGS ====================
    
    /**
     * Get currency code
     * @return Currency code (e.g., "USD", "EUR")
     */
    public String getCurrency() {
        return preferences.getString(KEY_CURRENCY, DEFAULT_CURRENCY);
    }
    
    /**
     * Set currency code
     * @param currency Currency code
     */
    public void setCurrency(String currency) {
        editor.putString(KEY_CURRENCY, currency).apply();
    }
    
    /**
     * Get currency symbol
     * @return Currency symbol
     */
    public String getCurrencySymbol() {
        String currency = getCurrency();
        switch (currency) {
            case "EUR": return "€";
            case "GBP": return "£";
            case "JPY": return "¥";
            case "CAD": return "C$";
            case "AUD": return "A$";
            default: return "$";
        }
    }
    
    // ==================== DATE FORMAT SETTINGS ====================
    
    /**
     * Get date format pattern
     * @return Date format pattern
     */
    public String getDateFormat() {
        return preferences.getString(KEY_DATE_FORMAT, DEFAULT_DATE_FORMAT);
    }
    
    /**
     * Set date format pattern
     * @param format Date format pattern
     */
    public void setDateFormat(String format) {
        editor.putString(KEY_DATE_FORMAT, format).apply();
    }
    
    // ==================== FIRST LAUNCH ====================
    
    /**
     * Check if this is the first app launch
     * @return true if first launch
     */
    public boolean isFirstLaunch() {
        return preferences.getBoolean(KEY_FIRST_LAUNCH, true);
    }
    
    /**
     * Mark first launch as complete
     */
    public void setFirstLaunchComplete() {
        editor.putBoolean(KEY_FIRST_LAUNCH, false).apply();
    }
    
    // ==================== USER SETTINGS ====================
    
    /**
     * Get user name
     * @return User name or empty string
     */
    public String getUserName() {
        return preferences.getString(KEY_USER_NAME, "");
    }
    
    /**
     * Set user name
     * @param name User name
     */
    public void setUserName(String name) {
        editor.putString(KEY_USER_NAME, name).apply();
    }
    
    // ==================== SYNC SETTINGS ====================
    
    /**
     * Get last sync timestamp
     * @return Last sync time in milliseconds
     */
    public long getLastSync() {
        return preferences.getLong(KEY_LAST_SYNC, 0);
    }
    
    /**
     * Update last sync timestamp to now
     */
    public void updateLastSync() {
        editor.putLong(KEY_LAST_SYNC, System.currentTimeMillis()).apply();
    }
    
    // ==================== DISPLAY SETTINGS ====================
    
    /**
     * Get sort order for trips
     * @return Sort order string
     */
    public String getSortOrder() {
        return preferences.getString(KEY_SORT_ORDER, DEFAULT_SORT_ORDER);
    }
    
    /**
     * Set sort order for trips
     * @param sortOrder Sort order string
     */
    public void setSortOrder(String sortOrder) {
        editor.putString(KEY_SORT_ORDER, sortOrder).apply();
    }
    
    /**
     * Check if completed trips should be shown
     * @return true if completed trips should be shown
     */
    public boolean shouldShowCompletedTrips() {
        return preferences.getBoolean(KEY_SHOW_COMPLETED_TRIPS, true);
    }
    
    /**
     * Set whether to show completed trips
     * @param show true to show completed trips
     */
    public void setShowCompletedTrips(boolean show) {
        editor.putBoolean(KEY_SHOW_COMPLETED_TRIPS, show).apply();
    }
    
    // ==================== UTILITY METHODS ====================
    
    /**
     * Clear all preferences
     * Use with caution!
     */
    public void clearAll() {
        editor.clear().apply();
    }
    
    /**
     * Get the raw SharedPreferences object
     * For advanced use cases
     * @return SharedPreferences instance
     */
    public SharedPreferences getPreferences() {
        return preferences;
    }
    
    /**
     * Register a preference change listener
     * @param listener The listener to register
     */
    public void registerOnSharedPreferenceChangeListener(
            SharedPreferences.OnSharedPreferenceChangeListener listener) {
        preferences.registerOnSharedPreferenceChangeListener(listener);
    }
    
    /**
     * Unregister a preference change listener
     * @param listener The listener to unregister
     */
    public void unregisterOnSharedPreferenceChangeListener(
            SharedPreferences.OnSharedPreferenceChangeListener listener) {
        preferences.unregisterOnSharedPreferenceChangeListener(listener);
    }
}
