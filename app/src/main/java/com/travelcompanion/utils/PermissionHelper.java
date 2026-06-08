package com.travelcompanion.utils;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.activity.result.ActivityResultLauncher;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/**
 * PermissionHelper.java - Runtime Permission Utilities
 * 
 * CONCEPT: Runtime Permissions
 * - Android 6.0+ requires runtime permission requests for dangerous permissions
 * - Camera and storage permissions are needed for the travel journal
 * - This helper simplifies permission checking and requesting
 * 
 * Usage:
 * 1. Check if permission is granted with hasXxxPermission()
 * 2. If not, request with requestXxxPermission()
 * 3. Handle result in onRequestPermissionsResult()
 */
public class PermissionHelper {
    
    // Request codes for permission callbacks
    public static final int REQUEST_CAMERA_PERMISSION = 100;
    public static final int REQUEST_STORAGE_PERMISSION = 101;
    public static final int REQUEST_CAMERA_AND_STORAGE = 102;
    
    // ==================== CAMERA PERMISSION ====================
    
    /**
     * Check if camera permission is granted
     * @param context Application context
     * @return true if permission is granted
     */
    public static boolean hasCameraPermission(Context context) {
        return ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED;
    }
    
    /**
     * Request camera permission
     * @param activity The activity requesting permission
     */
    public static void requestCameraPermission(Activity activity) {
        ActivityCompat.requestPermissions(
                activity,
                new String[]{Manifest.permission.CAMERA},
                REQUEST_CAMERA_PERMISSION
        );
    }
    
    /**
     * Check if we should show rationale for camera permission
     * @param activity The activity
     * @return true if rationale should be shown
     */
    public static boolean shouldShowCameraRationale(Activity activity) {
        return ActivityCompat.shouldShowRequestPermissionRationale(
                activity, Manifest.permission.CAMERA);
    }
    
    // ==================== STORAGE PERMISSION ====================
    
    /**
     * Check if storage read permission is granted
     * Handles different API levels
     * @param context Application context
     * @return true if permission is granted
     */
    public static boolean hasStorageReadPermission(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Android 13+ uses READ_MEDIA_IMAGES
            return ContextCompat.checkSelfPermission(context, 
                    Manifest.permission.READ_MEDIA_IMAGES)
                    == PackageManager.PERMISSION_GRANTED;
        } else {
            // Older versions use READ_EXTERNAL_STORAGE
            return ContextCompat.checkSelfPermission(context,
                    Manifest.permission.READ_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED;
        }
    }
    
    /**
     * Check if storage write permission is granted
     * Only needed for API < 29
     * @param context Application context
     * @return true if permission is granted or not needed
     */
    public static boolean hasStorageWritePermission(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // Android 10+ uses scoped storage, no write permission needed
            return true;
        } else {
            return ContextCompat.checkSelfPermission(context,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED;
        }
    }
    
    /**
     * Request storage permissions
     * @param activity The activity requesting permission
     */
    public static void requestStoragePermission(Activity activity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Android 13+
            ActivityCompat.requestPermissions(
                    activity,
                    new String[]{Manifest.permission.READ_MEDIA_IMAGES},
                    REQUEST_STORAGE_PERMISSION
            );
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // Android 10-12
            ActivityCompat.requestPermissions(
                    activity,
                    new String[]{Manifest.permission.READ_EXTERNAL_STORAGE},
                    REQUEST_STORAGE_PERMISSION
            );
        } else {
            // Android 9 and below
            ActivityCompat.requestPermissions(
                    activity,
                    new String[]{
                            Manifest.permission.READ_EXTERNAL_STORAGE,
                            Manifest.permission.WRITE_EXTERNAL_STORAGE
                    },
                    REQUEST_STORAGE_PERMISSION
            );
        }
    }
    
    /**
     * Check if we should show rationale for storage permission
     * @param activity The activity
     * @return true if rationale should be shown
     */
    public static boolean shouldShowStorageRationale(Activity activity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ActivityCompat.shouldShowRequestPermissionRationale(
                    activity, Manifest.permission.READ_MEDIA_IMAGES);
        } else {
            return ActivityCompat.shouldShowRequestPermissionRationale(
                    activity, Manifest.permission.READ_EXTERNAL_STORAGE);
        }
    }
    
    // ==================== COMBINED PERMISSIONS ====================
    
    /**
     * Check if both camera and storage permissions are granted
     * @param context Application context
     * @return true if both permissions are granted
     */
    public static boolean hasCameraAndStoragePermissions(Context context) {
        return hasCameraPermission(context) && hasStorageReadPermission(context);
    }
    
    /**
     * Request both camera and storage permissions
     * @param activity The activity requesting permissions
     */
    public static void requestCameraAndStoragePermissions(Activity activity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Android 13+
            ActivityCompat.requestPermissions(
                    activity,
                    new String[]{
                            Manifest.permission.CAMERA,
                            Manifest.permission.READ_MEDIA_IMAGES
                    },
                    REQUEST_CAMERA_AND_STORAGE
            );
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // Android 10-12
            ActivityCompat.requestPermissions(
                    activity,
                    new String[]{
                            Manifest.permission.CAMERA,
                            Manifest.permission.READ_EXTERNAL_STORAGE
                    },
                    REQUEST_CAMERA_AND_STORAGE
            );
        } else {
            // Android 9 and below
            ActivityCompat.requestPermissions(
                    activity,
                    new String[]{
                            Manifest.permission.CAMERA,
                            Manifest.permission.READ_EXTERNAL_STORAGE,
                            Manifest.permission.WRITE_EXTERNAL_STORAGE
                    },
                    REQUEST_CAMERA_AND_STORAGE
            );
        }
    }
    
    // ==================== PERMISSION RESULT HANDLING ====================
    
    /**
     * Check if all permissions in the result were granted
     * @param grantResults The grant results array
     * @return true if all permissions were granted
     */
    public static boolean allPermissionsGranted(int[] grantResults) {
        if (grantResults.length == 0) {
            return false;
        }
        for (int result : grantResults) {
            if (result != PackageManager.PERMISSION_GRANTED) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Get the appropriate storage permission string for the current API level
     * @return The permission string
     */
    public static String getStoragePermissionString() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return Manifest.permission.READ_MEDIA_IMAGES;
        } else {
            return Manifest.permission.READ_EXTERNAL_STORAGE;
        }
    }
    
    /**
     * Get all permissions needed for camera functionality
     * @return Array of permission strings
     */
    public static String[] getCameraPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return new String[]{
                    Manifest.permission.CAMERA,
                    Manifest.permission.READ_MEDIA_IMAGES
            };
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            return new String[]{
                    Manifest.permission.CAMERA,
                    Manifest.permission.READ_EXTERNAL_STORAGE
            };
        } else {
            return new String[]{
                    Manifest.permission.CAMERA,
                    Manifest.permission.READ_EXTERNAL_STORAGE,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
            };
        }
    }
}
