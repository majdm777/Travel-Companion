package com.travelcompanion.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.travelcompanion.R;
import com.travelcompanion.database.entities.Trip;
import com.travelcompanion.utils.DateUtils;
import com.travelcompanion.utils.PreferencesManager;

import java.util.ArrayList;
import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    // Data
    private List<Trip> trips = new ArrayList<>();
    private final Context context;
    private final OnTripClickListener listener;
    private final PreferencesManager prefs;

    // ==================== INTERFACE ====================

    public interface OnTripClickListener {
        void onTripClick(Trip trip);
        void onTripOptionsClick(Trip trip, View anchor);
    }

    // ==================== CONSTRUCTOR ====================

    public TripAdapter(Context context, OnTripClickListener listener) {
        this.context = context;
        this.listener = listener;
        this.prefs = PreferencesManager.getInstance(context);
    }

    // ==================== ADAPTER METHODS ====================
    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trip, parent, false);
        return new TripViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip trip = trips.get(position);
        holder.bind(trip);
    }
    @Override
    public int getItemCount() {
        return trips.size();
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips != null ? trips : new ArrayList<>();
        notifyDataSetChanged();
    }
    public Trip getTripAt(int position) {
        if (position >= 0 && position < trips.size()) {
            return trips.get(position);
        }
        return null;
    }
    class TripViewHolder extends RecyclerView.ViewHolder {

        // Views
        private final CardView cardView;
        private final ImageView ivTripImage;
        private final View statusBadge;
        private final TextView tvStatusText;
        private final TextView tvDestination;
        private final TextView tvDates;
        private final TextView tvCountdown;
        private final TextView tvBudget;
        private final ProgressBar progressBudget;
        private final TextView tvBudgetProgress;
        private final ImageButton btnOptions;

        TripViewHolder(@NonNull View itemView) {
            super(itemView);

            // Find views
            cardView = itemView.findViewById(R.id.card_trip);
            ivTripImage = itemView.findViewById(R.id.iv_trip_image);
            statusBadge = itemView.findViewById(R.id.status_badge);
            tvStatusText = itemView.findViewById(R.id.tv_status);
            tvDestination = itemView.findViewById(R.id.tv_destination);
            tvDates = itemView.findViewById(R.id.tv_dates);
            tvCountdown = itemView.findViewById(R.id.tv_countdown);
            tvBudget = itemView.findViewById(R.id.tv_budget);
            progressBudget = itemView.findViewById(R.id.progress_budget);
            tvBudgetProgress = itemView.findViewById(R.id.tv_budget_progress);
            btnOptions = itemView.findViewById(R.id.btn_options);
        }
        void bind(Trip trip) {
            // Destination
            tvDestination.setText(trip.getDestination());

            // Dates
            String dateRange = DateUtils.formatDateRange(
                    trip.getStartDate(), trip.getEndDate());
            tvDates.setText(dateRange);

            // Countdown
            bindCountdown(trip);

            // Status badge
            bindStatus(trip);

            // Budget
            bindBudget(trip);

            // Click listeners
            cardView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTripClick(trip);
                }
            });

            btnOptions.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTripOptionsClick(trip, v);
                }
            });
        }

        private void bindCountdown(Trip trip) {
            int daysUntil = trip.getDaysUntilTrip();

            if (trip.isOngoing()) {
                tvCountdown.setText(R.string.trip_ongoing);
                tvCountdown.setTextColor(ContextCompat.getColor(context, R.color.success));
            } else if (trip.isCompleted()) {
                tvCountdown.setText(R.string.trip_completed);
                tvCountdown.setTextColor(ContextCompat.getColor(context, R.color.text_hint));
            } else if (daysUntil == 0) {
                tvCountdown.setText("Departing today!");
                tvCountdown.setTextColor(ContextCompat.getColor(context, R.color.accent));
            } else if (daysUntil == 1) {
                tvCountdown.setText("1 day until departure");
                tvCountdown.setTextColor(ContextCompat.getColor(context, R.color.accent));
            } else {
                tvCountdown.setText(context.getString(R.string.days_until, daysUntil));
                tvCountdown.setTextColor(ContextCompat.getColor(context, R.color.primary));
            }
        }

        private void bindStatus(Trip trip) {
            String status = trip.getStatus();
            int backgroundColor;
            String statusText;
            switch (status != null ? status : "upcoming") {
                case "ongoing":
                    backgroundColor = R.color.status_ongoing;
                    statusText = "In Progress";
                    break;
                case "completed":
                    backgroundColor = R.color.status_completed;
                    statusText = "Completed";
                    break;
                case "cancelled":
                    backgroundColor = R.color.status_cancelled;
                    statusText = "Cancelled";
                    break;
                default:
                    backgroundColor = R.color.status_upcoming;
                    statusText = "Upcoming";
                    break;
            }
            statusBadge.setBackgroundTintList(
                    ContextCompat.getColorStateList(context, backgroundColor));
            tvStatusText.setText(statusText);
        }
        private void bindBudget(Trip trip) {
            String currencySymbol = prefs.getCurrencySymbol();
            double budget = trip.getBudget();
            double spent = trip.getSpent();
            int percentage = trip.getBudgetPercentage();

            // Budget text
            tvBudget.setText(String.format("%s%.0f", currencySymbol, budget));

            // Progress bar
            progressBudget.setProgress(Math.min(percentage, 100));

            // Progress text
            tvBudgetProgress.setText(String.format("%s%.0f / %s%.0f spent",
                    currencySymbol, spent, currencySymbol, budget));

            // Color based on percentage
            int progressColor;
            if (percentage > 100) {
                progressColor = R.color.error;
            } else if (percentage > 80) {
                progressColor = R.color.warning;
            } else {
                progressColor = R.color.primary;
            }
            progressBudget.setProgressTintList(
                    ContextCompat.getColorStateList(context, progressColor));
        }
    }
}
