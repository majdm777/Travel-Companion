package com.travelcompanion.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.travelcompanion.R;
import com.travelcompanion.TripDetailsActivity;
import com.travelcompanion.adapters.TripAdapter;
import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.database.entities.Trip;

import java.util.ArrayList;
import java.util.List;

/**
 * HomeFragment.java - Home Screen Fragment
 * 
 * CONCEPTS DEMONSTRATED:
 * - Fragment lifecycle
 * - RecyclerView with Adapter
 * - LiveData observation
 * - SwipeRefreshLayout
 * - Click listeners with interfaces
 * 
 * This fragment displays upcoming trips on the home screen.
 */
public class HomeFragment extends Fragment implements TripAdapter.OnTripClickListener {
    
    // UI Components
    private RecyclerView recyclerView;
    private SwipeRefreshLayout swipeRefreshLayout;
    private View emptyStateView;
    private TextView tvEmptyTitle;
    private TextView tvEmptySubtitle;
    
    // Data
    private TripAdapter adapter;
    private AppDatabase database;
    
    // ==================== LIFECYCLE METHODS ====================
    
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Get database instance
        database = AppDatabase.getInstance(requireContext());
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, 
                            @Nullable ViewGroup container,
                            @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        // Initialize views
        initializeViews(view);
        
        // Setup RecyclerView
        setupRecyclerView();
        
        // Setup SwipeRefresh
        setupSwipeRefresh();
        
