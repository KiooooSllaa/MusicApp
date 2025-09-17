package com.example.mock2.View;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.mock2.Model.Sound;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SoundGridAdapter extends RecyclerView.Adapter<SoundGridAdapter.ViewHolder> {
    private List<List<Sound>> pages = new ArrayList<>();
    private Map<Sound, View> soundViewMap = new HashMap<>();
    private SoundClickListener listener;
    private PlayStateListener playStateListener;

    public interface SoundClickListener {
        void onSoundClick(Sound sound);
    }

    public interface PlayStateListener {
        void onPlayStateChanged(boolean isPlaying);
    }

    public SoundGridAdapter(SoundClickListener listener) {
        this.listener = listener;
    }

    public void setPages(List<List<Sound>> pages) {
        this.pages = pages;
        notifyDataSetChanged();
    }

    public void setPlayStateListener(PlayStateListener listener) {
        this.playStateListener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        GridLayout gridLayout = new GridLayout(parent.getContext());
        ViewGroup.LayoutParams params = new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        );
        gridLayout.setLayoutParams(params);
        return new ViewHolder(gridLayout);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        List<Sound> pageItems = pages.get(position);
        GridLayout gridLayout = holder.gridLayout;
        gridLayout.removeAllViews();

        gridLayout.setColumnCount(3);
        gridLayout.setRowCount(3);

        int screenWidth = holder.itemView.getContext().getResources().getDisplayMetrics().widthPixels;
        int itemSize = (screenWidth - 64) / 3; // Trừ đi padding tổng cộng

        for (Sound sound : pageItems) {
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = itemSize;
            params.height = (int)(itemSize * 1.5); // Tỷ lệ cao hơn một chút
            params.setMargins(8, 8, 8, 8);

            RelativeLayout itemLayout = new RelativeLayout(holder.itemView.getContext());
            itemLayout.setLayoutParams(params);
            itemLayout.setBackgroundResource(sound.getIconResId());

            TextView nameText = new TextView(holder.itemView.getContext());
            RelativeLayout.LayoutParams textParams = new RelativeLayout.LayoutParams(
                    RelativeLayout.LayoutParams.WRAP_CONTENT,
                    RelativeLayout.LayoutParams.WRAP_CONTENT
            );
            textParams.addRule(RelativeLayout.CENTER_IN_PARENT);
            nameText.setLayoutParams(textParams);
            nameText.setText(sound.getName());
            nameText.setTextColor(Color.WHITE);
            nameText.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

            itemLayout.addView(nameText);
            soundViewMap.put(sound, itemLayout);

            itemLayout.setOnClickListener(v -> {
                if (listener != null) {
                    sound.setPlaying(!sound.isPlaying());
                    listener.onSoundClick(sound);
                    updateItemState(sound);

                    if (playStateListener != null) {
                        playStateListener.onPlayStateChanged(sound.isPlaying());
                    }
                }
            });

            gridLayout.addView(itemLayout);
        }
    }

    @Override
    public int getItemCount() {
        return pages.size();
    }

    private void updateItemState(Sound sound) {
        View itemView = soundViewMap.get(sound);
        if (itemView != null) {
            itemView.setBackgroundResource(
                    sound.isPlaying() ? sound.getActiveIconResId() : sound.getIconResId()
            );
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        GridLayout gridLayout;

        ViewHolder(View itemView) {
            super(itemView);
            gridLayout = (GridLayout) itemView;

            gridLayout.setColumnCount(3);
            gridLayout.setRowCount(3);
            gridLayout.setPadding(16, 16, 16, 16);

            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
            );
            gridLayout.setLayoutParams(layoutParams);
        }
    }
}