package com.travelcompanion.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.travelcompanion.R;
import com.travelcompanion.database.entities.JournalEntry;
import com.travelcompanion.utils.DateUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
public class JournalEntryAdapter extends RecyclerView.Adapter<JournalEntryAdapter.ViewHolder> {
    private List<JournalEntry> entries = new ArrayList<>();
    private final Context context;
    private final OnJournalEntryListener listener;
    
    public interface OnJournalEntryListener {
        void onEntryClick(JournalEntry entry);
        void onEntryDelete(JournalEntry entry);
        void onPhotoClick(JournalEntry entry);
    }
    
    public JournalEntryAdapter(Context context, OnJournalEntryListener listener) {
        this.context = context;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_journal, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        JournalEntry entry = entries.get(position);
        holder.bind(entry);
    }
    @Override
    public int getItemCount() {
        return entries.size();
    }
    
    public void setEntries(List<JournalEntry> entries) {
        this.entries = entries != null ? entries : new ArrayList<>();
        notifyDataSetChanged();
    }
    class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivPhoto;
        private final TextView tvTitle;
        private final TextView tvDate;
        private final TextView tvLocation;
        private final TextView tvContent;
        private final ImageButton btnDelete;
        
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPhoto = itemView.findViewById(R.id.iv_photo);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvLocation = itemView.findViewById(R.id.tv_location);
            tvContent = itemView.findViewById(R.id.tv_content);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
        void bind(JournalEntry entry) {
            // Title
            tvTitle.setText(entry.getTitle());
            tvDate.setText(DateUtils.formatDate(entry.getEntryDate()));
            if (entry.getLocation() != null && !entry.getLocation().isEmpty()) {
                tvLocation.setVisibility(View.VISIBLE);
                tvLocation.setText(entry.getLocation());
            } else {
                tvLocation.setVisibility(View.GONE);
            }
            tvContent.setText(entry.getContentPreview());
            if (entry.hasPhoto()) {
                ivPhoto.setVisibility(View.VISIBLE);
                Glide.with(context)
                        .load(new File(entry.getPhotoPath()))
                        .centerCrop()
                        .placeholder(R.color.background_dark)
                        .into(ivPhoto);
                
                ivPhoto.setOnClickListener(v -> {
                    if (listener != null) {
                        listener.onPhotoClick(entry);
                    }
                });
            } else {
                ivPhoto.setVisibility(View.GONE);
            }
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onEntryClick(entry);
                }
            });
            btnDelete.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onEntryDelete(entry);
                }
            });
        }
    }
}
