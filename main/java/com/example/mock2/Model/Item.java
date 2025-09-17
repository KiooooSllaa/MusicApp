package com.example.mock2.Model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "items")
public class Item {
    @PrimaryKey(autoGenerate = true)
    private int id; // ID tự động tăng
    private String name;
    private String fileName;
    private int icon;
    private int iconselected;
    private boolean isSelected;
    private int volume;

    // Constructor
    public Item(String name, String fileName, int icon, int iconselected, boolean isSelected, int volume) {
        this.name = name;
        this.fileName = fileName;
        this.icon = icon;
        this.iconselected = iconselected;
        this.isSelected = isSelected;
        this.volume = volume;
    }

    // Getter và Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public int getIcon() {
        return icon;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public int getIconselected() {
        return iconselected;
    }

    public void setIconselected(int iconselected) {
        this.iconselected = iconselected;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }
}
