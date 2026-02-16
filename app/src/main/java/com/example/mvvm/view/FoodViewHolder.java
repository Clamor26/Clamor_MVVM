package com.example.mvvm.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mvvm.R;

public class FoodViewHolder extends RecyclerView.ViewHolder {

    ImageView imageView;
    TextView foodName, foodDescription, foodPrice;

    public FoodViewHolder(@NonNull View itemView) {
        super(itemView);
        imageView = itemView.findViewById(R.id.food_image);
        foodName = itemView.findViewById(R.id.food_name);
        foodDescription = itemView.findViewById(R.id.food_description);
        foodPrice = itemView.findViewById(R.id.food_price);
    }
}
