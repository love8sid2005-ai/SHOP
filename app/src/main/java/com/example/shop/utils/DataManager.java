package com.example.shop.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.shop.models.CartItem;
import com.example.shop.models.FoodItem;
import com.example.shop.models.Order;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static DataManager instance;
    private Context context;
    private Gson gson;
    private List<FoodItem> menuItems;
    private List<CartItem> cartItems;
    private List<Order> orderHistory;
    private String currentUser;
    private int bonusBalance;

    private DataManager(Context context) {
        this.context = context.getApplicationContext();
        this.gson = new Gson();
        loadData();
        initMenu();
    }

    public static synchronized DataManager getInstance(Context context) {
        if (instance == null) {
            instance = new DataManager(context);
        }
        return instance;
    }

    private void loadData() {
        SharedPreferences prefs = context.getSharedPreferences("shop_prefs", Context.MODE_PRIVATE);

        String cartJson = prefs.getString("cart", "");
        if (!cartJson.isEmpty()) {
            Type type = new TypeToken<List<CartItem>>(){}.getType();
            cartItems = gson.fromJson(cartJson, type);
        } else {
            cartItems = new ArrayList<>();
        }

        String ordersJson = prefs.getString("orders", "");
        if (!ordersJson.isEmpty()) {
            Type type = new TypeToken<List<Order>>(){}.getType();
            orderHistory = gson.fromJson(ordersJson, type);
        } else {
            orderHistory = new ArrayList<>();
        }

        currentUser = prefs.getString("current_user", "");
        bonusBalance = prefs.getInt("bonus_balance", 0);
    }

    public void saveData() {
        SharedPreferences prefs = context.getSharedPreferences("shop_prefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("cart", gson.toJson(cartItems));
        editor.putString("orders", gson.toJson(orderHistory));
        editor.putString("current_user", currentUser);
        editor.putInt("bonus_balance", bonusBalance);
        editor.apply();
    }

    private void initMenu() {
        menuItems = new ArrayList<>();

        // ==================== БУРГЕРЫ ====================
        menuItems.add(new FoodItem(1, "ЦЕХ XXL", "Двойная мраморная говядина, тройной сыр, бекон, карамелизированный лук, соус \"Цех\", булочка бриошь",
                "Говядина 2x200г, сыр чеддер, сыр гауда, сыр пармезан, бекон, лук, соус", 649, 799, 980, "burgers", true, true, false, false, 15, 5, 342));

        menuItems.add(new FoodItem(2, "Черный Цех", "Черная булочка с активированным углем, говядина, голубой сыр, руккола, вяленые томаты, трюфельный соус",
                "Говядина 200г, сыр дорблю, руккола, томаты, трюфельный соус", 599, 0, 720, "burgers", true, true, false, false, 12, 5, 256));

        menuItems.add(new FoodItem(3, "Цех Золотой", "Золотая булочка с куркумой, мраморная говядина, фуа-гра, черная икра, трюфель, золотая фольга",
                "Говядина 180г, фуа-гра, икра, трюфель", 2499, 2999, 1250, "burgers", true, true, false, false, 20, 5, 89));

        menuItems.add(new FoodItem(4, "Цех Огненный", "Говядина, перец халапеньо, острый соус \"Дьявол\", сыр с перцем, хрустящий лук",
                "Говядина 200г, халапеньо, острый соус, сыр, лук", 459, 0, 680, "burgers", true, false, true, false, 10, 5, 178));

        menuItems.add(new FoodItem(5, "Цех Сырный", "Говядина, четыре вида сыра: чеддер, гауда, моцарелла, пармезан, сырный соус",
                "Говядина 180г, сыры, сырный соус", 529, 0, 890, "burgers", true, false, false, false, 10, 4, 312));

        menuItems.add(new FoodItem(6, "Цех BBQ", "Говядина, бекон, луковые кольца, соус BBQ, сыр чеддер, соленые огурцы",
                "Говядина 200г, бекон, лук, соус BBQ, сыр, огурцы", 479, 0, 750, "burgers", true, false, false, false, 12, 5, 289));

        menuItems.add(new FoodItem(7, "Цех Авокадо", "Куриная грудка, авокадо, салат айсберг, томаты, соус песто, булочка с зелёным чаем",
                "Курица 180г, авокадо, салат, томаты, песто", 489, 0, 540, "burgers", true, false, false, false, 10, 4, 167));

        menuItems.add(new FoodItem(8, "Цех Грибной", "Портобелло, грибной соус, трюфельное масло, руккола, пармезан, веганская булочка",
                "Грибы портобелло, грибной соус, трюфель, руккола, пармезан", 429, 0, 480, "burgers", false, false, false, true, 10, 4, 134));

        // ==================== ЗАКУСКИ ====================
        menuItems.add(new FoodItem(13, "Картошка Цех", "Картофель фри с трюфельным маслом, пармезаном и розовой солью",
                "Картофель, трюфельное масло, пармезан, соль", 199, 0, 380, "snacks", true, false, false, false, 8, 5, 567));

        menuItems.add(new FoodItem(14, "Крылья Цех", "Куриные крылья в остром соусе \"Буйвол\" с соусом блючиз",
                "Куриные крылья 6шт, соус буйвол, блючиз", 349, 0, 520, "snacks", true, false, true, false, 15, 5, 423));

        menuItems.add(new FoodItem(15, "Наггетсы Премиум", "Куриное филе в панировке из пармезана и трав, соус цезарь",
                "Курица 8шт, пармезан, травы, соус цезарь", 289, 0, 430, "snacks", true, false, false, false, 10, 4, 389));

        menuItems.add(new FoodItem(16, "Стрипсы Цех", "Куриные стрипсы в панировке из кукурузных хлопьев, острый соус",
                "Курица 5шт, кукурузные хлопья, острый соус", 299, 0, 450, "snacks", false, false, true, false, 10, 4, 234));

        menuItems.add(new FoodItem(17, "Луковые кольца", "Хрустящие кольца лука в кляре, соус ранч",
                "Лук, кляр, соус ранч", 179, 0, 320, "snacks", false, false, false, true, 8, 4, 278));

        menuItems.add(new FoodItem(18, "Сырные палочки", "Моцарелла в панировке, томатный соус",
                "Моцарелла 6шт, томатный соус", 249, 0, 380, "snacks", false, true, false, false, 8, 4, 312));

        // ==================== САЛАТЫ ====================
        menuItems.add(new FoodItem(23, "Цезарь с креветками", "Романо, креветки, пармезан, сухарики, соус цезарь",
                "Салат романо, креветки 6шт, пармезан, сухарики, соус цезарь", 489, 0, 380, "salads", true, false, false, false, 8, 5, 456));

        menuItems.add(new FoodItem(24, "Цезарь с курицей", "Романо, куриное филе, пармезан, сухарики, соус цезарь",
                "Салат романо, курица 150г, пармезан, сухарики, соус цезарь", 389, 0, 420, "salads", true, false, false, false, 8, 5, 567));

        menuItems.add(new FoodItem(25, "Греческий салат", "Фета, оливки, огурцы, томаты, перец, красный лук, орегано",
                "Фета, оливки, огурцы, томаты, перец, лук, орегано", 329, 0, 280, "salads", false, false, false, true, 5, 4, 345));

        // ==================== НАПИТКИ ====================
        menuItems.add(new FoodItem(29, "Лимонад Цех", "Домашний лимонад с имбирем и мятой",
                "Имбирь, мята, лимон, газированная вода", 179, 0, 120, "drinks", true, false, false, true, 3, 5, 678));

        menuItems.add(new FoodItem(30, "Матча латте", "Японский зеленый чай матча с молоком",
                "Матча, молоко", 199, 0, 180, "drinks", false, false, false, true, 4, 4, 234));

        menuItems.add(new FoodItem(31, "Кола", "Coca-Cola 0.5л", "Газированный напиток", 99, 0, 210, "drinks", true, false, false, false, 1, 4, 890));

        // ==================== ДЕСЕРТЫ ====================
        menuItems.add(new FoodItem(37, "Чизкейк Нью-Йорк", "Классический чизкейк с ягодным соусом",
                "Сливочный сыр, печенье, ягоды", 289, 0, 420, "desserts", true, false, false, false, 5, 5, 456));

        menuItems.add(new FoodItem(38, "Тирамису", "Итальянский десерт с маскарпоне и кофе",
                "Маскарпоне, савоярди, кофе, какао", 299, 0, 380, "desserts", true, false, false, false, 5, 5, 389));

        menuItems.add(new FoodItem(39, "Маффин шоколадный", "Шоколадный маффин с жидкой начинкой",
                "Шоколад, масло, яйца, мука", 149, 0, 350, "desserts", false, false, false, false, 3, 4, 567));

        // ==================== КОМБО ====================
        menuItems.add(new FoodItem(45, "Комбо XXL", "ЦЕХ XXL + Картошка Цех + Лимонад Цех",
                "Бургер, картошка, лимонад", 999, 1199, 1480, "combo", true, true, false, false, 15, 5, 234));

        menuItems.add(new FoodItem(46, "Комбо Семейный", "2 любых бургера + 2 картошки + 2 напитка + 6 наггетсов",
                "2 бургера, 2 картошки, 2 напитка, наггетсы", 1799, 2199, 2650, "combo", true, true, false, false, 20, 5, 189));
    }

    public List<FoodItem> getMenuItems() {
        return menuItems;
    }

    public List<FoodItem> getItemsByCategory(String category) {
        List<FoodItem> result = new ArrayList<>();
        for (FoodItem item : menuItems) {
            if (item.getCategory().equals(category)) {
                result.add(item);
            }
        }
        return result;
    }

    public List<FoodItem> getPopularItems() {
        List<FoodItem> result = new ArrayList<>();
        for (FoodItem item : menuItems) {
            if (item.isPopular()) {
                result.add(item);
            }
        }
        return result;
    }

    public List<FoodItem> getNewItems() {
        List<FoodItem> result = new ArrayList<>();
        for (FoodItem item : menuItems) {
            if (item.isNew()) {
                result.add(item);
            }
        }
        return result;
    }

    public List<FoodItem> getSpicyItems() {
        List<FoodItem> result = new ArrayList<>();
        for (FoodItem item : menuItems) {
            if (item.isSpicy()) {
                result.add(item);
            }
        }
        return result;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void addToCart(FoodItem item) {
        for (CartItem cartItem : cartItems) {
            if (cartItem.getFoodItem().getId() == item.getId()) {
                cartItem.setQuantity(cartItem.getQuantity() + 1);
                saveData();
                return;
            }
        }
        cartItems.add(new CartItem(item, 1));
        saveData();
    }

    public void removeFromCart(int itemId) {
        cartItems.removeIf(item -> item.getFoodItem().getId() == itemId);
        saveData();
    }

    public void updateQuantity(int itemId, int quantity) {
        for (CartItem item : cartItems) {
            if (item.getFoodItem().getId() == itemId) {
                if (quantity <= 0) {
                    cartItems.remove(item);
                } else {
                    item.setQuantity(quantity);
                }
                break;
            }
        }
        saveData();
    }

    public int getCartTotal() {
        int total = 0;
        for (CartItem item : cartItems) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void clearCart() {
        cartItems.clear();
        saveData();
    }

    public void addOrder(Order order) {
        orderHistory.add(0, order);
        saveData();
        bonusBalance += (int)(order.getTotalAmount() * 0.05);
        saveData();
    }

    public List<Order> getOrderHistory() {
        return orderHistory;
    }

    public String getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(String user) {
        this.currentUser = user;
        saveData();
    }

    public int getBonusBalance() {
        return bonusBalance;
    }

    public void applyBonus(int amount) {
        if (bonusBalance >= amount) {
            bonusBalance -= amount;
            saveData();
        }
    }
}