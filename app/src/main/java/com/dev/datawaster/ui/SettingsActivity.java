package com.dev.datawaster.ui;

import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

import com.dev.datawaster.R;
import com.dev.datawaster.util.ThemePrefs;

/**
 * Halaman menu pengaturan aplikasi DataWaster.
 * Berisi tombol pilihan tema (terang / gelap / ikuti sistem)
 * dan sakelar untuk mengaktifkan/menonaktifkan animasi pembuka aplikasi.
 */
public class SettingsActivity extends AppCompatActivity {

    private RadioGroup radioGroupTema;
    private Switch switchAnimasi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        radioGroupTema = findViewById(R.id.radioGroupTema);
        switchAnimasi = findViewById(R.id.switchAnimasi);

        muatPengaturanTersimpan();

        radioGroupTema.setOnCheckedChangeListener((group, checkedId) -> {
            int mode;
            if (checkedId == R.id.radioTerang) {
                mode = ThemePrefs.MODE_LIGHT;
            } else if (checkedId == R.id.radioGelap) {
                mode = ThemePrefs.MODE_DARK;
            } else {
                mode = ThemePrefs.MODE_SYSTEM;
            }
            ThemePrefs.setThemeMode(this, mode);
            recreate();
        });

        switchAnimasi.setOnCheckedChangeListener((buttonView, isChecked) ->
                ThemePrefs.setSplashAnimationEnabled(this, isChecked)
        );
    }

    private void muatPengaturanTersimpan() {
        int mode = ThemePrefs.getThemeMode(this);
        if (mode == ThemePrefs.MODE_LIGHT) {
            radioGroupTema.check(R.id.radioTerang);
        } else if (mode == ThemePrefs.MODE_DARK) {
            radioGroupTema.check(R.id.radioGelap);
        } else {
            radioGroupTema.check(R.id.radioSistem);
        }

        switchAnimasi.setChecked(ThemePrefs.isSplashAnimationEnabled(this));
    }
}
