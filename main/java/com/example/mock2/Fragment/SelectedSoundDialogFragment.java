package com.example.mock2.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.media.MediaPlayer;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mock2.Model.Sound;
import com.example.mock2.R;
import com.example.mock2.View.SoundViewModel;

import java.util.ArrayList;
import java.util.List;

public class SelectedSoundDialogFragment extends BottomSheetDialogFragment {

    public static SelectedSoundDialogFragment newInstance() {
        return new SelectedSoundDialogFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_selected_sound, container, false);

        SoundViewModel soundViewModel = new ViewModelProvider(requireActivity()).get(SoundViewModel.class);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        soundViewModel.getSelectedSounds().observe(getViewLifecycleOwner(), sounds -> {
            recyclerView.setAdapter(new SoundAdapter(sounds));
        });

        Button closeButton = view.findViewById(R.id.closeButton);
        closeButton.setOnClickListener(v -> dismiss());

        return view;
    }

    private class SoundAdapter extends RecyclerView.Adapter<SoundAdapter.SoundViewHolder> {
        private List<Sound> sounds;

        SoundAdapter(List<Sound> sounds) {
            this.sounds = sounds != null ? sounds : new ArrayList<>();
        }

        @NonNull
        @Override
        public SoundViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sound, parent, false);
            return new SoundViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull SoundViewHolder holder, int position) {
            holder.bind(sounds.get(position));
        }

        @Override
        public int getItemCount() {
            return sounds.size();
        }

        class SoundViewHolder extends RecyclerView.ViewHolder {
            private TextView soundName;
            private SeekBar volumeControl;
            private MediaPlayer mediaPlayer;

            SoundViewHolder(@NonNull View itemView) {
                super(itemView);
                soundName = itemView.findViewById(R.id.soundName);
                volumeControl = itemView.findViewById(R.id.volumeControl); // Đảm bảo ID đúng
            }

            void bind(Sound sound) {
                soundName.setText(sound.getName());

                // Giải phóng MediaPlayer cũ nếu có
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }

                // Khởi tạo MediaPlayer với âm thanh từ res/raw
                int soundResId = getSoundResId(sound.getName());
                mediaPlayer = MediaPlayer.create(itemView.getContext(), soundResId);

                if (mediaPlayer != null) {
                    mediaPlayer.setLooping(true); // Lặp lại âm thanh nếu cần
                    mediaPlayer.start();
                } else {
                    Log.e("MediaPlayerError", "Failed to create MediaPlayer for sound: " + sound.getName());
                }

                volumeControl.setProgress(sound.getVolume());
                volumeControl.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                        if (fromUser && mediaPlayer != null) {
                            sound.setVolume(progress);
                            float volume = progress / 10f;
                            mediaPlayer.setVolume(volume, volume);
                            Log.d("VolumeControl", "Sound: " + sound.getName() + ", Volume: " + volume);
                        }
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {}

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {}
                });
            }

            private int getSoundResId(String soundName) {
                switch (soundName) {
                    case "1":
                        return R.raw.jazz;
                    case "2":
                        return R.raw.tieng_ban_phim;
                    // Thêm các âm thanh khác ở đây
                    default:
                        throw new IllegalArgumentException("Sound not found: " + soundName);
                }
            }
        }
    }
}