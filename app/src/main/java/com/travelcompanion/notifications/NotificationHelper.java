package com.travelcompanion.notifications;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.travelcompanion.R;
import com.travelcompanion.TripDetailsActivity;
import com.travelcompanion.database.entities.Trip;
import com.travelcompanion.utils.DateUtils;

/**
 * NotificationHelper.java - Notification Builder and Channel Manager
 * 
 * CONCEPTS DEMONSTRATED:
 * - NotificationChannel for Android 8.0+ (API 26+)
 * - NotificationCompat.Builder for backward compatibility
 * - PendingIntent for notification actions
 * - Notification importance levels
 * 
 * This class handles creating notification channels and building
 * notifications for trip reminders.
 */
public class NotificationHelper {
    
    // Notification Channel IDs
    public static final String CHANNEL_TRIP_REMINDERS = "trip_reminders";
    public static final String CHANNEL_TRIP_UPDATES = "trip_updates";
    
    // Notification IDs (use trip ID as base to ensure uniqueness)
    private static final int NOTIFICATION_ID_BASE = 1000;
    
    private final Context context;
    private final NotificationManagerCompat notificationManager;
    
    /**
     * Constructor - creates notification channels on initialization
     * @param context Application context
     */
    public NotificationHelper(Context context) {
        this.context = context.getApplicationContext();
        this.notificationManager = NotificationManagerCompat.from(this.context);
        
        // Create notification channels (required for Android 8.0+)
        createNotificationChannels();
    }
    
