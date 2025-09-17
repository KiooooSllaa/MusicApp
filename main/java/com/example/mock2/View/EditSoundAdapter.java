package com.example.mock2.View;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.example.mock2.Activity.SoundManager;
import com.example.mock2.Model.Item;
import com.example.mock2.Database.AppDatabase;
import com.example.mock2.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EditSoundAdapter extends RecyclerView.Adapter<EditSoundViewHolder> {
    private List<Item> itemList;
    private SoundManager soundManager;
    private OnItemClickListener onItemClickListener;
    private AppDatabase db;

    public interface OnItemClickListener {
        void onItemClick(Item item);
    }

    public EditSoundAdapter(List<Item> itemList, Context context, OnItemClickListener onItemClickListener) {
        this.itemList = itemList;
        this.soundManager = SoundManager.getInstance(context);
        this.onItemClickListener = onItemClickListener;
        db = Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, "app_database").build();
    }

    @NonNull
    @Override
    public EditSoundViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_dialog_edit, parent, false);
        return new EditSoundViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EditSoundViewHolder holder, int position) {
        Item item = itemList.get(position);

        // Hiển thị icon dựa trên trạng thái
        holder.iconImageView.setImageResource(item.isSelected() ? item.getIconselected() : item.getIcon());
        holder.nameTextView.setText(item.getName());

        holder.itemView.setOnClickListener(v -> {
            // Đổi trạng thái của item hiện tại
            item.setSelected(!item.isSelected());

            // Log trạng thái trước khi cập nhật
            Log.d("ItemBeforeUpdate", "Item: " + item.getName() + " Selected: " + item.isSelected());

            // Cập nhật cơ sở dữ liệu
            updateItemsInDatabase(item);

            // Cập nhật giao diện
            notifyItemChanged(position);

            // Phát âm thanh nếu item được chọn
            if (item.isSelected()) {
                soundManager.playSound(item.getFileName());
            } else {
                soundManager.stopSound(item.getFileName());
            }
            printSelectedItems();
        });


    }
    private void printSelectedItems() {
        // Lọc các item đã được chọn
        List<Item> selectedItems = new ArrayList<>();
        for (Item item : itemList) {
            if (item.isSelected()) {
                selectedItems.add(item);
            }
        }

        // In ra Logcat thông tin của các item đã chọn
        if (selectedItems.isEmpty()) {
            Log.d("SelectedItems", "No items selected");
        } else {
            for (Item selectedItem : selectedItems) {
                Log.d("SelectedItems", "Item selected: " + selectedItem.getName());
            }
        }
    }

    private void updateItemsInDatabase(Item item) {
        new Thread(() -> {
            db.itemDao().updateItems(Collections.singletonList(item));
        }).start();
    }

    public List<Item> getSelectedItems() {
        List<Item> selectedItems = new ArrayList<>();
        for (Item item : itemList) {
            if (item.isSelected()) {
                selectedItems.add(item);
            }
        }
        return selectedItems;
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public void updateData(List<Item> newItemList) {
        this.itemList = newItemList;
        notifyDataSetChanged();  // Đảm bảo RecyclerView cập nhật lại tất cả item
    }


}
