package com.example.shop;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.shop.models.Order;
import com.example.shop.utils.DataManager;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CheckoutActivity extends AppCompatActivity {

    private DataManager dataManager;
    private TextInputEditText etName, etPhone, etAddress, etComment;
    private RadioGroup rgPayment;
    private RadioButton rbCash, rbCard;
    private TextView tvTotal;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        dataManager = DataManager.getInstance(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        etName = findViewById(R.id.et_name);
        etPhone = findViewById(R.id.et_phone);
        etAddress = findViewById(R.id.et_address);
        etComment = findViewById(R.id.et_comment);
        rgPayment = findViewById(R.id.rg_payment);
        rbCash = findViewById(R.id.rb_cash);
        rbCard = findViewById(R.id.rb_card);
        tvTotal = findViewById(R.id.tv_total);
        btnConfirm = findViewById(R.id.btn_confirm);

        int total = dataManager.getCartTotal();
        tvTotal.setText(total + " ₽");

        // Заполняем имя из профиля, если есть
        String user = dataManager.getCurrentUser();
        if (!user.isEmpty()) {
            etName.setText(user);
        }

        btnConfirm.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String address = etAddress.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Введите имя", Toast.LENGTH_SHORT).show();
                return;
            }
            if (phone.isEmpty()) {
                Toast.makeText(this, "Введите телефон", Toast.LENGTH_SHORT).show();
                return;
            }
            if (address.isEmpty()) {
                Toast.makeText(this, "Введите адрес", Toast.LENGTH_SHORT).show();
                return;
            }

            String paymentMethod = rbCash.isChecked() ? "Наличные" : "Карта";
            String comment = etComment.getText().toString().trim();

            Order order = new Order();
            order.setId(String.valueOf(System.currentTimeMillis()));
            order.setDate(new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(new Date()));
            order.setCustomerName(name);
            order.setPhone(phone);
            order.setAddress(address);
            order.setComment(comment);
            order.setPaymentMethod(paymentMethod);
            order.setTotalAmount(dataManager.getCartTotal());
            order.setItems(dataManager.getCartItems());

            dataManager.addOrder(order);
            dataManager.clearCart();

            new AlertDialog.Builder(this)
                    .setTitle(getString(R.string.checkout_success_title))
                    .setMessage(getString(R.string.checkout_success_message))
                    .setPositiveButton(getString(R.string.ok), (dialog, which) -> {
                        finish();
                    })
                    .show();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}