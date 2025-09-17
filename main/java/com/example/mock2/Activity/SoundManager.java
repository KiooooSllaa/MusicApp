package com.example.mock2.Activity;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.Log;

import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private static SoundManager instance;
    private Map<String, MediaPlayer> activeMediaPlayers;
    private Context context;


    public SoundManager(Context context) {
        this.context = context.getApplicationContext();
        this.activeMediaPlayers = new HashMap<>();
    }


    public static synchronized SoundManager getInstance(Context context) {
        if (instance == null) {
            instance = new SoundManager(context);
        }
        return instance;
    }

    // Method to play sound from raw resources
    public void playSound(String fileName) {
        if (!activeMediaPlayers.containsKey(fileName)) {
            try {
                int resourceId = context.getResources().getIdentifier(fileName, "raw", context.getPackageName());
                if (resourceId != 0) {
                    MediaPlayer mediaPlayer = MediaPlayer.create(context, resourceId);
                    if (mediaPlayer != null) {
                        mediaPlayer.setLooping(true); // Looping có thể bật nếu cần
                        mediaPlayer.start();
                        activeMediaPlayers.put(fileName, mediaPlayer);

                        mediaPlayer.setOnCompletionListener(mp -> {
                            mp.release();
                            activeMediaPlayers.remove(fileName);
                        });
                    } else {
                        Log.e("SoundManager", "MediaPlayer creation failed for: " + fileName);
                    }
                } else {
                    Log.e("SoundManager", "Sound resource not found: " + fileName);
                }
            } catch (Exception e) {
                Log.e("SoundManager", "Error playing sound: " + fileName, e);
            }
        } else {
            Log.d("SoundManager", "Sound already playing: " + fileName);
        }
    }



    // Method to stop a specific sound
    public void stopSound(String fileName) {
        MediaPlayer mediaPlayer = activeMediaPlayers.get(fileName);
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            activeMediaPlayers.remove(fileName);
            Log.d("SoundManager", "Stopped sound: " + fileName);
        } else {
            Log.e("SoundManager", "No active sound found for: " + fileName);
        }
    }


    // Method to stop all sounds
    public void stopAllSounds() {
        for (Map.Entry<String, MediaPlayer> entry : activeMediaPlayers.entrySet()) {
            MediaPlayer mediaPlayer = entry.getValue();
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.release();
            }
        }
        activeMediaPlayers.clear();
        Log.d("SoundManager", "Stopped all sounds.");
    }

    // Optional: Release all resources when done
    public void release() {
        stopAllSounds();
        instance = null; // Clear the instance for garbage collection
        Log.d("SoundManager", "Released SoundManager resources.");
    }
}
