package com.example.mock2.View;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mock2.Model.Item;
import com.example.mock2.R;

import java.util.List;

public class SelectedDialogAdapter extends RecyclerView.Adapter<SelectedDialogAdapter.ViewHolder> {

    private Context context;
    private List<Item> itemList;

    public SelectedDialogAdapter(Context context, List<Item> itemList) {
        this.context = context;
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.viewholder_dialog_selected, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Item item = itemList.get(position);
        Log.d("SelectedItem", "Binding item: " + item.getName() + ", Selected: " + item.isSelected());
        holder.txtName.setText(item.getName());
        holder.imgIcon.setImageResource(item.isSelected() ? item.getIconselected() : item.getIcon());
        holder.seekBarVolume.setProgress(item.getVolume());

        holder.itemView.setOnClickListener(v -> {
            item.setSelected(!item.isSelected());
            notifyItemChanged(position);
        });

        holder.seekBarVolume.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                item.setVolume(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    // Thêm phương thức để cập nhật danh sách item trong adapter
    public void setItemList(List<Item> newItemList) {
        if (newItemList != null) {
            this.itemList = newItemList;
            notifyDataSetChanged();  // Gọi notifyDataSetChanged() sau khi thay đổi dữ liệu
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName;
        ImageView imgIcon;
        SeekBar seekBarVolume;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.tv_selected);
            imgIcon = itemView.findViewById(R.id.imgSelected);
            seekBarVolume = itemView.findViewById(R.id.sb_volumn);
        }
    }
}
