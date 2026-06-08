package com.travelcompanion;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.database.entities.Trip;
import com.travelcompanion.notifications.TripReminderScheduler;
import com.travelcompanion.utils.DateUtils;

import java.util.Calendar;

/**
 * AddEditTripActivity.java - Add or Edit Trip Form
 * 
 * CONCEPTS DEMONSTRATED:
 * - EditText and TextInputLayout for text input
 * - DatePicker dialog for date selection
 * - Spinner for dropdown selection
 * - RadioButtons for single choice
 * - CheckBoxes for multiple choices
 * - Form validation
 * - Activity result and data passing
 * - AlarmManager scheduling for trip reminders
 * 
 * This activity provides a form for creating new trips or editing existing ones.
 * When a trip is saved, reminders are automatically scheduled using AlarmManager.
 */
public class AddEditTripActivity extends AppCompatActivity {
    
    // Intent extras
    public static final String EXTRA_TRIP_ID = "extra_trip_id";
    
    // UI Components
    private Toolbar toolbar;
    private TextInputEditText etDestination;
    private TextInputLayout tilDestination;
    private TextView tvStartDate;
    private TextView tvEndDate;
    private TextInputEditText etBudget;
    private TextInputLayout tilBudget;
    private Spinner spinnerTransportation;
    private Spinner spinnerAccommodation;
    private RadioGroup rgTripType;
    private RadioButton rbLeisure, rbBusiness, rbAdventure, rbFamily;
    private CheckBox cbWifi, cbParking, cbBreakfast, cbPetFriendly;
    private TextInputEditText etNotes;
    private Button btnSave;
    private Button btnDelete;
    
    // Data
    private AppDatabase database;
    private Trip currentTrip;
    private long tripId = -1;
    private boolean isEditMode = false;
    
    // Reminder scheduler
    private TripReminderScheduler reminderScheduler;
    
    // Selected dates
    private long selectedStartDate = 0;
    private long selectedEndDate = 0;
    
