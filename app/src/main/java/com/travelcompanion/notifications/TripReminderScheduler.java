package com.travelcompanion.notifications;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;

import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.database.entities.Trip;
import com.travelcompanion.utils.DateUtils;
import com.travelcompanion.utils.PreferencesManager;

import java.util.Calendar;
import java.util.List;

/**
 * TripReminderScheduler.java - AlarmManager Scheduler for Trip Reminders
 * 
 * CONCEPTS DEMONSTRATED:
 * - AlarmManager for scheduling future events
 * - PendingIntent for alarm callbacks
 * - Exact vs inexact alarms
 * - Alarm persistence across reboots (with BOOT_COMPLETED receiver)
 * 
 * This class handles scheduling and canceling alarms for trip reminders
 * based on user preferences.
 */
public class TripReminderScheduler {
    
    private static final String TAG = "TripReminderScheduler";
    
    // Request code offsets for different reminder types
    private static final int REQUEST_CODE_BASE = 100000;
    private static final int REQUEST_CODE_OFFSET_TOMORROW = 10000;
    private static final int REQUEST_CODE_OFFSET_TODAY = 20000;
    private static final int REQUEST_CODE_OFFSET_PACKING = 30000;
    
    // Default reminder time (9:00 AM)
    private static final int REMINDER_HOUR = 9;
    private static final int REMINDER_MINUTE = 0;
    
    private final Context context;
    private final AlarmManager alarmManager;
    private final PreferencesManager prefs;
    
    /**
     * Constructor
     * @param context Application context
     */
    public TripReminderScheduler(Context context) {
        this.context = context.getApplicationContext();
        this.alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        this.prefs = PreferencesManager.getInstance(context);
    }
    
    /**
     * Schedule all reminders for a trip
     * 
     * This schedules:
     * 1. Main reminder (X days before, based on user preference)
     * 2. Tomorrow reminder (1 day before)
     * 3. Today reminder (day of trip)
     * 4. Packing reminder (2 days before)
     * 
     * @param trip The trip to schedule reminders for
     */
    public void scheduleReminders(Trip trip) {
        if (!prefs.areNotificationsEnabled()) {
            Log.d(TAG, "Notifications disabled, not scheduling reminders");
            return;
        }
        
        // Cancel any existing reminders first
        cancelReminders(trip.getId());
        
        // Don't schedule for past or cancelled trips
        if (trip.isCompleted() || "cancelled".equals(trip.getStatus())) {
            Log.d(TAG, "Trip is completed or cancelled, not scheduling reminders");
            return;
        }
        
        long tripStartTime = trip.getStartDate();
        int daysUntil = trip.getDaysUntilTrip();
        
        // Get user's preferred reminder days
        int reminderDays = prefs.getReminderDays();
        
        Log.d(TAG, "Scheduling reminders for trip " + trip.getId() + 
                " (" + trip.getDestination() + "), days until: " + daysUntil);
        
        // 1. Schedule main reminder (X days before)
        if (daysUntil > reminderDays) {
            long reminderTime = calculateReminderTime(tripStartTime, reminderDays);
            scheduleAlarm(
                    trip.getId(),
                    reminderTime,
                    reminderDays,
                    TripReminderReceiver.REMINDER_TYPE_UPCOMING,
                    REQUEST_CODE_BASE
            );
            Log.d(TAG, "Scheduled main reminder for " + reminderDays + " days before");
        }
        
        // 2. Schedule tomorrow reminder (1 day before)
        if (daysUntil > 1) {
            long tomorrowReminderTime = calculateReminderTime(tripStartTime, 1);
            scheduleAlarm(
                    trip.getId(),
                    tomorrowReminderTime,
                    1,
                    TripReminderReceiver.REMINDER_TYPE_TOMORROW,
                    REQUEST_CODE_OFFSET_TOMORROW
            );
            Log.d(TAG, "Scheduled tomorrow reminder");
        }
        
        // 3. Schedule today reminder (day of trip, early morning)
        if (daysUntil >= 0) {
            long todayReminderTime = calculateReminderTime(tripStartTime, 0);
            // Only schedule if it's in the future
            if (todayReminderTime > System.currentTimeMillis()) {
                scheduleAlarm(
                        trip.getId(),
                        todayReminderTime,
                        0,
                        TripReminderReceiver.REMINDER_TYPE_TODAY,
                        REQUEST_CODE_OFFSET_TODAY
                );
                Log.d(TAG, "Scheduled today reminder");
            }
        }
        
        // 4. Schedule packing reminder (2 days before, afternoon)
        if (daysUntil > 2) {
            long packingReminderTime = calculatePackingReminderTime(tripStartTime);
            scheduleAlarm(
                    trip.getId(),
                    packingReminderTime,
                    2,
                    TripReminderReceiver.REMINDER_TYPE_PACKING,
                    REQUEST_CODE_OFFSET_PACKING
            );
            Log.d(TAG, "Scheduled packing reminder");
        }
    }
    