    /**
     * Create notification channels for Android 8.0+ (API 26+)
     * 
     * CONCEPT: Notification Channels
     * - Required for Android 8.0 and above
     * - Allow users to control notification settings per channel
     * - Must be created before posting notifications
     */
    private void createNotificationChannels() {
        // Only needed for Android 8.0 (API 26) and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationManager manager = context.getSystemService(NotificationManager.class);
            
            if (manager != null) {
                // Trip Reminders Channel - High importance for upcoming trips
                NotificationChannel remindersChannel = new NotificationChannel(
                        CHANNEL_TRIP_REMINDERS,
                        "Trip Reminders",
                        NotificationManager.IMPORTANCE_HIGH
                );
                remindersChannel.setDescription("Notifications for upcoming trip reminders");
                remindersChannel.enableVibration(true);
                remindersChannel.setVibrationPattern(new long[]{0, 250, 250, 250});
                remindersChannel.enableLights(true);
                remindersChannel.setLightColor(context.getColor(R.color.primary));
                remindersChannel.setShowBadge(true);
                manager.createNotificationChannel(remindersChannel);
                
                // Trip Updates Channel - Default importance for general updates
                NotificationChannel updatesChannel = new NotificationChannel(
                        CHANNEL_TRIP_UPDATES,
                        "Trip Updates",
                        NotificationManager.IMPORTANCE_DEFAULT
                );
                updatesChannel.setDescription("General trip update notifications");
                updatesChannel.setShowBadge(true);
                manager.createNotificationChannel(updatesChannel);
            }
        }
    }
    
    /**
     * Show a trip reminder notification
     * 
     * @param trip The trip to remind about
     * @param daysUntil Days until the trip starts
     */
    public void showTripReminderNotification(Trip trip, int daysUntil) {
        // Create intent to open trip details when notification is tapped
        Intent intent = new Intent(context, TripDetailsActivity.class);
        intent.putExtra(TripDetailsActivity.EXTRA_TRIP_ID, trip.getId());
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        
        // Create PendingIntent
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                (int) trip.getId(), // Use trip ID as request code for uniqueness
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        
        // Build notification title and content
        String title;
        String content;
        
        if (daysUntil == 0) {
            title = "Trip Today!";
            content = "Your trip to " + trip.getDestination() + " starts today!";
        } else if (daysUntil == 1) {
            title = "Trip Tomorrow!";
            content = "Your trip to " + trip.getDestination() + " starts tomorrow!";
        } else {
            title = "Upcoming Trip Reminder";
            content = "Your trip to " + trip.getDestination() + " is in " + daysUntil + " days!";
        }
        
        // Add trip dates to expanded notification
        String dateRange = DateUtils.formatDateRange(trip.getStartDate(), trip.getEndDate());
        String bigText = content + "\n\nDates: " + dateRange;
        
        // Check packing status if available
        bigText += "\n\nDon't forget to check your packing list!";
        
        // Build the notification
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_TRIP_REMINDERS)
                .setSmallIcon(R.drawable.ic_travel)
                .setContentTitle(title)
                .setContentText(content)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(bigText))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setCategory(NotificationCompat.CATEGORY_REMINDER)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setColor(context.getResources().getColor(R.color.primary, null))
                .setDefaults(NotificationCompat.DEFAULT_ALL);
        
        // Add action buttons
        // View Trip action
        builder.addAction(
                R.drawable.ic_info,
                "View Trip",
                pendingIntent
        );
        
        // Packing List action
        Intent packingIntent = new Intent(context, com.travelcompanion.PackingListActivity.class);
        packingIntent.putExtra(com.travelcompanion.PackingListActivity.EXTRA_TRIP_ID, trip.getId());
        packingIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        
        PendingIntent packingPendingIntent = PendingIntent.getActivity(
                context,
                (int) (trip.getId() + 10000), // Different request code
                packingIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        
        builder.addAction(
                R.drawable.ic_checklist,
                "Packing List",
                packingPendingIntent
        );
        
        // Show the notification
        int notificationId = getNotificationId(trip.getId());
        notificationManager.notify(notificationId, builder.build());
    }
    
    /**
     * Show a notification that a trip is starting today
     * 
     * @param trip The trip starting today
     */
    public void showTripStartingTodayNotification(Trip trip) {
        showTripReminderNotification(trip, 0);
    }
    
    /**
     * Show a notification for trip status update
     * 
     * @param trip The trip that was updated
     * @param message The update message
     */
    public void showTripUpdateNotification(Trip trip, String message) {
        Intent intent = new Intent(context, TripDetailsActivity.class);
        intent.putExtra(TripDetailsActivity.EXTRA_TRIP_ID, trip.getId());
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                (int) trip.getId(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_TRIP_UPDATES)
                .setSmallIcon(R.drawable.ic_travel)
                .setContentTitle(trip.getDestination())
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setColor(context.getResources().getColor(R.color.primary, null));
        
        int notificationId = getNotificationId(trip.getId()) + 500; // Offset for update notifications
        notificationManager.notify(notificationId, builder.build());
    }
    
    /**
     * Show a packing reminder notification
     * 
     * @param trip The trip to remind about packing
     * @param packedCount Number of items packed
     * @param totalCount Total number of items
     */
    public void showPackingReminderNotification(Trip trip, int packedCount, int totalCount) {
        if (packedCount >= totalCount) {
            return; // All packed, no reminder needed
        }
        
        Intent intent = new Intent(context, com.travelcompanion.PackingListActivity.class);
        intent.putExtra(com.travelcompanion.PackingListActivity.EXTRA_TRIP_ID, trip.getId());
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                (int) (trip.getId() + 20000),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        
        int remaining = totalCount - packedCount;
        String content = remaining + " item" + (remaining == 1 ? "" : "s") + " left to pack for " + trip.getDestination();
        
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_TRIP_REMINDERS)
                .setSmallIcon(R.drawable.ic_checklist)
                .setContentTitle("Packing Reminder")
                .setContentText(content)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setColor(context.getResources().getColor(R.color.accent, null))
                .setProgress(totalCount, packedCount, false);
        
        int notificationId = getNotificationId(trip.getId()) + 600;
        notificationManager.notify(notificationId, builder.build());
    }
    
    /**
     * Cancel a specific trip's reminder notification
     * 
     * @param tripId The trip ID
     */
    public void cancelTripNotification(long tripId) {
        int notificationId = getNotificationId(tripId);
        notificationManager.cancel(notificationId);
        notificationManager.cancel(notificationId + 500); // Update notification
        notificationManager.cancel(notificationId + 600); // Packing notification
    }
    
    /**
     * Cancel all notifications
     */
    public void cancelAllNotifications() {
        notificationManager.cancelAll();
    }
    
    /**
     * Generate a unique notification ID from trip ID
     * 
     * @param tripId The trip ID
     * @return Unique notification ID
     */
    private int getNotificationId(long tripId) {
        return NOTIFICATION_ID_BASE + (int) tripId;
    }
    
    /**
     * Check if notifications are enabled for the app
     * 
     * @return true if notifications are enabled
     */
    public boolean areNotificationsEnabled() {
        return notificationManager.areNotificationsEnabled();
    }
    
    /**
     * Check if a specific channel is enabled (Android 8.0+)
     * 
     * @param channelId The channel ID to check
     * @return true if channel is enabled or if below Android 8.0
     */
    public boolean isChannelEnabled(String channelId) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationManager manager = context.getSystemService(NotificationManager.class);
            if (manager != null) {
                NotificationChannel channel = manager.getNotificationChannel(channelId);
                if (channel != null) {
                    return channel.getImportance() != NotificationManager.IMPORTANCE_NONE;
                }
            }
            return false;
        }
        return true; // Below Android 8.0, channels don't exist
    }
}