    // State keys
    private static final String KEY_START_DATE = "start_date";
    private static final String KEY_END_DATE = "end_date";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_trip);
        
        // Get database
        database = AppDatabase.getInstance(this);
        
        // Initialize reminder scheduler
        reminderScheduler = new TripReminderScheduler(this);
        
        // Check if editing existing trip
        tripId = getIntent().getLongExtra(EXTRA_TRIP_ID, -1);
        isEditMode = tripId != -1;
        
        // Initialize views
        initializeViews();
        setupToolbar();
        setupSpinners();
        setupDatePickers();
        setupButtons();
        
        // Restore state or load trip
        if (savedInstanceState != null) {
            selectedStartDate = savedInstanceState.getLong(KEY_START_DATE, 0);
            selectedEndDate = savedInstanceState.getLong(KEY_END_DATE, 0);
            updateDateDisplays();
        } else if (isEditMode) {
            loadTrip();
        }
    }
    private void initializeViews() {
        toolbar = findViewById(R.id.toolbar);
        etDestination = findViewById(R.id.et_destination);
        tilDestination = findViewById(R.id.til_destination);
        tvStartDate = findViewById(R.id.tv_start_date);
        tvEndDate = findViewById(R.id.tv_end_date);
        etBudget = findViewById(R.id.et_budget);
        tilBudget = findViewById(R.id.til_budget);
        spinnerTransportation = findViewById(R.id.spinner_transportation);
        spinnerAccommodation = findViewById(R.id.spinner_accommodation);
        rgTripType = findViewById(R.id.rg_trip_type);
        rbLeisure = findViewById(R.id.rb_leisure);
        rbBusiness = findViewById(R.id.rb_business);
        rbAdventure = findViewById(R.id.rb_adventure);
        rbFamily = findViewById(R.id.rb_family);
        cbWifi = findViewById(R.id.cb_wifi);
        cbParking = findViewById(R.id.cb_parking);
        cbBreakfast = findViewById(R.id.cb_breakfast);
        cbPetFriendly = findViewById(R.id.cb_pet_friendly);
        etNotes = findViewById(R.id.et_notes);
        btnSave = findViewById(R.id.btn_save);
        btnDelete = findViewById(R.id.btn_delete);
        
        // Show delete button only in edit mode
        btnDelete.setVisibility(isEditMode ? View.VISIBLE : View.GONE);
    }
    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(isEditMode ? R.string.edit_trip : R.string.add_trip);
        }
    }
    private void setupSpinners() {
        // Transportation spinner
        ArrayAdapter<CharSequence> transportAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.transportation_options,
                android.R.layout.simple_spinner_item
        );
        transportAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTransportation.setAdapter(transportAdapter);
        
        // Accommodation spinner
        ArrayAdapter<CharSequence> accommodationAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.accommodation_options,
                android.R.layout.simple_spinner_item
        );
        accommodationAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAccommodation.setAdapter(accommodationAdapter);
    }
    private void setupDatePickers() {
        tvStartDate.setOnClickListener(v -> showDatePicker(true));
        tvEndDate.setOnClickListener(v -> showDatePicker(false));
    }
    private void showDatePicker(boolean isStartDate) {
        Calendar calendar = Calendar.getInstance();
        
        // Set initial date
        if (isStartDate && selectedStartDate > 0) {
            calendar.setTimeInMillis(selectedStartDate);
        } else if (!isStartDate && selectedEndDate > 0) {
            calendar.setTimeInMillis(selectedEndDate);
        }
        
        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    Calendar selected = Calendar.getInstance();
                    selected.set(year, month, dayOfMonth, 0, 0, 0);
                    selected.set(Calendar.MILLISECOND, 0);
                    
                    if (isStartDate) {
                        selectedStartDate = selected.getTimeInMillis();
                        tvStartDate.setText(DateUtils.formatDate(selectedStartDate));
                    } else {
                        selectedEndDate = selected.getTimeInMillis();
                        tvEndDate.setText(DateUtils.formatDate(selectedEndDate));
                    }
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        
        // Set minimum date for end date picker
        if (!isStartDate && selectedStartDate > 0) {
            dialog.getDatePicker().setMinDate(selectedStartDate);
        }
        
        dialog.show();
    }
    private void setupButtons() {
        btnSave.setOnClickListener(v -> saveTrip());
        btnDelete.setOnClickListener(v -> showDeleteConfirmation());
    }
    private void loadTrip() {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            currentTrip = database.tripDao().getTripByIdSync(tripId);
            
            if (currentTrip != null) {
                runOnUiThread(() -> populateForm(currentTrip));
            } else {
                runOnUiThread(() -> {
                    Toast.makeText(this, R.string.error_loading_data, Toast.LENGTH_SHORT).show();
                    finish();
                });
            }
        });
    }
    private void populateForm(Trip trip) {
        etDestination.setText(trip.getDestination());
        
        selectedStartDate = trip.getStartDate();
        selectedEndDate = trip.getEndDate();
        updateDateDisplays();
        
        etBudget.setText(String.valueOf(trip.getBudget()));
        
        // Set spinners
        setSpinnerSelection(spinnerTransportation, trip.getTransportation());
        setSpinnerSelection(spinnerAccommodation, trip.getAccommodation());
        
        // Set trip type radio
        String tripType = trip.getTripType();
        if (tripType != null) {
            switch (tripType) {
                case "leisure": rbLeisure.setChecked(true); break;
                case "business": rbBusiness.setChecked(true); break;
                case "adventure": rbAdventure.setChecked(true); break;
                case "family": rbFamily.setChecked(true); break;
            }
        }
        
        // Set checkboxes
        cbWifi.setChecked(trip.isNeedsWifi());
        cbParking.setChecked(trip.isNeedsParking());
        cbBreakfast.setChecked(trip.isBreakfastIncluded());
        cbPetFriendly.setChecked(trip.isPetFriendly());
        
        etNotes.setText(trip.getNotes());
    }
    private void setSpinnerSelection(Spinner spinner, String value) {
        if (value == null) return;
        
        ArrayAdapter adapter = (ArrayAdapter) spinner.getAdapter();
        for (int i = 0; i < adapter.getCount(); i++) {
            if (adapter.getItem(i).toString().equals(value)) {
                spinner.setSelection(i);
                break;
            }
        }
    }
    private void updateDateDisplays() {
        if (selectedStartDate > 0) {
            tvStartDate.setText(DateUtils.formatDate(selectedStartDate));
        }
        if (selectedEndDate > 0) {
            tvEndDate.setText(DateUtils.formatDate(selectedEndDate));
        }
    }
    private void saveTrip() {
        // Validate destination
        String destination = etDestination.getText().toString().trim();
        if (TextUtils.isEmpty(destination)) {
            tilDestination.setError(getString(R.string.error_destination_required));
            etDestination.requestFocus();
            return;
        }
        tilDestination.setError(null);
        
        // Validate dates
        if (selectedStartDate == 0 || selectedEndDate == 0) {
            Toast.makeText(this, R.string.error_dates_required, Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (selectedEndDate < selectedStartDate) {
            Toast.makeText(this, R.string.error_invalid_dates, Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Validate budget
        String budgetStr = etBudget.getText().toString().trim();
        double budget = 0;
        if (!TextUtils.isEmpty(budgetStr)) {
            try {
                budget = Double.parseDouble(budgetStr);
            } catch (NumberFormatException e) {
                tilBudget.setError(getString(R.string.error_invalid_budget));
                etBudget.requestFocus();
                return;
            }
        }
        tilBudget.setError(null);
        
        // Create or update trip
        Trip trip = isEditMode ? currentTrip : new Trip();
        trip.setDestination(destination);
        trip.setStartDate(selectedStartDate);
        trip.setEndDate(selectedEndDate);
        trip.setBudget(budget);
        trip.setTransportation(spinnerTransportation.getSelectedItem().toString());
        trip.setAccommodation(spinnerAccommodation.getSelectedItem().toString());
        
        // Get trip type
        int selectedTypeId = rgTripType.getCheckedRadioButtonId();
        if (selectedTypeId == R.id.rb_leisure) trip.setTripType("leisure");
        else if (selectedTypeId == R.id.rb_business) trip.setTripType("business");
        else if (selectedTypeId == R.id.rb_adventure) trip.setTripType("adventure");
        else if (selectedTypeId == R.id.rb_family) trip.setTripType("family");
        
        // Get checkbox values
        trip.setNeedsWifi(cbWifi.isChecked());
        trip.setNeedsParking(cbParking.isChecked());
        trip.setBreakfastIncluded(cbBreakfast.isChecked());
        trip.setPetFriendly(cbPetFriendly.isChecked());
        
        trip.setNotes(etNotes.getText().toString().trim());
        trip.updateStatus();
        
        // Save to database and schedule reminders
        Trip finalTrip = trip;
        AppDatabase.databaseWriteExecutor.execute(() -> {
            long savedTripId;
            if (isEditMode) {
                database.tripDao().update(finalTrip);
                savedTripId = finalTrip.getId();
            } else {
                savedTripId = database.tripDao().insert(finalTrip);
                finalTrip.setId(savedTripId);
            }
            
            // Schedule reminders for the trip
            // This handles both new trips and updated trips
            reminderScheduler.scheduleReminders(finalTrip);
            
            runOnUiThread(() -> {
                Toast.makeText(this, R.string.trip_saved, Toast.LENGTH_SHORT).show();
                finish();
            });
        });
    }
    private void showDeleteConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.confirm_delete)
                .setMessage(R.string.delete_trip_message)
                .setPositiveButton(R.string.yes_delete, (dialog, which) -> deleteTrip())
                .setNegativeButton(R.string.cancel, null)
                .show();
    }
    private void deleteTrip() {
        if (currentTrip != null) {
            final long deletedTripId = currentTrip.getId();
            
            AppDatabase.databaseWriteExecutor.execute(() -> {
                // Cancel reminders before deleting
                reminderScheduler.cancelReminders(deletedTripId);
                
                // Delete from database
                database.tripDao().delete(currentTrip);
                
                runOnUiThread(() -> {
                    Toast.makeText(this, R.string.trip_deleted, Toast.LENGTH_SHORT).show();
                    finish();
                });
            });
        }
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putLong(KEY_START_DATE, selectedStartDate);
        outState.putLong(KEY_END_DATE, selectedEndDate);
    }
}
