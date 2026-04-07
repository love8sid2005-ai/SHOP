package com.example.shop;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.example.shop.adapters.PopularAdapter;
import com.example.shop.adapters.PremiumBannerAdapter;
import com.example.shop.utils.DataManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private DataManager dataManager;
    private BottomNavigationView bottomNavigation;
    private ViewPager2 bannerPager;
    private RecyclerView rvCategories, rvPopular;
    private TextView tvGreeting, tvBonus;
    private MaterialCardView cardPromo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_premium);

        dataManager = DataManager.getInstance(this);

        // Инициализация видов
        bottomNavigation = findViewById(R.id.bottom_navigation);
        bannerPager = findViewById(R.id.banner_pager);
        rvCategories = findViewById(R.id.rv_categories);
        rvPopular = findViewById(R.id.rv_popular);
        tvGreeting = findViewById(R.id.tv_greeting);
        tvBonus = findViewById(R.id.tv_bonus);
        cardPromo = findViewById(R.id.card_promo);

        // Приветствие
        String user = dataManager.getCurrentUser();
        if (!user.isEmpty()) {
            tvGreeting.setText("Привет, " + user + " 👋");
        }
        tvBonus.setText(dataManager.getBonusBalance() + " ₽");

        // Баннеры
        setupBanners();

        // Категории
        setupCategories();

        // Популярные товары
        setupPopular();

        // Промо-карточка
        cardPromo.setOnClickListener(v -> {
            Toast.makeText(this, "🎁 Промокод: ЦЕХ20", Toast.LENGTH_LONG).show();
        });

        // Bottom Navigation
        bottomNavigation.setSelectedItemId(R.id.nav_home);
        bottomNavigation.setOnItemSelectedListener(this::onNavigationItemSelected);
    }

    private void setupBanners() {
        List<PremiumBannerAdapter.BannerItem> banners = new ArrayList<>();
        banners.add(new PremiumBannerAdapter.BannerItem(
                "🔥 АКЦИЯ НЕДЕЛИ",
                "Двойной бургер + картошка",
                "399 ₽ вместо 599 ₽",
                R.drawable.food_gradient,
                "#FF6B35"
        ));
        banners.add(new PremiumBannerAdapter.BannerItem(
                "✨ НОВИНКА",
                "Золотой бургер ЦЕХ",
                "Только 3 дня!",
                R.drawable.food_gradient,
                "#FFD700"
        ));
        banners.add(new PremiumBannerAdapter.BannerItem(
                "🚚 БЕСПЛАТНАЯ ДОСТАВКА",
                "При заказе от 1000 ₽",
                "Промокод: FREE85",
                R.drawable.food_gradient,
                "#4CAF50"
        ));

        bannerPager.setAdapter(new PremiumBannerAdapter(banners));
        bannerPager.setClipToPadding(false);
        bannerPager.setPadding(32, 0, 32, 0);
    }

    private void setupCategories() {
        List<PremiumBannerAdapter.CategoryItem> categories = new ArrayList<>();
        categories.add(new PremiumBannerAdapter.CategoryItem("🍔", "Бургеры", "burgers"));
        categories.add(new PremiumBannerAdapter.CategoryItem("🍟", "Закуски", "snacks"));
        categories.add(new PremiumBannerAdapter.CategoryItem("🥗", "Салаты", "salads"));
        categories.add(new PremiumBannerAdapter.CategoryItem("🥤", "Напитки", "drinks"));
        categories.add(new PremiumBannerAdapter.CategoryItem("🍰", "Десерты", "desserts"));
        categories.add(new PremiumBannerAdapter.CategoryItem("🔥", "Комбо", "combo"));

        rvCategories.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvCategories.setAdapter(new PremiumBannerAdapter.CategoryAdapter(categories, category -> {
            Intent intent = new Intent(MainActivity.this, MenuActivity.class);
            // Можно передать категорию через экстра
            startActivity(intent);
        }));
    }

    private void setupPopular() {
        rvPopular.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        PopularAdapter adapter = new PopularAdapter(dataManager.getPopularItems(), dataManager);
        rvPopular.setAdapter(adapter);
    }

    private boolean onNavigationItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_home) {
            // Уже на главной
            return true;
        } else if (id == R.id.nav_menu) {
            startActivity(new Intent(this, MenuActivity.class));
            return true;
        } else if (id == R.id.nav_cart) {
            startActivity(new Intent(this, CartActivity.class));
            return true;
        } else if (id == R.id.nav_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
            return true;
        }
        return false;
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Обновляем бонусы при возврате
        tvBonus.setText(dataManager.getBonusBalance() + " ₽");
    }
}