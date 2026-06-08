package com.travelcompanion.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/**
 * BootCompletedReceiver.java - Reschedule Alarms After Boot
 * 
 * CONCEPTS DEMONSTRATED:
 * - BOOT_COMPLETED broadcast receiver
 * - Alarm persistence across reboots
 * - MY_PACKAGE_REPLACED for app updates
 * 
 * This receiver is triggered when the device boots up or when
 * the app is updated. It reschedules all trip reminder alarms
 * since AlarmManager alarms are lost on reboot.
 */
public class BootCompletedReceiver extends BroadcastReceiver {
    
    private static final String TAG = "BootCompletedReceiver";
    
    /**
     * Called when the device boots or app is updated
     * 
     * CONCEPT: BOOT_COMPLETED
     * - Alarms set with AlarmManager are cleared on device reboot
     * - This receiver reschedules all alarms when device boots
     * - Also handles app updates (MY_PACKAGE_REPLACED)
     * 
     * @param context The Context in which the receiver is running
     * @param intent The Intent being received
     */
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        Log.d(TAG, "Received broadcast: " + action);
        
        if (Intent.ACTION_BOOT_COMPLETED.equals(action) ||
            Intent.ACTION_MY_PACKAGE_REPLACED.equals(action) ||
            "android.intent.action.QUICKBOOT_POWERON".equals(action)) {
            
            Log.d(TAG, "Device booted or app updated, rescheduling all reminders");
            
            // Reschedule all trip reminders
            TripReminderScheduler scheduler = new TripReminderScheduler(context);
            scheduler.rescheduleAllReminders();
        }
    }
}
