package com.example.mock2.Activity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mock2.Model.RelaxSoundModel;
import com.example.mock2.R;

public class RelaxSoundActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_relax_sound);


        RelaxSoundModel soundInfo = getIntent().getParcelableExtra("soundInfo");

        if (soundInfo != null) {
            TextView nameTextView = findViewById(R.id.name_relaxsound);
            nameTextView.setText(soundInfo.getName());

            ImageView imageView = findViewById(R.id.img_relaxsound);
            imageView.setImageResource(getResourceId(soundInfo.getIcon(), "drawable", getPackageName()));

            mediaPlayer = MediaPlayer.create(this, getResources().getIdentifier(soundInfo.getFileName(), "raw", getPackageName()));
            mediaPlayer.start();
        }
    }

    private int getResourceId(String resourceName, String resourceType, String packageName) {
        return getResources().getIdentifier(resourceName, resourceType, packageName);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
