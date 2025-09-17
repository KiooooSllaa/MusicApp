package com.example.mock2.Model;

import android.os.Parcel;
import android.os.Parcelable;

public class Sound implements Parcelable {
    private String name;
    private int iconResId;
    private int activeIconResId;
    private int soundResId;
    private boolean isPlaying;
    private int volume;

    public Sound(String name, int iconResId, int activeIconResId, int soundResId) {
        this.name = name;
        this.iconResId = iconResId;
        this.activeIconResId = activeIconResId;
        this.soundResId = soundResId;
        this.isPlaying = false;
    }

    public int getVolume() {
        return volume;
    }

    public Sound(int volume, String name) {
        this.volume = volume;
        this.name = name;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    protected Sound(Parcel in) {
        name = in.readString();
        iconResId = in.readInt();
        activeIconResId = in.readInt();
        soundResId = in.readInt();
        isPlaying = in.readByte() != 0;
    }

    public static final Creator<Sound> CREATOR = new Creator<Sound>() {
        @Override
        public Sound createFromParcel(Parcel in) {
            return new Sound(in);
        }

        @Override
        public Sound[] newArray(int size) {
            return new Sound[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeString(name);
        parcel.writeInt(iconResId);
        parcel.writeInt(activeIconResId);
        parcel.writeInt(soundResId);
        parcel.writeByte((byte) (isPlaying ? 1 : 0));
    }

    // Getters and setters
    public String getName() { return name; }
    public int getIconResId() { return iconResId; }
    public int getActiveIconResId() { return activeIconResId; }
    public int getSoundResId() { return soundResId; }
    public boolean isPlaying() { return isPlaying; }
    public void setPlaying(boolean playing) { isPlaying = playing; }


}