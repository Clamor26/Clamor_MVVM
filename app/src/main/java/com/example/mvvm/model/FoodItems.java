package com.example.mvvm.model;

public class FoodItems {

    int image;
    String foodName;
    String foodPrice;
    String description;

    public FoodItems(int image, String foodName, String foodPrice, String description) {
        this.image = image;
        this.foodName = foodName;
        this.foodPrice = foodPrice;
        this.description = description;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getFoodPrice() {
        return foodPrice;
    }

    public void setFoodPrice(String foodPrice) {
        this.foodPrice = foodPrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
