package com.example.mock2.Fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.example.mock2.Database.AppDatabase;
import com.example.mock2.View.SelectedDialogAdapter;
import com.example.mock2.Model.Item;
import com.example.mock2.R;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.ArrayList;
import java.util.List;

public class SelectedDialogFragment extends BottomSheetDialogFragment {

    private RecyclerView recyclerView;
    private SelectedDialogAdapter adapter;
    private List<Item> itemList;
    private AppDatabase db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_selected_dialog, container, false);

        recyclerView = view.findViewById(R.id.rev_selected);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        db = AppDatabase.getInstance(getContext());
        // Sample data
        db.itemDao().getSelectedItems().observe(getViewLifecycleOwner(), new Observer<List<Item>>() {
            @Override
            public void onChanged(List<Item> selectedItems) {
                // Kiểm tra xem dữ liệu đã được truyền vào adapter chưa
                Log.d("SelectedItems", "Received selected items: " + selectedItems.size());

                if (adapter == null) {
                    // Nếu adapter chưa được khởi tạo, khởi tạo mới
                    adapter = new SelectedDialogAdapter(getContext(), selectedItems);
                    recyclerView.setAdapter(adapter);
                } else {
                    // Nếu adapter đã được khởi tạo, chỉ cần thông báo thay đổi dữ liệu
                    adapter.setItemList(selectedItems);  // Đảm bảo adapter cập nhật dữ liệu
                    adapter.notifyDataSetChanged();
                }
            }
        });
        recyclerView.setAdapter(adapter);
        return view;
    }
}
