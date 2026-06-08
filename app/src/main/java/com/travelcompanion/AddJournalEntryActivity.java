package com.travelcompanion;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.bumptech.glide.Glide;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.database.entities.JournalEntry;
import com.travelcompanion.utils.PermissionHelper;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * AddJournalEntryActivity.java - Add/Edit Journal Entry with Camera
 * 
 * CONCEPTS DEMONSTRATED:
 * - Camera intent with FileProvider
 * - Gallery picker
 * - Runtime permissions
 * - Activity result API
 * 
 * This activity allows users to create journal entries with photos.
 */
public class AddJournalEntryActivity extends AppCompatActivity {
    
    public static final String EXTRA_TRIP_ID = "extra_trip_id";
    public static final String EXTRA_ENTRY_ID = "extra_entry_id";
    
    private Toolbar toolbar;
    private TextInputEditText etTitle;
    private TextInputLayout tilTitle;
    private TextInputEditText etContent;
    private TextInputLayout tilContent;
    private TextInputEditText etLocation;
    private ImageView ivPhoto;
    private Button btnAddPhoto;
    private Button btnRemovePhoto;
    private Button btnSave;
    private AppDatabase database;
    private long tripId;
    private long entryId = -1;
    private boolean isEditMode = false;
    private JournalEntry currentEntry;
    
    private String currentPhotoPath;
    private Uri photoUri;
    
    // Activity Result Launchers
    private ActivityResultLauncher<Intent> cameraLauncher;
    private ActivityResultLauncher<Intent> galleryLauncher;
    private ActivityResultLauncher<String[]> permissionLauncher;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_journal_entry);
        
        tripId = getIntent().getLongExtra(EXTRA_TRIP_ID, -1);
        entryId = getIntent().getLongExtra(EXTRA_ENTRY_ID, -1);
        isEditMode = entryId != -1;
        
        if (tripId == -1) {
            Toast.makeText(this, R.string.error_loading_data, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        database = AppDatabase.getInstance(this);
        
        initializeViews();
        setupToolbar();
        setupActivityResultLaunchers();
        setupButtons();
        
        if (isEditMode) {
            loadEntry();
        }
    }
    
    private void initializeViews() {
        toolbar = findViewById(R.id.toolbar);
        etTitle = findViewById(R.id.et_title);
        tilTitle = findViewById(R.id.til_title);
        etContent = findViewById(R.id.et_content);
        tilContent = findViewById(R.id.til_content);
        etLocation = findViewById(R.id.et_location);
        ivPhoto = findViewById(R.id.iv_photo);
        btnAddPhoto = findViewById(R.id.btn_add_photo);
        btnRemovePhoto = findViewById(R.id.btn_remove_photo);
        btnSave = findViewById(R.id.btn_save);
    }
    
    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle( "Edit Entry" );
        }
    }
    private void setupActivityResultLaunchers() {
        // Camera launcher
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        // Photo was taken, display it
                        displayPhoto(currentPhotoPath);
                    }
                }
        );
        
        // Gallery launcher
        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri selectedImage = result.getData().getData();
                        if (selectedImage != null) {
                            currentPhotoPath = selectedImage.toString();
                            displayPhoto(currentPhotoPath);
                        }
                    }
                }
        );
        
        // Permission launcher
        permissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(),
                permissions -> {
                    boolean allGranted = true;
                    for (Boolean granted : permissions.values()) {
                        if (!granted) {
                            allGranted = false;
                            break;
                        }
                    }
                    if (allGranted) {
                        showPhotoOptionsDialog();
                    } else {
                        Toast.makeText(this, R.string.permission_denied, Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }
    
    private void setupButtons() {
        btnAddPhoto.setOnClickListener(v -> checkPermissionsAndShowOptions());
        btnRemovePhoto.setOnClickListener(v -> removePhoto());
        btnSave.setOnClickListener(v -> saveEntry());
    }
    
    private void loadEntry() {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            currentEntry = database.journalEntryDao().getEntryByIdSync(entryId);
            if (currentEntry != null) {
                runOnUiThread(() -> populateForm(currentEntry));
            }
        });
    }
    
    private void populateForm(JournalEntry entry) {
        etTitle.setText(entry.getTitle());
        etContent.setText(entry.getContent());
        etLocation.setText(entry.getLocation());
        
        if (entry.hasPhoto()) {
            currentPhotoPath = entry.getPhotoPath();
            displayPhoto(currentPhotoPath);
        }
    }
    private void checkPermissionsAndShowOptions() {
        if (PermissionHelper.hasCameraAndStoragePermissions(this)) {
            showPhotoOptionsDialog();
        } else {
            permissionLauncher.launch(PermissionHelper.getCameraPermissions());
        }
    }
    private void showPhotoOptionsDialog() {
        String[] options = {getString(R.string.take_photo), getString(R.string.choose_from_gallery)};
        
        new AlertDialog.Builder(this)
                .setTitle(R.string.add_photo)
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        openCamera();
                    } else {
                        openGallery();
                    }
                })
                .show();
    }
    private void openCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                Toast.makeText(this, R.string.error_camera, Toast.LENGTH_SHORT).show();
                return;
            }
            
            if (photoFile != null) {
                photoUri = FileProvider.getUriForFile(
                        this,
                        getPackageName() + ".fileprovider",
                        photoFile
                );
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
                cameraLauncher.launch(takePictureIntent);
            }
        }
    }
    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
                .format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(imageFileName, ".jpg", storageDir);
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        galleryLauncher.launch(intent);
    }
    private void displayPhoto(String path) {
        ivPhoto.setVisibility(View.VISIBLE);
        btnRemovePhoto.setVisibility(View.VISIBLE);
        
        if (path.startsWith("content://")) {
            Glide.with(this).load(Uri.parse(path)).centerCrop().into(ivPhoto);
        } else {
            Glide.with(this).load(new File(path)).centerCrop().into(ivPhoto);
        }
    }
    private void removePhoto() {
        currentPhotoPath = null;
        ivPhoto.setVisibility(View.GONE);
        btnRemovePhoto.setVisibility(View.GONE);
    }
    private void saveEntry() {
        String title = etTitle.getText().toString().trim();
        String content = etContent.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        
        // Validate
        if (TextUtils.isEmpty(title)) {
            tilTitle.setError(getString(R.string.error_title_required));
            return;
        }
        tilTitle.setError(null);
        
        if (TextUtils.isEmpty(content)) {
            tilContent.setError(getString(R.string.error_content_required));
            return;
        }
        tilContent.setError(null);
        
        // Create or update entry
        JournalEntry entry = isEditMode ? currentEntry : new JournalEntry();
        entry.setTripId(tripId);
        entry.setTitle(title);
        entry.setContent(content);
        entry.setLocation(location);
        entry.setPhotoPath(currentPhotoPath);
        
        AppDatabase.databaseWriteExecutor.execute(() -> {
            if (isEditMode) {
                database.journalEntryDao().update(entry);
            } else {
                database.journalEntryDao().insert(entry);
            }
            
            runOnUiThread(() -> {
                Toast.makeText(this, R.string.entry_saved, Toast.LENGTH_SHORT).show();
                finish();
            });
        });
    }
    
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
