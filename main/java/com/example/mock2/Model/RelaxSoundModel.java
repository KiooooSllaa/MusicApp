package com.example.mock2.Model;

import android.os.Parcel;
import android.os.Parcelable;

public class RelaxSoundModel implements Parcelable {
    private String name;
    private String fileName;
    private String icon;
    private int volume;
    private String category;

    public RelaxSoundModel(String name, String fileName, String icon, int volume, String category) {
        this.name = name;
        this.fileName = fileName;
        this.icon = icon;
        this.volume = volume;
        this.category = category;
    }

    protected RelaxSoundModel(Parcel in) {
        name = in.readString();
        fileName = in.readString();
        icon = in.readString();
        volume = in.readInt();
        category=in.readString();
    }

    public static final Creator<RelaxSoundModel> CREATOR = new Creator<RelaxSoundModel>() {
        @Override
        public RelaxSoundModel createFromParcel(Parcel in) {
            return new RelaxSoundModel(in);
        }

        @Override
        public RelaxSoundModel[] newArray(int size) {
            return new RelaxSoundModel[size];
        }
    };

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeString(name);
        parcel.writeString(fileName);
        parcel.writeString(icon);
        parcel.writeInt(volume);
        parcel.writeString(category);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return name;
    }

    public String getFileName() {
        return fileName;
    }

    public String getIcon() {
        return icon;
    }

    public int getVolume() {
        return volume;
    }
    public String getCategory() {
        return category;
    }
}
