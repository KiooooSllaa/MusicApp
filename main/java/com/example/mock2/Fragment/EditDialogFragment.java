package com.example.mock2.Fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.example.mock2.Activity.SoundManager;
import com.example.mock2.Database.AppDatabase;
import com.example.mock2.Model.Item;
import com.example.mock2.R;
import com.example.mock2.View.EditSoundPageAdapter;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import java.util.ArrayList;
import java.util.List;

public class EditDialogFragment extends BottomSheetDialogFragment {
    private ViewPager2 viewPager2;
    private EditSoundPageAdapter pageAdapter;
    private List<Item> itemList;
    private DotsIndicator dotsIndicator;
    private SoundManager soundManager;
    private SharedPreferences sharedPreferences;
    private AppDatabase db;
    private static final String PREFS_NAME = "selection_prefs";

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        soundManager = SoundManager.getInstance(requireContext());
        sharedPreferences = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_edit, container, false);
        viewPager2 = view.findViewById(R.id.viewPager2);
        dotsIndicator = view.findViewById(R.id.dotIndicator);
        Button btnDone = view.findViewById(R.id.btn_done);
        btnDone.setOnClickListener(v -> dismiss());
        // Tạo danh sách các trang, mỗi trang chứa 9 item
        itemList = new ArrayList<>();
        itemList.add(new Item("Rain", "mua", R.drawable.ic_rain, R.drawable.rain, false, 80));
        itemList.add(new Item("Thunder", "mua_va_sam", R.drawable.ic_thunder, R.drawable.thunder, false, 80));
        itemList.add(new Item("Rain on Roof", "mua_tren_mai_nha", R.drawable.ic_rainonroff, R.drawable.rainroof, false, 80));
        itemList.add(new Item("Rain on Leafs", "mua_tren_la_cay", R.drawable.ic_rainonleaf, R.drawable.rainonleafs, false, 80));
        itemList.add(new Item("Storm", "mua_bao", R.drawable.ic_storm, R.drawable.storm, false, 80));
        itemList.add(new Item("Wind Leafs", "tieng_gio_trong_rung", R.drawable.ic_windleaf, R.drawable.windleaf, false, 80));
        itemList.add(new Item("Rain on Window", "mua_ben_cua_so", R.drawable.ic_rainonwindown, R.drawable.rainwindown, false, 80));
        itemList.add(new Item("Wind", "tieng_gio", R.drawable.ic_wind, R.drawable.wind, false, 100));
        itemList.add(new Item("Light Rain", "mua_nho", R.drawable.ic_lightrain, R.drawable.ic_lightrain, false, 80));
        itemList.add(new Item("Rainstorm", "rain_ocean", R.drawable.ic_rainstorm, R.drawable.rainstorm, false, 80));
        itemList.add(new Item("Night", "night", R.drawable.ic_night, R.drawable.night, false, 80));
        itemList.add(new Item("Waves", "tieng_song", R.drawable.ic_waves, R.drawable.wave, false, 80));
        itemList.add(new Item("Snow", "tuyet", R.drawable.ic_snow, R.drawable.snow, false, 80));
        itemList.add(new Item("Heavy Rain", "mua_nang_hat", R.drawable.ic_heavyrain, R.drawable.heavyrainnn, false, 80));
        itemList.add(new Item("River", "tieng_nuoc_chay", R.drawable.ic_river, R.drawable.river, false, 80));
        itemList.add(new Item("Forest", "forest_forest", R.drawable.ic_forest, R.drawable.forest, false, 80));
        itemList.add(new Item("Cave", "tieng_giot_nuoc", R.drawable.ic_cave, R.drawable.cave, false, 80));
        itemList.add(new Item("Fire", "tieng_lua", R.drawable.ic_fire, R.drawable.fire, false, 80));
        itemList.add(new Item("Train", "tau_hoa", R.drawable.ic_train, R.drawable.train, false, 80));
        itemList.add(new Item("Flight", "tieng_may_bay", R.drawable.ic_flight, R.drawable.train, false, 80));
        itemList.add(new Item("Driving", "tieng_trong_xe_oto", R.drawable.ic_driving, R.drawable.driving, false, 80));
        itemList.add(new Item("Urban Rain", "tieng_mua_trong_thanh_pho_2", R.drawable.ic_urtrain, R.drawable.urbantrain, false, 80));
        itemList.add(new Item("White Noise", "tieng_white_noise", R.drawable.ic_whitenoise, R.drawable.whitenoise, false, 80));
        itemList.add(new Item("Brahms Lullaby", "nhac_tre_em", R.drawable.ic_brahm, R.drawable.brahm, false, 80));
        itemList.add(new Item("Clock", "tieng_kim_dong_ho", R.drawable.ic_clockkk, R.drawable.clocka, false, 80));
        itemList.add(new Item("Keyboard", "tieng_ban_phim", R.drawable.ic_keyboard, R.drawable.keyboard, false, 100));
        itemList.add(new Item("Cafe", "tieng_pha_cafe", R.drawable.ic_cafe, R.drawable.cafe, false, 80));
        itemList.add(new Item("Flight", "tieng_sao", R.drawable.ic_flight, R.drawable.fly, false, 80));
        itemList.add(new Item("Wind ", "tieng_gio", R.drawable.ic_wind, R.drawable.wind, false, 80));
        itemList.add(new Item("Yoga Music", "spa", R.drawable.ic_yogamusic, R.drawable.yoga, false, 80));
        itemList.add(new Item("Tide", "tieng_song_bien", R.drawable.ic_tide, R.drawable.tide, false, 80));
        itemList.add(new Item("Zen", "stones", R.drawable.ic_zen, R.drawable.zen, false, 80));
        itemList.add(new Item("Meditation", "meditation", R.drawable.ic_meditation, R.drawable.medition, false, 80));
        itemList.add(new Item("Focus", "tieng_guitar", R.drawable.ic_focus, R.drawable.focus, false, 80));
        itemList.add(new Item("Dream", "dream", R.drawable.ic_dream, R.drawable.dream, false, 80));
        itemList.add(new Item("Dryer", "may_giat", R.drawable.ic_dryer, R.drawable.dryer, false, 80));
        itemList.add(new Item("Crowd", "tieng_dam_dong", R.drawable.ic_crowd, R.drawable.crowd, false, 80));
        itemList.add(new Item("Rain on Car Window", "tieng_mua_ben_cua_oto", R.drawable.ic_rainoncarwindown, R.drawable.rainoncarwindow, false, 80));
        itemList.add(new Item("Rain in City", "tieng_mua_trong_thanh_pho_2", R.drawable.ic_rainincity, R.drawable.rainincity, false, 80));
        itemList.add(new Item("Rain on Car Roof", "tieng_mua_tren_mai_oto", R.drawable.ic_rainoncarroof, R.drawable.rainoncarroof, false, 80));
        itemList.add(new Item("Bell", "tieng_chuong", R.drawable.ic_bell, R.drawable.bell, false, 80));
        itemList.add(new Item("Bird", "tieng_chim", R.drawable.ic_bird, R.drawable.bird, false, 80));
        itemList.add(new Item("Frog", "tieng_ech", R.drawable.ic_frog, R.drawable.frog, false, 80));
        itemList.add(new Item("Owl", "tieng_cu_dem", R.drawable.ic_owl, R.drawable.owl, false, 80));
        itemList.add(new Item("Cricket", "tieng_de_men", R.drawable.ic_criket, R.drawable.criket, false, 80));
        itemList.add(new Item("Parrot", "parrot", R.drawable.ic_parot, R.drawable.parot, false, 80));
        itemList.add(new Item("Cat", "tieng_meo_ngu", R.drawable.ic_cat, R.drawable.cat, false, 80));
        itemList.add(new Item("Deep Sea", "tieng_day_bien", R.drawable.ic_deepsea, R.drawable.deepsea, false, 80));
        itemList.add(new Item("Pink Noise", "tieng_nhac_hong", R.drawable.ic_noise, R.drawable.whitenoise, false, 80));
        itemList.add(new Item("Brown Noise", "tieng_nhac_nau", R.drawable.ic_noise, R.drawable.whitenoise, false, 80));

        if (dotsIndicator == null) {
            Log.e("EditDialogFragment", "DotsIndicator is null");
        }
        restoreSelectedItems();

        // Tạo các trang
        List<List<Item>> pages = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i += 9) {
            int end = Math.min(i + 9, itemList.size());
            pages.add(itemList.subList(i, end));
        }

        pageAdapter = new EditSoundPageAdapter(pages, this::playSound);
        viewPager2.setAdapter(pageAdapter);
        dotsIndicator.setViewPager2(viewPager2);

        return view;
    }

    // Phương thức để phát âm thanh
    private void playSound(Item item) {
        Log.d("PlaySound", "Playing sound: " + item.getName());
        soundManager.playSound(item.getFileName()); // Phát âm thanh
    }

    private void restoreSelectedItems() {
        for (Item item : itemList) {
            item.setSelected(sharedPreferences.getBoolean(item.getName(), false));
        }
    }

    private void saveSelectedItems() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        for (Item item : itemList) {
            editor.putBoolean(item.getName(), item.isSelected());
        }
        editor.apply();
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);

        saveSelectedItems();
    }
}
