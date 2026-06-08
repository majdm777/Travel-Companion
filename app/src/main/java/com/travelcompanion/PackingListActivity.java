package com.travelcompanion;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.travelcompanion.adapters.PackingItemAdapter;
import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.database.entities.PackingItem;

import java.util.List;

/**
 * PackingListActivity.java - Packing List Management
 * 
 * CONCEPTS DEMONSTRATED:
 * - RecyclerView with CheckBox items
 * - BottomSheetDialog for adding items
 * - Progress tracking
 * - AlertDialog for confirmations
 * 
 * This activity manages packing items for a specific trip.
 */
public class PackingListActivity extends AppCompatActivity 
        implements PackingItemAdapter.OnPackingItemListener {
    
    // Intent extras
    public static final String EXTRA_TRIP_ID = "extra_trip_id";
    
    // UI Components
    private Toolbar toolbar;
    private RecyclerView recyclerView;
    private View emptyState;
    private FloatingActionButton fabAdd;
    private ProgressBar progressBar;
    private TextView tvProgress;
    
    // Data
    private AppDatabase database;
    private PackingItemAdapter adapter;
    private long tripId;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_packing_list);
        
        // Get trip ID
        tripId = getIntent().getLongExtra(EXTRA_TRIP_ID, -1);
        if (tripId == -1) {
            Toast.makeText(this, R.string.error_loading_data, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        // Initialize
        database = AppDatabase.getInstance(this);
        
        // Setup views
        initializeViews();
        setupToolbar();
        setupRecyclerView();
        setupFab();
        
        // Load data
        loadPackingItems();
    }
    private void initializeViews() {
        toolbar = findViewById(R.id.toolbar);
        recyclerView = findViewById(R.id.recycler_view);
        emptyState = findViewById(R.id.empty_state);
        fabAdd = findViewById(R.id.fab_add);
        progressBar = findViewById(R.id.progress_bar);
        tvProgress = findViewById(R.id.tv_progress);
    }
    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.packing_list);
        }
    }
    private void setupRecyclerView() {
        adapter = new PackingItemAdapter(this, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void setupFab() {
        fabAdd.setOnClickListener(v -> showAddItemDialog());
    }

    private void loadPackingItems() {
        database.packingItemDao().getItemsForTrip(tripId).observe(this, items -> {
            updateUI(items);
        });
    }
    private void updateUI(List<PackingItem> items) {
        if (items == null || items.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            emptyState.setVisibility(View.VISIBLE);
            progressBar.setProgress(0);
            tvProgress.setText(getString(R.string.items_packed, 0, 0));
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            emptyState.setVisibility(View.GONE);
            adapter.setItems(items);
            
            // Update progress
            int total = items.size();
            int packed = 0;
            for (PackingItem item : items) {
                if (item.isPacked()) packed++;
            }
            
            int percentage = total > 0 ? (packed * 100) / total : 0;
            progressBar.setProgress(percentage);
            
            if (packed == total && total > 0) {
                tvProgress.setText(R.string.all_packed);
            } else {
                tvProgress.setText(getString(R.string.items_packed, packed, total));
            }
        }
    }
    private void showAddItemDialog() {
        BottomSheetDialog dialog = new BottomSheetDialog(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_add_packing_item, null);
        dialog.setContentView(view);
        
        EditText etName = view.findViewById(R.id.et_item_name);
        Spinner spinnerCategory = view.findViewById(R.id.spinner_category);
        EditText etQuantity = view.findViewById(R.id.et_quantity);
        Button btnAdd = view.findViewById(R.id.btn_add);
        
        // Setup category spinner
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.packing_categories,
                android.R.layout.simple_spinner_item
        );
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);
        
        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (TextUtils.isEmpty(name)) {
                etName.setError(getString(R.string.error_item_name_required));
                return;
            }
            
            String category = spinnerCategory.getSelectedItem().toString();
            int quantity = 1;
            try {
                String qtyStr = etQuantity.getText().toString().trim();
                if (!TextUtils.isEmpty(qtyStr)) {
                    quantity = Integer.parseInt(qtyStr);
                }
            } catch (NumberFormatException e) {
                quantity = 1;
            }
            
            // Create and save item
            PackingItem item = new PackingItem(tripId, name, category, quantity);
            
            AppDatabase.databaseWriteExecutor.execute(() -> {
                database.packingItemDao().insert(item);
            });
            
            dialog.dismiss();
        });
        
        dialog.show();
    }
    @Override
    public void onItemCheckedChanged(PackingItem item, boolean isChecked) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            database.packingItemDao().updatePackedStatus(
                    item.getId(), 
                    isChecked, 
                    System.currentTimeMillis()
            );
        });
    }
    @Override
    public void onItemDelete(PackingItem item) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_item)
                .setMessage(R.string.delete_item_message)
                .setPositiveButton(R.string.yes_delete, (dialog, which) -> {
                    AppDatabase.databaseWriteExecutor.execute(() -> {
                        database.packingItemDao().delete(item);
                    });
                    Toast.makeText(this, R.string.item_deleted, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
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
