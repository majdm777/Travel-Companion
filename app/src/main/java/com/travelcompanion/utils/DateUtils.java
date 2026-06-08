package com.travelcompanion.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * DateUtils.java - Date Formatting and Calculation Utilities
 * 
 * This utility class provides common date operations used throughout
 * the app for displaying dates, calculating durations, and more.
 */
public class DateUtils {
    
    // Common date format patterns
    public static final String FORMAT_DISPLAY = "MMM dd, yyyy";
    public static final String FORMAT_SHORT = "MM/dd/yy";
    public static final String FORMAT_ISO = "yyyy-MM-dd";
    public static final String FORMAT_DATETIME = "MMM dd, yyyy 'at' h:mm a";
    public static final String FORMAT_TIME = "h:mm a";
    public static final String FORMAT_DAY_MONTH = "MMM dd";
    public static final String FORMAT_MONTH_YEAR = "MMMM yyyy";
    
    // ==================== FORMATTING ====================
    
    /**
     * Format a timestamp to display format
     * @param timestamp Milliseconds since epoch
     * @return Formatted date string
     */
    public static String formatDate(long timestamp) {
        return formatDate(timestamp, FORMAT_DISPLAY);
    }
    
    /**
     * Format a timestamp with custom pattern
     * @param timestamp Milliseconds since epoch
     * @param pattern Date format pattern
     * @return Formatted date string
     */
    public static String formatDate(long timestamp, String pattern) {
        if (timestamp <= 0) return "";
        SimpleDateFormat sdf = new SimpleDateFormat(pattern, Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }
    
    /**
     * Format a timestamp to datetime format
     * @param timestamp Milliseconds since epoch
     * @return Formatted datetime string
     */
    public static String formatDateTime(long timestamp) {
        return formatDate(timestamp, FORMAT_DATETIME);
    }
    
    /**
     * Format a date range (e.g., "Jan 15 - Jan 22, 2024")
     * @param startTimestamp Start date timestamp
     * @param endTimestamp End date timestamp
     * @return Formatted date range string
     */
    public static String formatDateRange(long startTimestamp, long endTimestamp) {
        Calendar startCal = Calendar.getInstance();
        startCal.setTimeInMillis(startTimestamp);
        
        Calendar endCal = Calendar.getInstance();
        endCal.setTimeInMillis(endTimestamp);
        
        SimpleDateFormat startFormat;
        SimpleDateFormat endFormat = new SimpleDateFormat(FORMAT_DISPLAY, Locale.getDefault());
        
        if (startCal.get(Calendar.YEAR) == endCal.get(Calendar.YEAR)) {
            if (startCal.get(Calendar.MONTH) == endCal.get(Calendar.MONTH)) {
                // Same month and year: "Jan 15 - 22, 2024"
                startFormat = new SimpleDateFormat("MMM dd", Locale.getDefault());
                endFormat = new SimpleDateFormat("dd, yyyy", Locale.getDefault());
            } else {
                // Same year: "Jan 15 - Feb 22, 2024"
                startFormat = new SimpleDateFormat("MMM dd", Locale.getDefault());
            }
        } else {
            // Different years: "Dec 28, 2023 - Jan 5, 2024"
            startFormat = new SimpleDateFormat(FORMAT_DISPLAY, Locale.getDefault());
        }
        
        return startFormat.format(new Date(startTimestamp)) + " - " + 
               endFormat.format(new Date(endTimestamp));
    }
    
    // ==================== PARSING ====================
    
    /**
     * Parse a date string to timestamp
     * @param dateString The date string
     * @param pattern The format pattern
     * @return Timestamp in milliseconds, or -1 if parsing fails
     */
    public static long parseDate(String dateString, String pattern) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern, Locale.getDefault());
            Date date = sdf.parse(dateString);
            return date != null ? date.getTime() : -1;
        } catch (ParseException e) {
            return -1;
        }
    }
    
    // ==================== CALCULATIONS ====================
    
    /**
     * Calculate days between two dates
     * @param startTimestamp Start date timestamp
     * @param endTimestamp End date timestamp
     * @return Number of days
     */
    public static int daysBetween(long startTimestamp, long endTimestamp) {
        long diff = endTimestamp - startTimestamp;
        return (int) TimeUnit.MILLISECONDS.toDays(diff);
    }
    
    /**
     * Calculate days until a date from now
     * @param timestamp Target date timestamp
     * @return Days until date (negative if in past)
     */
    public static int daysUntil(long timestamp) {
        return daysBetween(System.currentTimeMillis(), timestamp);
    }
    
    /**
     * Calculate days since a date
     * @param timestamp Past date timestamp
     * @return Days since date
     */
    public static int daysSince(long timestamp) {
        return daysBetween(timestamp, System.currentTimeMillis());
    }
    
    /**
     * Get a human-readable relative time string
     * @param timestamp The timestamp
     * @return Relative time string (e.g., "2 days ago", "in 3 weeks")
     */
    public static String getRelativeTimeString(long timestamp) {
        long now = System.currentTimeMillis();
        long diff = timestamp - now;
        boolean isFuture = diff > 0;
        long absDiff = Math.abs(diff);
        
        long days = TimeUnit.MILLISECONDS.toDays(absDiff);
        
        if (days == 0) {
            long hours = TimeUnit.MILLISECONDS.toHours(absDiff);
            if (hours == 0) {
                return "Just now";
            } else if (hours == 1) {
                return isFuture ? "in 1 hour" : "1 hour ago";
            } else {
                return isFuture ? "in " + hours + " hours" : hours + " hours ago";
            }
        } else if (days == 1) {
            return isFuture ? "Tomorrow" : "Yesterday";
        } else if (days < 7) {
            return isFuture ? "in " + days + " days" : days + " days ago";
        } else if (days < 30) {
            long weeks = days / 7;
            return isFuture ? 
                    "in " + weeks + (weeks == 1 ? " week" : " weeks") :
                    weeks + (weeks == 1 ? " week" : " weeks") + " ago";
        } else if (days < 365) {
            long months = days / 30;
            return isFuture ?
                    "in " + months + (months == 1 ? " month" : " months") :
                    months + (months == 1 ? " month" : " months") + " ago";
        } else {
            long years = days / 365;
            return isFuture ?
                    "in " + years + (years == 1 ? " year" : " years") :
                    years + (years == 1 ? " year" : " years") + " ago";
        }
    }
    
    // ==================== DATE CHECKS ====================
    
    /**
     * Check if a date is today
     * @param timestamp The timestamp to check
     * @return true if the date is today
     */
    public static boolean isToday(long timestamp) {
        Calendar today = Calendar.getInstance();
        Calendar date = Calendar.getInstance();
        date.setTimeInMillis(timestamp);
        
        return today.get(Calendar.YEAR) == date.get(Calendar.YEAR) &&
               today.get(Calendar.DAY_OF_YEAR) == date.get(Calendar.DAY_OF_YEAR);
    }
    
    /**
     * Check if a date is in the past
     * @param timestamp The timestamp to check
     * @return true if the date is before today
     */
    public static boolean isPast(long timestamp) {
        return timestamp < getStartOfDay(System.currentTimeMillis());
    }
    
    /**
     * Check if a date is in the future
     * @param timestamp The timestamp to check
     * @return true if the date is after today
     */
    public static boolean isFuture(long timestamp) {
        return timestamp > getEndOfDay(System.currentTimeMillis());
    }
    
    /**
     * Check if a timestamp is within a date range
     * @param timestamp The timestamp to check
     * @param startTimestamp Start of range
     * @param endTimestamp End of range
     * @return true if timestamp is within range
     */
    public static boolean isWithinRange(long timestamp, long startTimestamp, long endTimestamp) {
        return timestamp >= startTimestamp && timestamp <= endTimestamp;
    }
    
    // ==================== DATE MANIPULATION ====================
    
    /**
     * Get the start of day (midnight) for a timestamp
     * @param timestamp Any timestamp during the day
     * @return Timestamp at midnight
     */
    public static long getStartOfDay(long timestamp) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }
    
    /**
     * Get the end of day (23:59:59.999) for a timestamp
     * @param timestamp Any timestamp during the day
     * @return Timestamp at end of day
     */
    public static long getEndOfDay(long timestamp) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal.getTimeInMillis();
    }
    
    /**
     * Add days to a timestamp
     * @param timestamp Base timestamp
     * @param days Number of days to add (can be negative)
     * @return New timestamp
     */
    public static long addDays(long timestamp, int days) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        cal.add(Calendar.DAY_OF_MONTH, days);
        return cal.getTimeInMillis();
    }
    
    /**
     * Get timestamp for today at midnight
     * @return Today's midnight timestamp
     */
    public static long getTodayStart() {
        return getStartOfDay(System.currentTimeMillis());
    }
    
    /**
     * Get timestamp for tomorrow at midnight
     * @return Tomorrow's midnight timestamp
     */
    public static long getTomorrowStart() {
        return addDays(getTodayStart(), 1);
    }
}
