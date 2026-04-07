package com.example.shop;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shop.adapters.OrderHistoryAdapter;
import com.example.shop.utils.DataManager;
import com.google.android.material.textfield.TextInputEditText;

public class ProfileActivity extends AppCompatActivity {

    private DataManager dataManager;
    private TextView tvUsername, tvBonus;
    private LinearLayout layoutLogin, layoutProfile;
    private TextInputEditText etName;
    private Button btnLogin, btnLogout;
    private RecyclerView rvOrders;
    private TextView tvNoOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        dataManager = DataManager.getInstance(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        tvUsername = findViewById(R.id.tv_username);
        tvBonus = findViewById(R.id.tv_bonus);
        layoutLogin = findViewById(R.id.layout_login);
        layoutProfile = findViewById(R.id.layout_profile);
        etName = findViewById(R.id.et_name);
        btnLogin = findViewById(R.id.btn_login);
        btnLogout = findViewById(R.id.btn_logout);
        rvOrders = findViewById(R.id.rv_orders);
        tvNoOrders = findViewById(R.id.tv_no_orders);

        rvOrders.setLayoutManager(new LinearLayoutManager(this));

        updateUI();

        btnLogin.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (!name.isEmpty()) {
                dataManager.setCurrentUser(name);
                updateUI();
            }
        });

        btnLogout.setOnClickListener(v -> {
            dataManager.setCurrentUser("");
            updateUI();
        });
    }

    private void updateUI() {
        String user = dataManager.getCurrentUser();
        if (user.isEmpty()) {
            tvUsername.setText(getString(R.string.profile_guest));
            layoutLogin.setVisibility(View.VISIBLE);
            layoutProfile.setVisibility(View.GONE);
            tvBonus.setText(getString(R.string.profile_bonus_value));
        } else {
            tvUsername.setText(user);
            layoutLogin.setVisibility(View.GONE);
            layoutProfile.setVisibility(View.VISIBLE);
            tvBonus.setText(dataManager.getBonusBalance() + " ₽");
        }

        if (dataManager.getOrderHistory().isEmpty()) {
            tvNoOrders.setVisibility(View.VISIBLE);
            rvOrders.setVisibility(View.GONE);
        } else {
            tvNoOrders.setVisibility(View.GONE);
            rvOrders.setVisibility(View.VISIBLE);
            OrderHistoryAdapter adapter = new OrderHistoryAdapter(dataManager.getOrderHistory());
            rvOrders.setAdapter(adapter);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}