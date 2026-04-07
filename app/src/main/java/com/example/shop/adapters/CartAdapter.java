package com.example.shop.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shop.R;                    // ← ЗАМЕНИТЬ shop85 на shop
import com.example.shop.models.CartItem;      // ← ЗАМЕНИТЬ shop85 на shop
import com.example.shop.utils.DataManager;    // ← ЗАМЕНИТЬ shop85 на shop

import java.util.List;

// ... остальной код без изменений

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {
    private List<CartItem> items;
    private DataManager dataManager;
    private OnCartChangedListener listener;

    public interface OnCartChangedListener {
        void onCartChanged();
    }

    public CartAdapter(List<CartItem> items, DataManager dataManager, OnCartChangedListener listener) {
        this.items = items;
        this.dataManager = dataManager;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartItem item = items.get(position);
        holder.tvName.setText(item.getFoodItem().getName());
        holder.tvPrice.setText(item.getFoodItem().getPrice() + " ₽");
        holder.tvQuantity.setText(String.valueOf(item.getQuantity()));

        holder.btnDecrease.setOnClickListener(v -> {
            int newQty = item.getQuantity() - 1;
            dataManager.updateQuantity(item.getFoodItem().getId(), newQty);
            if (listener != null) listener.onCartChanged();
        });

        holder.btnIncrease.setOnClickListener(v -> {
            dataManager.updateQuantity(item.getFoodItem().getId(), item.getQuantity() + 1);
            if (listener != null) listener.onCartChanged();
        });

        holder.btnRemove.setOnClickListener(v -> {
            dataManager.removeFromCart(item.getFoodItem().getId());
            if (listener != null) listener.onCartChanged();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPrice, tvQuantity;
        Button btnDecrease, btnIncrease, btnRemove;

        ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvPrice = itemView.findViewById(R.id.tv_price);
            tvQuantity = itemView.findViewById(R.id.tv_quantity);
            btnDecrease = itemView.findViewById(R.id.btn_decrease);
            btnIncrease = itemView.findViewById(R.id.btn_increase);
            btnRemove = itemView.findViewById(R.id.btn_remove);
        }
    }
}