    /**
     * Cancel all reminders for a trip
     * 
     * @param tripId The trip ID
     */
    public void cancelReminders(long tripId) {
        Log.d(TAG, "Canceling reminders for trip " + tripId);
        
        // Cancel main reminder
        cancelAlarm(tripId, REQUEST_CODE_BASE);
        
        // Cancel tomorrow reminder
        cancelAlarm(tripId, REQUEST_CODE_OFFSET_TOMORROW);
        
        // Cancel today reminder
        cancelAlarm(tripId, REQUEST_CODE_OFFSET_TODAY);
        
        // Cancel packing reminder
        cancelAlarm(tripId, REQUEST_CODE_OFFSET_PACKING);
        
        // Also cancel any notifications
        NotificationHelper notificationHelper = new NotificationHelper(context);
        notificationHelper.cancelTripNotification(tripId);
    }
    
    /**
     * Reschedule all reminders for all upcoming trips
     * 
     * Called after device reboot or when preferences change
     */
    public void rescheduleAllReminders() {
        Log.d(TAG, "Rescheduling all reminders");
        
        AppDatabase.databaseWriteExecutor.execute(() -> {
            AppDatabase database = AppDatabase.getInstance(context);
            List<Trip> trips = database.tripDao().getAllTripsSync();
            
            for (Trip trip : trips) {
                if (!trip.isCompleted() && !"cancelled".equals(trip.getStatus())) {
                    scheduleReminders(trip);
                }
            }
            
            Log.d(TAG, "Rescheduled reminders for " + trips.size() + " trips");
        });
    }
    
    /**
     * Schedule an alarm
     * 
     * CONCEPT: AlarmManager
     * - setExactAndAllowWhileIdle() for exact timing even in Doze mode
     * - setExact() for exact timing (may be delayed in Doze)
     * - set() for inexact timing (battery efficient)
     * 
     * @param tripId Trip ID
     * @param triggerTime Time to trigger (milliseconds)
     * @param daysUntil Days until trip
     * @param reminderType Type of reminder
     * @param requestCodeOffset Offset for request code uniqueness
     */
    private void scheduleAlarm(long tripId, long triggerTime, int daysUntil, 
                               int reminderType, int requestCodeOffset) {
        
        Intent intent = new Intent(context, TripReminderReceiver.class);
        intent.setAction(TripReminderReceiver.ACTION_TRIP_REMINDER);
        intent.putExtra(TripReminderReceiver.EXTRA_TRIP_ID, tripId);
        intent.putExtra(TripReminderReceiver.EXTRA_DAYS_UNTIL, daysUntil);
        intent.putExtra(TripReminderReceiver.EXTRA_REMINDER_TYPE, reminderType);
        
        int requestCode = requestCodeOffset + (int) tripId;
        
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                requestCode,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        
        // Schedule the alarm
        if (alarmManager != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                // Android 6.0+ - use setExactAndAllowWhileIdle for Doze mode
                alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerTime,
                        pendingIntent
                );
            } else {
                // Older versions - use setExact
                alarmManager.setExact(
                        AlarmManager.RTC_WAKEUP,
                        triggerTime,
                        pendingIntent
                );
            }
            
            Log.d(TAG, "Alarm scheduled for " + DateUtils.formatDateTime(triggerTime) + 
                    " (request code: " + requestCode + ")");
        }
    }
    
    /**
     * Cancel an alarm
     * 
     * @param tripId Trip ID
     * @param requestCodeOffset Offset for request code
     */
    private void cancelAlarm(long tripId, int requestCodeOffset) {
        Intent intent = new Intent(context, TripReminderReceiver.class);
        intent.setAction(TripReminderReceiver.ACTION_TRIP_REMINDER);
        
        int requestCode = requestCodeOffset + (int) tripId;
        
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                requestCode,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        
        if (alarmManager != null) {
            alarmManager.cancel(pendingIntent);
            pendingIntent.cancel();
        }
    }
    
    /**
     * Calculate reminder time (X days before trip at REMINDER_HOUR:REMINDER_MINUTE)
     * 
     * @param tripStartTime Trip start time in milliseconds
     * @param daysBefore Days before trip
     * @return Reminder time in milliseconds
     */
    private long calculateReminderTime(long tripStartTime, int daysBefore) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(tripStartTime);
        
        // Subtract days
        calendar.add(Calendar.DAY_OF_MONTH, -daysBefore);
        
        // Set time to REMINDER_HOUR:REMINDER_MINUTE
        calendar.set(Calendar.HOUR_OF_DAY, REMINDER_HOUR);
        calendar.set(Calendar.MINUTE, REMINDER_MINUTE);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        
        return calendar.getTimeInMillis();
    }
    
    /**
     * Calculate packing reminder time (2 days before at 2:00 PM)
     * 
     * @param tripStartTime Trip start time in milliseconds
     * @return Packing reminder time in milliseconds
     */
    private long calculatePackingReminderTime(long tripStartTime) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(tripStartTime);
        
        // 2 days before
        calendar.add(Calendar.DAY_OF_MONTH, -2);
        
        // Set time to 2:00 PM
        calendar.set(Calendar.HOUR_OF_DAY, 14);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        
        return calendar.getTimeInMillis();
    }
    
    /**
     * Check if exact alarms are allowed (Android 12+)
     * 
     * @return true if exact alarms can be scheduled
     */
    public boolean canScheduleExactAlarms() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            return alarmManager != null && alarmManager.canScheduleExactAlarms();
        }
        return true; // Always allowed on older versions
    }
}
