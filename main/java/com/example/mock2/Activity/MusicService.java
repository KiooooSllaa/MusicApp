package com.example.mock2.Activity;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Debug;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import com.example.mock2.Fragment.RelaxSoundFragment;
import com.example.mock2.Model.RelaxSoundModel;
import com.example.mock2.R;

public class MusicService extends Service {
    private static MediaPlayer mediaPlayer;
    private static RelaxSoundModel currentSound;
    private static MusicService instance;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "MUSIC_CHANNEL_ID",
                    "Music Playback",
                    NotificationManager.IMPORTANCE_LOW
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && intent.hasExtra("soundInfo")) {
            RelaxSoundModel soundInfo = intent.getParcelableExtra("soundInfo");
            playSound(soundInfo, getApplicationContext());
        }

        Notification notification = new NotificationCompat.Builder(this, "MUSIC_CHANNEL_ID")
                .setContentTitle("Playing: " + (currentSound != null ? currentSound.getName() : "Music"))
                .setSmallIcon(R.drawable.ic_music)
                .setOngoing(true)
                .build();

        startForeground(1, notification);
        return START_STICKY;
    }

    public static void playSound(RelaxSoundModel soundInfo, Context context) {
        if (currentSound == soundInfo && mediaPlayer != null && mediaPlayer.isPlaying()) {
            return;
        }
        stopSound();

        currentSound = soundInfo;
        if (instance != null) {
            mediaPlayer = MediaPlayer.create(instance, instance.getResources().getIdentifier(
                    soundInfo.getFileName(), "raw", instance.getPackageName()));
            mediaPlayer.setLooping(false);
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    if(!mp.isLooping()) {
                        int indx = -1;
                        for (int i = 0; i < RelaxSoundFragment.soundList.size(); i++) {
                            RelaxSoundModel s = RelaxSoundFragment.soundList.get(i);
                            if (s.getName().equals(soundInfo.getName())) {
                                indx = i;
                            }
                        }
                        Log.d("TEST", RelaxSoundFragment.soundList.size() + " " + indx);
                        RelaxSoundModel soundModel = null;
                        if(indx + 1 >= RelaxSoundFragment.soundList.size()) {
                            soundModel = RelaxSoundFragment.soundList.get(0);
                        } else {
                            soundModel = RelaxSoundFragment.soundList.get(indx + 1);
                        }
                        playSound(soundModel, context);
                        MusicPlayerActivity.gI().changeSound(soundModel);
                    }
                }
            });
            mediaPlayer.start();
        }
    }

    public static void loopSound(boolean loop) {
        mediaPlayer.setLooping(loop);
    }

    public static void pauseSound() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
    }

    public static void resumeSound() {
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
    }

    public static void stopSound() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    public static boolean isPlaying() {
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    public static int getCurrentPosition() {
        return mediaPlayer != null ? mediaPlayer.getCurrentPosition() : 0;
    }

    public static void seekTo(int position) {
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(position);
        }
    }

    public static int getDuration() {
        return mediaPlayer != null ? mediaPlayer.getDuration() : 0;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopSound();
        instance = null;
    }
}
