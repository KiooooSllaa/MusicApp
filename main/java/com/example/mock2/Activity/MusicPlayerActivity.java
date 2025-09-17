package com.example.mock2.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mock2.Fragment.EditDialogFragment;
import com.example.mock2.Fragment.SelectedDialogFragment;
import com.example.mock2.Model.RelaxSoundModel;
import com.example.mock2.R;

public class MusicPlayerActivity extends AppCompatActivity {
    private TextView startTimeText, endTimeText, nameTextView;
    private SeekBar seekBar;
    private ImageView imageView, playPauseButton, backButton;
    private Handler handler = new Handler();
    private RelaxSoundModel currentSoundModel;
    private Runnable updateSeekBarTask; // Định nghĩa một Runnable để sử dụng trong handler
    private CheckBox loopBtn;

    private static MusicPlayerActivity instance;

    public static MusicPlayerActivity gI() {
        return instance;
    }

    public void changeSound(RelaxSoundModel sound) {
        currentSoundModel = sound;
        if (currentSoundModel != null) {
            int iconResourceId = getResources().getIdentifier(
                    currentSoundModel.getIcon(),
                    "drawable",
                    getPackageName()
            );
            imageView.setImageResource(iconResourceId);
            nameTextView.setText(currentSoundModel.getName());
            seekBar.setMax(MusicService.getDuration());
            endTimeText.setText(formatTime(MusicService.getDuration()));
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        instance = this;
        setContentView(R.layout.activity_sound_player);

        // Find views by their IDs
        startTimeText = findViewById(R.id.start_time);
        endTimeText = findViewById(R.id.end_time);
        seekBar = findViewById(R.id.seekBar);
        playPauseButton = findViewById(R.id.pause_btn);
        backButton = findViewById(R.id.back_btn);
        imageView = findViewById(R.id.img_relaxsound);
        nameTextView = findViewById(R.id.name_relaxsound);
        loopBtn = findViewById(R.id.loopBtn);
        ImageView editBtn = findViewById(R.id.edit_btn);
        editBtn.setOnClickListener(v -> {
            EditDialogFragment editBottomSheetFragment = new EditDialogFragment();
            editBottomSheetFragment.show(getSupportFragmentManager(), editBottomSheetFragment.getTag());
        });

        ImageView selectedbtn = findViewById(R.id.selecte_btn);
        selectedbtn.setOnClickListener(v ->{
            SelectedDialogFragment selectedDialogFragment = new SelectedDialogFragment();
            selectedDialogFragment.show(getSupportFragmentManager(),selectedDialogFragment.getTag());
        });

        // Retrieve the sound information from the intent
        currentSoundModel = getIntent().getParcelableExtra("soundInfo");

        if (currentSoundModel != null) {
            int iconResourceId = getResources().getIdentifier(
                    currentSoundModel.getIcon(),
                    "drawable",
                    getPackageName()
            );
            imageView.setImageResource(iconResourceId);
            nameTextView.setText(currentSoundModel.getName());

            Intent intent = new Intent(this, MusicService.class);
            intent.putExtra("soundInfo", currentSoundModel);
            startService(intent);

            // Set SeekBar max duration
            handler.postDelayed(() -> {
                seekBar.setMax(MusicService.getDuration());
                endTimeText.setText(formatTime(MusicService.getDuration()));
            }, 1000);
        }
        backButton.setOnClickListener(v -> {
            // Quay lại màn hình trước đó
            onBackPressed();
        });
        loopBtn.setOnClickListener(v -> {
            MusicService.loopSound(loopBtn.isChecked());
        });
        if (MusicService.isPlaying()) {
            playPauseButton.setImageResource(R.drawable.play); // MediaPlayer đang chạy
        } else {
            playPauseButton.setImageResource(R.drawable.pause); // MediaPlayer đang dừng
        }

        // Xử lý sự kiện click nút Play/Pause
        playPauseButton.setOnClickListener(v -> {
            if (MusicService.isPlaying()) {
                MusicService.pauseSound(); // Dừng nhạc
                playPauseButton.setImageResource(R.drawable.play); // Cập nhật biểu tượng Play
            } else {
                MusicService.resumeSound(); // Tiếp tục phát nhạc
                playPauseButton.setImageResource(R.drawable.pause); // Cập nhật biểu tượng Pause
            }
        });

        // Cập nhật SeekBar và thời gian
        startSeekBarUpdate();

        // Xử lý sự kiện SeekBar thay đổi
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    MusicService.seekTo(progress); // Chuyển vị trí nhạc nếu người dùng thay đổi
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Không cần xử lý
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Không cần xử lý
            }
        });
    }

    private void startSeekBarUpdate() {
        updateSeekBarTask = new Runnable() {
            @Override
            public void run() {
                if (MusicService.isPlaying()) {
                    int currentPosition = MusicService.getCurrentPosition();
                    seekBar.setProgress(currentPosition); // Cập nhật vị trí SeekBar
                    startTimeText.setText(formatTime(currentPosition)); // Cập nhật thời gian bắt đầu
                }
                handler.postDelayed(this, 1000); // Lặp lại sau 1 giây
            }
        };
        handler.post(updateSeekBarTask);
    }

    private String formatTime(int milliseconds) {
        int minutes = (milliseconds / 1000) / 60;
        int seconds = (milliseconds / 1000) % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Loại bỏ các callbacks để tránh memory leaks
        if (handler != null && updateSeekBarTask != null) {
            handler.removeCallbacks(updateSeekBarTask);
        }
    }
}
