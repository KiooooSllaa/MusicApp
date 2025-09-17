package com.example.mock2.Database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.mock2.Model.Item;

import java.util.List;

@Dao
public interface ItemDao {

    @Query("SELECT * FROM items WHERE isSelected = 1")
    LiveData<List<Item>> getSelectedItems();  // Sử dụng LiveData để tự động quan sát

    @Insert
    void insert(Item item);

    @Update
    void update(Item item);

    @Update
    void updateItems(List<Item> items);

    @Delete
    void delete(Item item);
}

