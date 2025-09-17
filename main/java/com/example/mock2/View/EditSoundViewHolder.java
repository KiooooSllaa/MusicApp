package com.example.mock2.View;

import android.content.ClipData;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.mock2.Model.Item;
import com.example.mock2.R;

public class EditSoundViewHolder extends RecyclerView.ViewHolder {
    public ImageView iconImageView;
    public TextView nameTextView;

    public EditSoundViewHolder(@NonNull View itemView) {
        super(itemView);
        iconImageView = itemView.findViewById(R.id.imageView);
        nameTextView = itemView.findViewById(R.id.textView);
    }

    public void bind(Item item) {
        nameTextView.setText(item.getName());
        iconImageView.setImageResource(item.getIcon());
    }
}

