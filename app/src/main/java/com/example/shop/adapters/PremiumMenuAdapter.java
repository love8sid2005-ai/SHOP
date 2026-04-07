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

// ВАЖНО: Класс должен называться PremiumMenuAdapter
public class PremiumMenuAdapter extends RecyclerView.Adapter<PremiumMenuAdapter.ViewHolder> {

    private List<FoodItem> items;
    private DataManager dataManager;
    private OnItemAddListener listener;

    public interface OnItemAddListener {
        void onItemAdded(FoodItem item);
    }

    public PremiumMenuAdapter(List<FoodItem> items, DataManager dataManager, OnItemAddListener listener) {
        this.items = items;
        this.dataManager = dataManager;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_menu_premium, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FoodItem item = items.get(position);
        holder.tvName.setText(item.getName());
        holder.tvDescription.setText(item.getDescription());
        holder.tvIngredients.setText(item.getIngredients());

        // Цена
        if (item.hasDiscount()) {
            holder.tvOldPrice.setText(item.getOldPrice() + " ₽");
            holder.tvOldPrice.setVisibility(View.VISIBLE);
            holder.tvOldPrice.setPaintFlags(holder.tvOldPrice.getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            holder.tvOldPrice.setVisibility(View.GONE);
        }
        holder.tvPrice.setText(item.getPrice() + " ₽");

        // Бейджи
        holder.badgeHit.setVisibility(item.isPopular() ? View.VISIBLE : View.GONE);
        holder.badgeNew.setVisibility(item.isNew() ? View.VISIBLE : View.GONE);
        holder.badgeSpicy.setVisibility(item.isSpicy() ? View.VISIBLE : View.GONE);
        holder.badgeVeg.setVisibility(item.isVegetarian() ? View.VISIBLE : View.GONE);

        // Логика корзины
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
            holder.btnAdd.setAlpha(0.6f);
        } else {
            holder.btnAdd.setText(holder.itemView.getContext().getString(R.string.menu_add_to_cart));
            holder.btnAdd.setEnabled(true);
            holder.btnAdd.setAlpha(1f);
        }

        holder.btnAdd.setOnClickListener(v -> {
            dataManager.addToCart(item);
            if (listener != null) listener.onItemAdded(item);
            holder.btnAdd.setText(holder.itemView.getContext().getString(R.string.menu_already_in_cart));
            holder.btnAdd.setEnabled(false);
            holder.btnAdd.setAlpha(0.6f);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDescription, tvIngredients, tvPrice, tvOldPrice;
        TextView tvCalories, tvTime, tvRating, tvReviews;
        TextView badgeHit, badgeNew, badgeSpicy, badgeVeg;
        Button btnAdd;

        ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvDescription = itemView.findViewById(R.id.tv_description);
            tvIngredients = itemView.findViewById(R.id.tv_ingredients);
            tvPrice = itemView.findViewById(R.id.tv_price);
            tvOldPrice = itemView.findViewById(R.id.tv_old_price);
            tvCalories = itemView.findViewById(R.id.tv_calories);
            tvTime = itemView.findViewById(R.id.tv_time);
            tvRating = itemView.findViewById(R.id.tv_rating);
            tvReviews = itemView.findViewById(R.id.tv_reviews);
            badgeHit = itemView.findViewById(R.id.badge_hit);
            badgeNew = itemView.findViewById(R.id.badge_new);
            badgeSpicy = itemView.findViewById(R.id.badge_spicy);
            badgeVeg = itemView.findViewById(R.id.badge_veg);
            btnAdd = itemView.findViewById(R.id.btn_add);
        }
    }
}