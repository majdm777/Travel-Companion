package com.travelcompanion.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.travelcompanion.AddEditTripActivity;
import com.travelcompanion.R;
import com.travelcompanion.TripDetailsActivity;
import com.travelcompanion.adapters.TripAdapter;
import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.database.entities.Trip;

/**
 * TripsFragment.java - All Trips List
 * 
 * Displays all trips (upcoming, ongoing, and completed).
 */
public class TripsFragment extends Fragment implements TripAdapter.OnTripClickListener {
    
    private RecyclerView recyclerView;
    private View emptyState;
    private TripAdapter adapter;
    private AppDatabase database;
    
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        database = AppDatabase.getInstance(requireContext());
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                            @Nullable ViewGroup container,
                            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_trips, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        recyclerView = view.findViewById(R.id.recycler_view);
        emptyState = view.findViewById(R.id.empty_state);
        
        adapter = new TripAdapter(requireContext(), this);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);
        
        // Observe all trips
        database.tripDao().getAllTrips().observe(getViewLifecycleOwner(), trips -> {
            if (trips == null || trips.isEmpty()) {
                recyclerView.setVisibility(View.GONE);
                emptyState.setVisibility(View.VISIBLE);
            } else {
                recyclerView.setVisibility(View.VISIBLE);
                emptyState.setVisibility(View.GONE);
                adapter.setTrips(trips);
            }
        });
    }
    
    @Override
    public void onTripClick(Trip trip) {
        Intent intent = new Intent(requireContext(), TripDetailsActivity.class);
        intent.putExtra(TripDetailsActivity.EXTRA_TRIP_ID, trip.getId());
        startActivity(intent);
    }
    
    @Override
    public void onTripOptionsClick(Trip trip, View anchor) {
        android.widget.PopupMenu popup = new android.widget.PopupMenu(requireContext(), anchor);
        popup.getMenuInflater().inflate(R.menu.menu_trip_options, popup.getMenu());
        
        popup.setOnMenuItemClickListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.action_edit) {
                Intent intent = new Intent(requireContext(), AddEditTripActivity.class);
                intent.putExtra(AddEditTripActivity.EXTRA_TRIP_ID, trip.getId());
                startActivity(intent);
                return true;
            } else if (itemId == R.id.action_delete) {
                new AlertDialog.Builder(requireContext())
                        .setTitle(R.string.confirm_delete)
                        .setMessage(R.string.delete_trip_message)
                        .setPositiveButton(R.string.yes_delete, (dialog, which) -> {
                            AppDatabase.databaseWriteExecutor.execute(() -> {
                                // Cancel reminders before deleting
                                com.travelcompanion.notifications.TripReminderScheduler scheduler = 
                                        new com.travelcompanion.notifications.TripReminderScheduler(requireContext());
                                scheduler.cancelReminders(trip.getId());
                                
                                // Delete from database
                                database.tripDao().delete(trip);
                            });
                        })
                        .setNegativeButton(R.string.cancel, null)
                        .show();
                return true;

            }
            return false;
        });
        
        popup.show();
    }
}
