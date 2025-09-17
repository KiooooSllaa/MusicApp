package com.example.mock2.Fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mock2.Activity.RelaxSoundActivity;
import com.example.mock2.Activity.MusicPlayerActivity;
import com.example.mock2.View.RelaxSoundViewModel;
import com.example.mock2.Model.RelaxSoundModel;
import com.example.mock2.R;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RelaxSoundFragment extends Fragment {

    private RecyclerView recyclerView;
    private RelaxSoundViewModel adapter;
    public static List<RelaxSoundModel> soundList;
    private List<RelaxSoundModel> filteredSoundList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_relax_sound, container, false);

        recyclerView = view.findViewById(R.id.recyclerRelaxSound);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        soundList = new ArrayList<>();
        soundList.add(new RelaxSoundModel("Piano", "tieng_dan_1", "piano", 150, "Relax"));
        soundList.add(new RelaxSoundModel("Relax Time", "giai_dieu_em_ai", "relaxtime", 150, "Relax"));
        soundList.add(new RelaxSoundModel("Heavy Rain", "mua_nang_hat", "heavyrain", 150, "Rain"));
        soundList.add(new RelaxSoundModel("Spring Rain", "mua_ben_cua_so", "springrain", 150, "Rain"));
        soundList.add(new RelaxSoundModel("Memories", "tieng_dan_du_duong", "memories", 150,"Sleep"));
        soundList.add(new RelaxSoundModel("Light Rain", "mua_bao", "lightrain", 150, "Rain"));
        soundList.add(new RelaxSoundModel("Zither", "tieng_dan_du_duong", "zither", 150,"Sleep"));
        soundList.add(new RelaxSoundModel("Clock", "tieng_kim_dong_ho", "clock", 150,"Sleep"));
        soundList.add(new RelaxSoundModel("Autumn Jungle", "forest_forest", "autumjungle", 150, "Relax"));
        soundList.add(new RelaxSoundModel("Rain on Roof", "mua_tren_mai_nha", "rainonroof", 150, "Rain"));
        soundList.add(new RelaxSoundModel("City Life", "tieng_mua_trong_thanh_pho", "citylife", 150, "Relax"));
        soundList.add(new RelaxSoundModel("Lullaby Music Box", "giai_dieu_em_ai", "lulababy", 150,"Sleep"));
        soundList.add(new RelaxSoundModel("Beach", "tieng_song_bien", "beach", 150, "Relax"));



        filteredSoundList = new ArrayList<>(soundList);

        adapter = new RelaxSoundViewModel(getContext(), filteredSoundList, this::handleSoundItemClick);
        recyclerView.setAdapter(adapter);

        // Set up click listeners for the filter buttons
        view.findViewById(R.id.all_txt).setOnClickListener(v -> filterSounds("All"));
        view.findViewById(R.id.sleepy_txt).setOnClickListener(v -> filterSounds("Sleep"));
        view.findViewById(R.id.rain_txt).setOnClickListener(v -> filterSounds("Rain"));
        view.findViewById(R.id.relax_txt).setOnClickListener(v -> filterSounds("Relax"));

        return view;
    }

    private void filterSounds(String category) {
        if (category.equals("All")) {
            filteredSoundList = new ArrayList<>(soundList);
        } else {
            filteredSoundList = soundList.stream()
                    .filter(sound -> sound.getCategory().equals(category))
                    .collect(Collectors.toList());
        }
        adapter.updateSoundList(filteredSoundList);
    }

    private void handleSoundItemClick(RelaxSoundModel soundModel) {
        Intent intent = new Intent(getActivity(), MusicPlayerActivity.class);
        intent.putExtra("soundInfo", soundModel);
        startActivity(intent);
    }
}
