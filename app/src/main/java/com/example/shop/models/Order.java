package com.example.shop.models;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String id;
    private String date;
    private String customerName;
    private String phone;
    private String address;
    private String comment;
    private String paymentMethod;
    private int totalAmount;
    private List<CartItem> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public Order(String id, String date, String customerName, String phone,
                 String address, String comment, String paymentMethod, int totalAmount, List<CartItem> items) {
        this.id = id;
        this.date = date;
        this.customerName = customerName;
        this.phone = phone;
        this.address = address;
        this.comment = comment;
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
        this.items = items;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public int getTotalAmount() { return totalAmount; }
    public void setTotalAmount(int totalAmount) { this.totalAmount = totalAmount; }
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
}