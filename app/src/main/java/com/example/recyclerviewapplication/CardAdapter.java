package com.example.recyclerviewapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CardAdapter extends RecyclerView.Adapter<CardAdapter.ViewHolder> {

    private List<CardItem> cardList;

    public CardAdapter(List<CardItem> cardList) {
        this.cardList = cardList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        ImageView imageView;
        Button buttonCard;

        public ViewHolder(View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.textView);
            imageView = itemView.findViewById(R.id.imageView);
            buttonCard = itemView.findViewById(R.id.buttonCard);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CardItem item = cardList.get(position);

        holder.textView.setText(item.getTitle());
        holder.buttonCard.setText("Info");

        holder.buttonCard.setOnClickListener(v -> {

            android.content.Intent intent =
                    new android.content.Intent(v.getContext(), EventDetailActivity.class);

            intent.putExtra("title", item.getTitle());
            intent.putExtra("description", item.getDescription());

            v.getContext().startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return cardList.size();
    }
}