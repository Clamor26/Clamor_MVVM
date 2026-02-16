package com.example.mvvm.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mvvm.R;
import com.example.mvvm.model.FoodItems;

import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodViewHolder> {

    Context context;
    List<FoodItems> items;

    public FoodAdapter(Context context, List<FoodItems> items) {
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new FoodViewHolder(LayoutInflater.from(context).inflate(R.layout.item_food, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        holder.imageView.setImageResource(items.get(position).getImage());
        holder.foodName.setText(items.get(position).getFoodName());
        holder.foodDescription.setText(items.get(position).getDescription());
        holder.foodPrice.setText(items.get(position).getFoodPrice());
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void filterList(List<FoodItems> filteredList) {
        items = filteredList;
        notifyDataSetChanged();
    }
}
