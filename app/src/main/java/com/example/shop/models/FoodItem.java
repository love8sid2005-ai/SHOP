package com.example.shop.models;

public class FoodItem {
    private int id;
    private String name;
    private String description;
    private String ingredients;
    private int price;
    private int oldPrice;
    private int calories;
    private String category;
    private String subCategory;
    private boolean isPopular;
    private boolean isNew;
    private boolean isSpicy;
    private boolean isVegetarian;
    private int imageResId;
    private int cookingTime; // в минутах
    private int rating; // от 0 до 5
    private int reviewCount;

    public FoodItem(int id, String name, String description, String ingredients, int price,
                    int calories, String category, boolean isPopular) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.ingredients = ingredients;
        this.price = price;
        this.calories = calories;
        this.category = category;
        this.isPopular = isPopular;
        this.isNew = false;
        this.isSpicy = false;
        this.isVegetarian = false;
        this.oldPrice = 0;
        this.cookingTime = 10;
        this.rating = 4;
        this.reviewCount = 100;
    }

    public FoodItem(int id, String name, String description, String ingredients, int price,
                    int oldPrice, int calories, String category, boolean isPopular,
                    boolean isNew, boolean isSpicy, boolean isVegetarian,
                    int cookingTime, int rating, int reviewCount) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.ingredients = ingredients;
        this.price = price;
        this.oldPrice = oldPrice;
        this.calories = calories;
        this.category = category;
        this.isPopular = isPopular;
        this.isNew = isNew;
        this.isSpicy = isSpicy;
        this.isVegetarian = isVegetarian;
        this.cookingTime = cookingTime;
        this.rating = rating;
        this.reviewCount = reviewCount;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getIngredients() { return ingredients; }
    public int getPrice() { return price; }
    public int getOldPrice() { return oldPrice; }
    public boolean hasDiscount() { return oldPrice > 0; }
    public int getCalories() { return calories; }
    public String getCategory() { return category; }
    public String getSubCategory() { return subCategory; }
    public void setSubCategory(String subCategory) { this.subCategory = subCategory; }
    public boolean isPopular() { return isPopular; }
    public boolean isNew() { return isNew; }
    public boolean isSpicy() { return isSpicy; }
    public boolean isVegetarian() { return isVegetarian; }
    public int getCookingTime() { return cookingTime; }
    public int getRating() { return rating; }
    public int getReviewCount() { return reviewCount; }
    public int getImageResId() { return imageResId; }
    public void setImageResId(int imageResId) { this.imageResId = imageResId; }
}