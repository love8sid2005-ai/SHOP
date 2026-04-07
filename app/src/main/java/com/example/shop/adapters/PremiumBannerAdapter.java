package com.example.shop.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shop.R;
import java.util.List;

public class PremiumBannerAdapter extends RecyclerView.Adapter<PremiumBannerAdapter.BannerViewHolder> {

    private List<BannerItem> banners;

    // --- Класс элемента баннера ---
    public static class BannerItem {
        public String title, subtitle, price;
        public int bgResId;
        public String bgColor;

        public BannerItem(String title, String subtitle, String price, int bgResId, String bgColor) {
            this.title = title;
            this.subtitle = subtitle;
            this.price = price;
            this.bgResId = bgResId;
            this.bgColor = bgColor;
        }
    }

    // --- Класс элемента категории ---
    public static class CategoryItem {
        public String icon, name, category;

        public CategoryItem(String icon, String name, String category) {
            this.icon = icon;
            this.name = name;
            this.category = category;
        }
    }

    // --- Интерфейс клика по категории ---
    public interface OnCategoryClickListener {
        void onCategoryClick(String category);
    }

    // Конструктор для баннеров
    public PremiumBannerAdapter(List<BannerItem> banners) {
        this.banners = banners;
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_banner_premium, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        BannerItem item = banners.get(position);
        holder.tvTitle.setText(item.title);
        holder.tvSubtitle.setText(item.subtitle);
        holder.tvPrice.setText(item.price);

        // Установка фона
        if (item.bgResId != 0) {
            holder.itemView.setBackgroundResource(item.bgResId);
        } else if (item.bgColor != null) {
            try {
                holder.itemView.setBackgroundColor(Color.parseColor(item.bgColor));
            } catch (IllegalArgumentException e) {
                holder.itemView.setBackgroundColor(Color.GRAY);
            }
        }
    }

    @Override
    public int getItemCount() {
        return banners.size();
    }

    static class BannerViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubtitle, tvPrice;

        BannerViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvSubtitle = itemView.findViewById(R.id.tv_subtitle);
            tvPrice = itemView.findViewById(R.id.tv_price);
        }
    }

    // --- АДАПТЕР ДЛЯ КАТЕГОРИЙ (Вложенный статический класс) ---
    public static class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {
        private List<CategoryItem> categories;
        private OnCategoryClickListener listener;

        public CategoryAdapter(List<CategoryItem> categories, OnCategoryClickListener listener) {
            this.categories = categories;
            this.listener = listener;
        }

        @NonNull
        @Override
        public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_category_premium, parent, false);
            return new CategoryViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
            CategoryItem item = categories.get(position);
            holder.tvIcon.setText(item.icon);
            holder.tvName.setText(item.name);

            holder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onCategoryClick(item.category);
                }
            });
        }

        @Override
        public int getItemCount() {
            return categories.size();
        }

        static class CategoryViewHolder extends RecyclerView.ViewHolder {
            TextView tvIcon, tvName;

            CategoryViewHolder(View itemView) {
                super(itemView);
                tvIcon = itemView.findViewById(R.id.tv_icon);
                tvName = itemView.findViewById(R.id.tv_name);
            }
        }
    }
}