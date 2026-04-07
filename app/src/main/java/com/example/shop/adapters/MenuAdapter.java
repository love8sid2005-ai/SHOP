package com.example.shop.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shop.R;
import com.example.shop.models.FoodItem;
import com.example.shop.utils.DataManager;

import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.ViewHolder> {
    private List<FoodItem> items;
    private DataManager dataManager;

    public MenuAdapter(List<FoodItem> items, DataManager dataManager) {
        this.items = items;
        this.dataManager = dataManager;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_menu, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FoodItem item = items.get(position);
        holder.tvName.setText(item.getName());
        holder.tvDescription.setText(item.getDescription());
        holder.tvPrice.setText(item.getPrice() + " ₽");

        // Проверяем, есть ли уже в корзине
        boolean inCart = false;
        for (com.example.shop.models.CartItem cartItem : dataManager.getCartItems()) {
            if (cartItem.getFoodItem().getId() == item.getId()) {
                inCart = true;
                break;
            }
        }

        if (inCart) {
            holder.btnAdd.setText(holder.itemView.getContext().getString(R.string.menu_already_in_cart));
            holder.btnAdd.setEnabled(false);
        } else {
            holder.btnAdd.setText(holder.itemView.getContext().getString(R.string.menu_add_to_cart));
            holder.btnAdd.setEnabled(true);
        }

        holder.btnAdd.setOnClickListener(v -> {
            dataManager.addToCart(item);
            holder.btnAdd.setText(holder.itemView.getContext().getString(R.string.menu_already_in_cart));
            holder.btnAdd.setEnabled(false);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDescription, tvPrice;
        Button btnAdd;

        ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvDescription = itemView.findViewById(R.id.tv_description);
            tvPrice = itemView.findViewById(R.id.tv_price);
            btnAdd = itemView.findViewById(R.id.btn_add);
        }
    }
}