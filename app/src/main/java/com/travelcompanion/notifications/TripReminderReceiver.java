package com.travelcompanion.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.database.entities.Trip;
import com.travelcompanion.utils.PreferencesManager;

/**
 * TripReminderReceiver.java - BroadcastReceiver for Trip Reminders
 * 
 * CONCEPTS DEMONSTRATED:
 * - BroadcastReceiver for handling alarm intents
 * - AlarmManager integration
 * - Background processing with database access
 * 
 * This receiver is triggered by AlarmManager when a trip reminder
 * is scheduled. It retrieves the trip from the database and shows
 * a notification.
 */
public class TripReminderReceiver extends BroadcastReceiver {
    
    private static final String TAG = "TripReminderReceiver";
    
    // Intent action for trip reminders
    public static final String ACTION_TRIP_REMINDER = "com.travelcompanion.ACTION_TRIP_REMINDER";
    
    // Intent extras
    public static final String EXTRA_TRIP_ID = "extra_trip_id";
    public static final String EXTRA_DAYS_UNTIL = "extra_days_until";
    public static final String EXTRA_REMINDER_TYPE = "extra_reminder_type";
    
    // Reminder types
    public static final int REMINDER_TYPE_UPCOMING = 1;
    public static final int REMINDER_TYPE_TOMORROW = 2;
    public static final int REMINDER_TYPE_TODAY = 3;
    public static final int REMINDER_TYPE_PACKING = 4;
    
    /**
     * Called when the BroadcastReceiver receives an Intent broadcast.
     * 
     * CONCEPT: BroadcastReceiver.onReceive()
     * - Runs on main thread, must be quick
     * - Use background thread for database operations
     * - Show notification based on reminder type
     * 
     * @param context The Context in which the receiver is running
     * @param intent The Intent being received
     */
    @Override
    public void onReceive(Context context, Intent intent) {
        Log.d(TAG, "Received broadcast: " + intent.getAction());
        
        // Verify action
        if (!ACTION_TRIP_REMINDER.equals(intent.getAction())) {
            Log.w(TAG, "Unknown action: " + intent.getAction());
            return;
        }
        
        // Check if notifications are enabled in preferences
        PreferencesManager prefs = PreferencesManager.getInstance(context);
        if (!prefs.areNotificationsEnabled()) {
            Log.d(TAG, "Notifications disabled in preferences");
            return;
        }
        
        // Get trip ID from intent
        long tripId = intent.getLongExtra(EXTRA_TRIP_ID, -1);
        if (tripId == -1) {
            Log.e(TAG, "No trip ID in intent");
            return;
        }
        
        int daysUntil = intent.getIntExtra(EXTRA_DAYS_UNTIL, -1);
        int reminderType = intent.getIntExtra(EXTRA_REMINDER_TYPE, REMINDER_TYPE_UPCOMING);
        
        Log.d(TAG, "Processing reminder for trip " + tripId + ", days until: " + daysUntil + ", type: " + reminderType);
        
        // Process in background thread (database access)
        AppDatabase.databaseWriteExecutor.execute(() -> {
            processReminder(context, tripId, daysUntil, reminderType);
        });
    }
    
    /**
     * Process the reminder and show notification
     * 
     * @param context Application context
     * @param tripId Trip ID
     * @param daysUntil Days until trip (from intent, may be outdated)
     * @param reminderType Type of reminder
     */
    private void processReminder(Context context, long tripId, int daysUntil, int reminderType) {
        // Get trip from database
        AppDatabase database = AppDatabase.getInstance(context);
        Trip trip = database.tripDao().getTripByIdSync(tripId);
        
        if (trip == null) {
            Log.w(TAG, "Trip not found: " + tripId);
            return;
        }
        
        // Check if trip is still upcoming (not cancelled or completed)
        if ("cancelled".equals(trip.getStatus()) || "completed".equals(trip.getStatus())) {
            Log.d(TAG, "Trip is cancelled or completed, skipping notification");
            return;
        }
        
        // Recalculate days until trip (in case alarm was delayed)
        int actualDaysUntil = trip.getDaysUntilTrip();
        
        // Don't show reminder if trip has already started
        if (actualDaysUntil < 0) {
            Log.d(TAG, "Trip has already started, skipping notification");
            return;
        }
        
        // Create notification helper and show notification
        NotificationHelper notificationHelper = new NotificationHelper(context);
        
        switch (reminderType) {
            case REMINDER_TYPE_PACKING:
                // Get packing statistics
                int totalItems = database.packingItemDao().getItemCount(tripId);
                int packedItems = database.packingItemDao().getPackedItemCount(tripId);
                
                if (totalItems > 0 && packedItems < totalItems) {
                    notificationHelper.showPackingReminderNotification(trip, packedItems, totalItems);
                }
                break;
                
            case REMINDER_TYPE_TODAY:
                notificationHelper.showTripReminderNotification(trip, 0);
                break;
                
            case REMINDER_TYPE_TOMORROW:
                notificationHelper.showTripReminderNotification(trip, 1);
                break;
                
            case REMINDER_TYPE_UPCOMING:
            default:
                // Use actual days until for accuracy
                notificationHelper.showTripReminderNotification(trip, actualDaysUntil);
                break;
        }
        
        Log.d(TAG, "Notification shown for trip: " + trip.getDestination());
    }
}
