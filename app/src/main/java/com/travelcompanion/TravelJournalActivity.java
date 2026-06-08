package com.travelcompanion;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.travelcompanion.adapters.JournalEntryAdapter;
import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.database.entities.JournalEntry;

import java.util.List;

public class TravelJournalActivity extends AppCompatActivity 
        implements JournalEntryAdapter.OnJournalEntryListener {
    
    public static final String EXTRA_TRIP_ID = "extra_trip_id";
    
    private Toolbar toolbar;
    private RecyclerView recyclerView;
    private View emptyState;
    private FloatingActionButton fabAdd;
    private AppDatabase database;
    private JournalEntryAdapter adapter;
    private long tripId;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_travel_journal);
        
        tripId = getIntent().getLongExtra(EXTRA_TRIP_ID, -1);
        if (tripId == -1) {
            Toast.makeText(this, R.string.error_loading_data, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        database = AppDatabase.getInstance(this);
        
        initializeViews();
        setupToolbar();
        setupRecyclerView();
        setupFab();
        loadEntries();
    }
    private void initializeViews() {
        toolbar = findViewById(R.id.toolbar);
        recyclerView = findViewById(R.id.recycler_view);
        emptyState = findViewById(R.id.empty_state);
        fabAdd = findViewById(R.id.fab_add);
    }
    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.travel_journal);
        }
    }
    private void setupRecyclerView() {
        adapter = new JournalEntryAdapter(this, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
    private void setupFab() {
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddJournalEntryActivity.class);
            intent.putExtra(AddJournalEntryActivity.EXTRA_TRIP_ID, tripId);
            startActivity(intent);
        });
    }
    private void loadEntries() {
        database.journalEntryDao().getEntriesForTrip(tripId).observe(this, entries -> {
            updateUI(entries);
        });
    }
    private void updateUI(List<JournalEntry> entries) {
        if (entries == null || entries.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            emptyState.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            emptyState.setVisibility(View.GONE);
            adapter.setEntries(entries);
        }
    }
    @Override
    public void onEntryClick(JournalEntry entry) {
        // Open entry details or edit
        Intent intent = new Intent(this, AddJournalEntryActivity.class);
        intent.putExtra(AddJournalEntryActivity.EXTRA_TRIP_ID, tripId);
        intent.putExtra(AddJournalEntryActivity.EXTRA_ENTRY_ID, entry.getId());
        startActivity(intent);
    }
    @Override
    public void onEntryDelete(JournalEntry entry) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.confirm_delete)
                .setMessage(R.string.delete_entry_message)
                .setPositiveButton(R.string.yes_delete, (dialog, which) -> {
                    AppDatabase.databaseWriteExecutor.execute(() -> {
                        database.journalEntryDao().delete(entry);
                    });
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }
    @Override
    public void onPhotoClick(JournalEntry entry) {
        if (entry.hasPhoto()) {
            Intent intent = new Intent(this, FullScreenImageActivity.class);
            intent.putExtra(FullScreenImageActivity.EXTRA_IMAGE_PATH, entry.getPhotoPath());
            startActivity(intent);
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
        loadEntries();
    }
}
