package com.example.shop;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shop.adapters.CartAdapter;
import com.example.shop.utils.DataManager;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnCartChangedListener {

    private DataManager dataManager;
    private RecyclerView rvCart;
    private TextView tvTotal;
    private Button btnClear, btnCheckout;
    private CartAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        dataManager = DataManager.getInstance(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        rvCart = findViewById(R.id.rv_cart);
        tvTotal = findViewById(R.id.tv_total);
        btnClear = findViewById(R.id.btn_clear);
        btnCheckout = findViewById(R.id.btn_checkout);

        rvCart.setLayoutManager(new LinearLayoutManager(this));
        updateCart();

        btnClear.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Очистка корзины")
                    .setMessage("Вы уверены, что хотите очистить корзину?")
                    .setPositiveButton("Да", (dialog, which) -> {
                        dataManager.clearCart();
                        updateCart();
                    })
                    .setNegativeButton("Нет", null)
                    .show();
        });

        btnCheckout.setOnClickListener(v -> {
            if (dataManager.getCartItems().isEmpty()) {
                Toast.makeText(this, "Корзина пуста", Toast.LENGTH_SHORT).show();
            } else {
                startActivity(new Intent(CartActivity.this, CheckoutActivity.class));
            }
        });
    }

    private void updateCart() {
        if (dataManager.getCartItems().isEmpty()) {
            tvTotal.setText("0 ₽");
            adapter = new CartAdapter(dataManager.getCartItems(), dataManager, this);
            rvCart.setAdapter(adapter);
        } else {
            adapter = new CartAdapter(dataManager.getCartItems(), dataManager, this);
            rvCart.setAdapter(adapter);
            tvTotal.setText(dataManager.getCartTotal() + " ₽");
        }
    }

    @Override
    public void onCartChanged() {
        updateCart();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCart();
    }
}