package com.example.mvvm.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.mvvm.R;
import com.example.mvvm.model.FoodItems;

import java.util.ArrayList;
import java.util.List;

public class FoodViewModel extends ViewModel {

    private MutableLiveData<List<FoodItems>> foodItemsLiveData;
    private List<FoodItems> allFoodItems;

    public LiveData<List<FoodItems>> getFoodItems() {
        if (foodItemsLiveData == null) {
            foodItemsLiveData = new MutableLiveData<>();
            loadFoodItems();
        }
        return foodItemsLiveData;
    }

    private void loadFoodItems() {
        allFoodItems = new ArrayList<>();
        allFoodItems.add(new FoodItems(R.drawable.burger, "Burger", "P100", ""));
        allFoodItems.add(new FoodItems(R.drawable.pizza, "Pizza", "P100", ""));
        allFoodItems.add(new FoodItems(R.drawable.fries, "Fries", "P50", ""));
        allFoodItems.add(new FoodItems(R.drawable.hotfudge, "Hot Fudge", "P75", ""));
        allFoodItems.add(new FoodItems(R.drawable.ultimatesplit, "Ultimate Split", "P120", ""));
        allFoodItems.add(new FoodItems(R.drawable.goldenhoneycomb, "Golden Honeycomb", "P90", ""));
        foodItemsLiveData.setValue(allFoodItems);
    }

    public void filter(String text) {
        if (text == null || text.isEmpty()) {
            foodItemsLiveData.setValue(allFoodItems);
            return;
        }

        List<FoodItems> filteredList = new ArrayList<>();
        for (FoodItems item : allFoodItems) {
            if (item.getFoodName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        foodItemsLiveData.setValue(filteredList);
    }
}
