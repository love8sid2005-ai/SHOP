package com.example.shop;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.shop.adapters.PremiumMenuAdapter;
import com.example.shop.utils.DataManager;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class MenuActivity extends AppCompatActivity {

    private DataManager dataManager;
    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private List<PremiumMenuAdapter> adapters;

    // Расширенные категории
    private String[] categories = {"burgers", "snacks", "salads", "drinks", "desserts", "combo", "sauces", "extras"};
    private String[] categoryNames = {"🍔 БУРГЕРЫ", "🍟 ЗАКУСКИ", "🥗 САЛАТЫ", "🥤 НАПИТКИ", "🍰 ДЕСЕРТЫ", "🔥 КОМБО", "🥫 СОУСЫ", "➕ ДОБАВКИ"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        dataManager = DataManager.getInstance(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        viewPager = findViewById(R.id.view_pager);
        tabLayout = findViewById(R.id.tab_layout);

        adapters = new ArrayList<>();
        for (String category : categories) {
            PremiumMenuAdapter adapter = new PremiumMenuAdapter(
                    dataManager.getItemsByCategory(category),
                    dataManager,
                    item -> Toast.makeText(this, item.getName() + " добавлен в корзину", Toast.LENGTH_SHORT).show()
            );
            adapters.add(adapter);
        }

        MenuPagerAdapter pagerAdapter = new MenuPagerAdapter(this, adapters);
        viewPager.setAdapter(pagerAdapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> tab.setText(categoryNames[position])).attach();
    }

    private static class MenuPagerAdapter extends FragmentStateAdapter {
        private List<PremiumMenuAdapter> adapters;

        MenuPagerAdapter(@NonNull FragmentActivity fragmentActivity, List<PremiumMenuAdapter> adapters) {
            super(fragmentActivity);
            this.adapters = adapters;
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            return MenuListFragmentPremium.newInstance(position, adapters.get(position));
        }

        @Override
        public int getItemCount() {
            return adapters.size();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}