package com.example.mock2.View;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.mock2.Model.Sound;

import java.util.ArrayList;
import java.util.List;

public class SoundViewModel extends ViewModel {
    private MutableLiveData<List<Sound>> sounds = new MutableLiveData<>();
    private MutableLiveData<Boolean> isPlayingLiveData = new MutableLiveData<>();

    public void loadSounds() {
        // Load sounds from repository
    }

    public void togglePlayPause() {
        Boolean currentState = isPlayingLiveData.getValue();
        isPlayingLiveData.setValue(currentState != null ? !currentState : true);
    }
    private final MutableLiveData<List<Sound>> selectedSounds = new MutableLiveData<>(new ArrayList<>());

    public LiveData<List<Sound>> getSelectedSounds() {
        return selectedSounds;
    }

    public void setSelectedSounds(List<Sound> sounds) {
        selectedSounds.setValue(sounds);
    }
}