package com.travelcompanion.adapters;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.travelcompanion.R;
import com.travelcompanion.database.entities.PackingItem;

import java.util.ArrayList;
import java.util.List;
public class PackingItemAdapter extends RecyclerView.Adapter<PackingItemAdapter.ViewHolder> {
    private List<PackingItem> items = new ArrayList<>();
    private final Context context;
    private final OnPackingItemListener listener;
    
    public interface OnPackingItemListener {
        void onItemCheckedChanged(PackingItem item, boolean isChecked);
        void onItemDelete(PackingItem item);
    }
    
    public PackingItemAdapter(Context context, OnPackingItemListener listener) {
        this.context = context;
        this.listener = listener;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_packing, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PackingItem item = items.get(position);
        holder.bind(item);
    }
    @Override
    public int getItemCount() {
        return items.size();
    }
    
    public void setItems(List<PackingItem> items) {
        this.items = items != null ? items : new ArrayList<>();
        notifyDataSetChanged();
    }
    
    class ViewHolder extends RecyclerView.ViewHolder {
        private final CheckBox checkBox;
        private final TextView tvName;
        private final TextView tvCategory;
        private final TextView tvQuantity;
        private final ImageButton btnDelete;
        private final View categoryIndicator;
        
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            checkBox = itemView.findViewById(R.id.checkbox);
            tvName = itemView.findViewById(R.id.tv_name);
            tvCategory = itemView.findViewById(R.id.tv_category);
            tvQuantity = itemView.findViewById(R.id.tv_quantity);
            btnDelete = itemView.findViewById(R.id.btn_delete);
            categoryIndicator = itemView.findViewById(R.id.category_indicator);
        }
        
        void bind(PackingItem item) {
            // Set checkbox state without triggering listener
            checkBox.setOnCheckedChangeListener(null);
            checkBox.setChecked(item.isPacked());
            
            // Item name with strikethrough if packed
            tvName.setText(item.getName());
            if (item.isPacked()) {
                tvName.setPaintFlags(tvName.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                tvName.setTextColor(ContextCompat.getColor(context, R.color.text_hint));
            } else {
                tvName.setPaintFlags(tvName.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
                tvName.setTextColor(ContextCompat.getColor(context, R.color.text_primary));
            }
            
            // Category
            tvCategory.setText(item.getCategory());
            
            // Quantity
            if (item.getQuantity() > 1) {
                tvQuantity.setVisibility(View.VISIBLE);
                tvQuantity.setText("x" + item.getQuantity());
            } else {
                tvQuantity.setVisibility(View.GONE);
            }
            
            // Category color indicator
            int categoryColor = getCategoryColor(item.getCategory());
            categoryIndicator.setBackgroundColor(ContextCompat.getColor(context, categoryColor));
            
            // Checkbox listener
            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (listener != null) {
                    listener.onItemCheckedChanged(item, isChecked);
                }
            });
            
            // Delete button
            btnDelete.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemDelete(item);
                }
            });
        }
        
        private int getCategoryColor(String category) {
            if (category == null) return R.color.category_other;
            
            switch (category.toLowerCase()) {
                case "clothing": return R.color.category_clothing;
                case "toiletries": return R.color.category_toiletries;
                case "electronics": return R.color.category_electronics;
                case "documents": return R.color.category_documents;
                default: return R.color.category_other;
            }
        }
    }
}
