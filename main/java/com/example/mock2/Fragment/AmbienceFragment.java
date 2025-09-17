package com.example.mock2.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.example.mock2.View.SoundGridAdapter;
import com.example.mock2.Model.Sound;
import com.example.mock2.R;
import com.example.mock2.Activity.SoundManager;
import com.example.mock2.View.SoundViewModel;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class AmbienceFragment extends Fragment {
    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private SoundGridAdapter adapter;
    private SoundManager soundManager;
    private ImageView playButton;
    private ImageView selectedButton;
    private List<Sound> selectedSounds = new ArrayList<>();
    private boolean isPlaying = false;
    @Override
    public void onResume() {
        super.onResume();
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ambience, container, false);

        viewPager = view.findViewById(R.id.viewPager);
        tabLayout = view.findViewById(R.id.tabLayout);
        playButton = view.findViewById(R.id.playButton);
        selectedButton = view.findViewById(R.id.selectedButton);

        soundManager = new SoundManager(requireContext());
        adapter = new SoundGridAdapter(new SoundGridAdapter.SoundClickListener() {
            @Override
            public void onSoundClick(Sound sound) {
                if (selectedSounds.contains(sound)) {
                    selectedSounds.remove(sound);
                    soundManager.stopSound(String.valueOf(sound));
                } else {
                    selectedSounds.add(sound);
                    soundManager.playSound(String.valueOf(sound));
                }
                updatePlayState();
            }
        });

        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    // Có thể set title cho tab nếu cần
                }).attach();

        playButton.setOnClickListener(v -> {
            isPlaying = !isPlaying;
            if (isPlaying) {
                for (Sound sound : selectedSounds) {
                    soundManager.playSound(String.valueOf(sound));
                }
            } else {
                soundManager.stopAllSounds();
            }
            updatePlayButton(isPlaying);
        });
        SoundViewModel soundViewModel = new ViewModelProvider(requireActivity()).get(SoundViewModel.class);

        selectedButton.setOnClickListener(v -> {
            if (selectedSounds != null && !selectedSounds.isEmpty()) {
                soundViewModel.setSelectedSounds(new ArrayList<>(selectedSounds));
                SelectedSoundDialogFragment selectedSoundDialogFragment = new SelectedSoundDialogFragment();
                getActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedSoundDialogFragment)
                        .addToBackStack(null)
                        .commit();
            } else {
                Toast.makeText(getContext(), "Không có sound nào được chọn", Toast.LENGTH_SHORT).show();
            }
        });
        initSoundData();
        return view;
    }

    private void updatePlayState() {
        isPlaying = !selectedSounds.isEmpty();
        updatePlayButton(isPlaying);
        updateSelectedCount();
    }

    private void updatePlayButton(boolean isPlaying) {
        if (isPlaying) {
            playButton.setImageResource(R.drawable.ic_pause);
        } else {
            playButton.setImageResource(R.drawable.ic_play);
        }
    }

    private void updateSelectedCount() {
        // Cập nhật giao diện để hiển thị số lượng icon đã chọn
        // selectedButton.setText(String.valueOf(selectedSounds.size()));
    }

    private void initSoundData() {
        List<List<Sound>> pages = new ArrayList<>();
        List<Sound> page1 = new ArrayList<>();

        page1.add(new Sound(
                "Rain",
                R.drawable.ic_rain,
                R.drawable.ic_rain_active,
                R.raw.rain_sound
        ));

        page1.add(new Sound("1", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.jazz));
        page1.add(new Sound("2", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_ban_phim));
//        page1.add(new Sound("3", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_sao));
//        page1.add(new Sound("4", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_lua));
//        page1.add(new Sound("5", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page1.add(new Sound("6", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page1.add(new Sound("7", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page1.add(new Sound("8", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));

        pages.add(page1);
//        List<Sound> page2 = new ArrayList<>();
//        page2.add(new Sound("9", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page2.add(new Sound("10", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page2.add(new Sound("11", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page2.add(new Sound("12", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page2.add(new Sound("13", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page2.add(new Sound("", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page2.add(new Sound("", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page2.add(new Sound("", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        page2.add(new Sound("", R.drawable.ic_rain, R.drawable.ic_rain_active, R.raw.tieng_song));
//        pages.add(page2);
        adapter.setPages(pages);
    }


}