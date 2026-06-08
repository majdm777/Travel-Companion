package com.travelcompanion;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.database.entities.Trip;
import com.travelcompanion.utils.DateUtils;
import com.travelcompanion.utils.PreferencesManager;
public class TripDetailsActivity extends AppCompatActivity {
    public static final String EXTRA_TRIP_ID = "extra_trip_id";

    private Toolbar toolbar;
    private BottomNavigationView bottomNav;
    private View overviewContent;
    private TextView tvDestination;
    private TextView tvDates;
    private TextView tvDuration;
    private TextView tvBudget;
    private TextView tvSpent;
    private TextView tvRemaining;
    private TextView tvTransportation;
    private TextView tvAccommodation;
    private TextView tvTripType;
    private TextView tvNotes;
    private View btnOpenMaps;
    private AppDatabase database;
    private long tripId;
    private Trip currentTrip;
    private PreferencesManager prefs;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);
        
        // Get trip ID from intent
        tripId = getIntent().getLongExtra(EXTRA_TRIP_ID, -1);
        if (tripId == -1) {
            Toast.makeText(this, R.string.error_loading_data, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        // Initialize
        database = AppDatabase.getInstance(this);
        prefs = PreferencesManager.getInstance(this);
        
        // Setup views
        initializeViews();
        setupToolbar();
        setupBottomNavigation();
        loadTrip();
    }
    private void initializeViews() {
        toolbar = findViewById(R.id.toolbar);
        bottomNav = findViewById(R.id.bottom_navigation);
//        fab = findViewById(R.id.fab);
        

        overviewContent = findViewById(R.id.overview_content);
        tvDestination = findViewById(R.id.tv_destination);
        tvDates = findViewById(R.id.tv_dates);
        tvDuration = findViewById(R.id.tv_duration);
        tvBudget = findViewById(R.id.tv_budget);
        tvSpent = findViewById(R.id.tv_spent);
        tvRemaining = findViewById(R.id.tv_remaining);
        tvTransportation = findViewById(R.id.tv_transportation);
        tvAccommodation = findViewById(R.id.tv_accommodation);
        tvTripType = findViewById(R.id.tv_trip_type);
        tvNotes = findViewById(R.id.tv_notes);
        btnOpenMaps = findViewById(R.id.btn_open_maps);
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.trip_details);
        }
    }
    private void setupBottomNavigation() {
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            
            if (itemId == R.id.nav_overview) {
                showOverview();
//                fab.hide();
                return true;
            } else if (itemId == R.id.nav_packing) {
                openPackingList();
                return true;
            } else if (itemId == R.id.nav_journal) {
                openJournal();
                return true;
            }
            
            return false;
        });
    }
    

//    private void setupFab() {
//        fab.setOnClickListener(v -> {
//            Intent intent = new Intent(this, AddEditTripActivity.class);
//            intent.putExtra(AddEditTripActivity.EXTRA_TRIP_ID, tripId);
//            startActivity(intent);
//        });
//    }
    

    private void loadTrip() {
        database.tripDao().getTripById(tripId).observe(this, trip -> {
            if (trip != null) {
                currentTrip = trip;
                displayTripDetails(trip);
            } else {
                Toast.makeText(this, R.string.error_loading_data, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
    private void displayTripDetails(Trip trip) {
        // Update toolbar title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(trip.getDestination());
        }
        
        // Destination
        tvDestination.setText(trip.getDestination());
        
        // Dates
        String dateRange = DateUtils.formatDateRange(trip.getStartDate(), trip.getEndDate());
        tvDates.setText(dateRange);
        
        // Duration
        int duration = trip.getTripDuration();
        tvDuration.setText(duration + (duration == 1 ? " day" : " days"));
        
        // Budget
        String symbol = prefs.getCurrencySymbol();
        tvBudget.setText(String.format("%s%.2f", symbol, trip.getBudget()));
        tvSpent.setText(String.format("%s%.2f", symbol, trip.getSpent()));
        tvRemaining.setText(String.format("%s%.2f", symbol, trip.getRemainingBudget()));
        
        // Transportation & Accommodation
        tvTransportation.setText(trip.getTransportation() != null ? 
                trip.getTransportation() : "Not specified");
        tvAccommodation.setText(trip.getAccommodation() != null ? 
                trip.getAccommodation() : "Not specified");
        
        // Trip type
        String tripType = trip.getTripType();
        if (tripType != null) {
            tripType = tripType.substring(0, 1).toUpperCase() + tripType.substring(1);
        } else {
            tripType = "Not specified";
        }
        tvTripType.setText(tripType);
        
        // Notes
        String notes = trip.getNotes();
        tvNotes.setText(notes != null && !notes.isEmpty() ? notes : "No notes");
        
        // Open in Maps button
        btnOpenMaps.setOnClickListener(v -> openInMaps(trip.getDestination()));
    }
    private void showOverview() {
        overviewContent.setVisibility(View.VISIBLE);
    }
    private void openPackingList() {
        Intent intent = new Intent(this, PackingListActivity.class);
        intent.putExtra(PackingListActivity.EXTRA_TRIP_ID, tripId);
        startActivity(intent);
        
        // Reset bottom nav selection to overview
        bottomNav.setSelectedItemId(R.id.nav_overview);
    }
    private void openJournal() {
        Intent intent = new Intent(this, TravelJournalActivity.class);
        intent.putExtra(TravelJournalActivity.EXTRA_TRIP_ID, tripId);
        startActivity(intent);
        
        // Reset bottom nav selection to overview
        bottomNav.setSelectedItemId(R.id.nav_overview);
    }
    private void openInMaps(String destination) {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(destination));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        
        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            // Fallback to web browser
            Uri webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=" + 
                    Uri.encode(destination));
            Intent webIntent = new Intent(Intent.ACTION_VIEW, webUri);
            startActivity(webIntent);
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
    protected void onResume() {
        super.onResume();
        // Refresh data when returning
        loadTrip();
    }
}