        // Load data
        observeTrips();
    }
    
    // ==================== INITIALIZATION ====================
    
    /**
     * Initialize view references
     */
    private void initializeViews(View view) {
        recyclerView = view.findViewById(R.id.recycler_view_trips);
        swipeRefreshLayout = view.findViewById(R.id.swipe_refresh);
        emptyStateView = view.findViewById(R.id.empty_state);
        tvEmptyTitle = view.findViewById(R.id.tv_empty_title);
        tvEmptySubtitle = view.findViewById(R.id.tv_empty_subtitle);
    }
    
    /**
     * Setup RecyclerView with adapter and layout manager
     * 
     * CONCEPT: RecyclerView
     * - Efficient list display for large datasets
     * - Uses ViewHolder pattern for view recycling
     * - LayoutManager determines arrangement (linear, grid, etc.)
     */
    private void setupRecyclerView() {
        // Create adapter with click listener
        adapter = new TripAdapter(requireContext(), this);
        
        // Set layout manager (vertical list)
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        
        // Set adapter
        recyclerView.setAdapter(adapter);
        
        // Add item decoration for spacing
        int spacing = getResources().getDimensionPixelSize(R.dimen.card_margin);
        recyclerView.addItemDecoration(new SpacingItemDecoration(spacing));
    }
    
    /**
     * Setup SwipeRefreshLayout for pull-to-refresh
     * 
     * CONCEPT: SwipeRefreshLayout
     * - Provides pull-to-refresh gesture
     * - Shows loading indicator while refreshing
     */
    private void setupSwipeRefresh() {
        swipeRefreshLayout.setColorSchemeResources(
                R.color.primary,
                R.color.accent
        );
        
        swipeRefreshLayout.setOnRefreshListener(() -> {
            // Refresh data
            refreshData();
        });
    }
    
    // ==================== DATA LOADING ====================
    
    /**
     * Observe trips from database using LiveData
     * 
     * CONCEPT: LiveData
     * - Lifecycle-aware observable data holder
     * - Automatically updates UI when data changes
     * - No memory leaks - respects lifecycle
     */
    private void observeTrips() {
        // Get upcoming trips (future start date)
        long currentTime = System.currentTimeMillis();
        
        database.tripDao().getUpcomingTrips(currentTime).observe(
                getViewLifecycleOwner(),
                new Observer<List<Trip>>() {
                    @Override
                    public void onChanged(List<Trip> trips) {
                        // Update adapter with new data
                        updateUI(trips);
                        
                        // Stop refresh animation
                        swipeRefreshLayout.setRefreshing(false);
                    }
                }
        );
    }
    
    /**
     * Update UI based on trip data
     */
    private void updateUI(List<Trip> trips) {
        if (trips == null || trips.isEmpty()) {
            // Show empty state
            recyclerView.setVisibility(View.GONE);
            emptyStateView.setVisibility(View.VISIBLE);
            tvEmptyTitle.setText(R.string.no_trips);
            tvEmptySubtitle.setText(R.string.add_first_trip);
        } else {
            // Show trips
            recyclerView.setVisibility(View.VISIBLE);
            emptyStateView.setVisibility(View.GONE);
            adapter.setTrips(trips);
        }
    }
    
    /**
     * Refresh data (called by SwipeRefresh)
     */
    private void refreshData() {
        // The LiveData observer will automatically update
        // Just need to trigger a refresh indicator
        swipeRefreshLayout.setRefreshing(true);
        
        // Simulate network delay for demo purposes
        recyclerView.postDelayed(() -> {
            swipeRefreshLayout.setRefreshing(false);
        }, 1000);
    }
    
    // ==================== CLICK HANDLING ====================
    
    /**
     * Handle trip card click
     * 
     * CONCEPT: Intent for Navigation
     * - Explicit intent to start TripDetailsActivity
     * - Pass trip ID as extra data
     */
    @Override
    public void onTripClick(Trip trip) {
        Intent intent = new Intent(requireContext(), TripDetailsActivity.class);
        intent.putExtra(TripDetailsActivity.EXTRA_TRIP_ID, trip.getId());
        startActivity(intent);
    }
    
    /**
     * Handle trip options click (edit/delete)
     */
    @Override
    public void onTripOptionsClick(Trip trip, View anchor) {
        // Show popup menu for options
        showTripOptionsMenu(trip, anchor);
    }
    
    /**
     * Show popup menu for trip options
     */
    private void showTripOptionsMenu(Trip trip, View anchor) {
        android.widget.PopupMenu popup = new android.widget.PopupMenu(requireContext(), anchor);
        popup.getMenuInflater().inflate(R.menu.menu_trip_options, popup.getMenu());
        
        popup.setOnMenuItemClickListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.action_edit) {
                // Edit trip
                Intent intent = new Intent(requireContext(), 
                        com.travelcompanion.AddEditTripActivity.class);
                intent.putExtra(com.travelcompanion.AddEditTripActivity.EXTRA_TRIP_ID, 
                        trip.getId());
                startActivity(intent);
                return true;
            } else if (itemId == R.id.action_delete) {
                // Show delete confirmation
                showDeleteConfirmation(trip);
                return true;
            }
            return false;
        });
        
        popup.show();
    }
    
    /**
     * Show delete confirmation dialog
     * 
     * CONCEPT: AlertDialog
     * - Modal dialog for user confirmation
     * - Prevents accidental data loss
     */
    private void showDeleteConfirmation(Trip trip) {
        new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle(R.string.confirm_delete)
                .setMessage(R.string.delete_trip_message)
                .setPositiveButton(R.string.yes_delete, (dialog, which) -> {
                    // Cancel reminders and delete trip in background
                    AppDatabase.databaseWriteExecutor.execute(() -> {
                        // Cancel any scheduled reminders for this trip
                        com.travelcompanion.notifications.TripReminderScheduler scheduler = 
                                new com.travelcompanion.notifications.TripReminderScheduler(requireContext());
                        scheduler.cancelReminders(trip.getId());
                        
                        // Delete from database
                        database.tripDao().delete(trip);
                    });
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    
    // ==================== INNER CLASSES ====================
    
    /**
     * Item decoration for spacing between RecyclerView items
     */
    private static class SpacingItemDecoration extends RecyclerView.ItemDecoration {
        private final int spacing;
        
        SpacingItemDecoration(int spacing) {
            this.spacing = spacing;
        }
        
        @Override
        public void getItemOffsets(@NonNull android.graphics.Rect outRect,
                                  @NonNull View view,
                                  @NonNull RecyclerView parent,
                                  @NonNull RecyclerView.State state) {
            outRect.left = spacing;
            outRect.right = spacing;
            outRect.bottom = spacing;
            
            // Add top margin only for first item
            if (parent.getChildAdapterPosition(view) == 0) {
                outRect.top = spacing;
            }
        }
    }
}
