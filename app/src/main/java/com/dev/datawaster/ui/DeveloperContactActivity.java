package com.dev.datawaster.ui;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.dev.datawaster.R;

/**
 * Halaman kontak pengembang aplikasi DataWaster.
 * Menampilkan info pengembang, tombol email, dan ikon sosial media
 * (GitHub, Facebook, Telegram, Instagram) untuk maintainer.
 */
public class DeveloperContactActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_developer_contact);

        Button btnKirimPesan = findViewById(R.id.btnKirimPesan);
        btnKirimPesan.setOnClickListener(v -> {
            String email = getString(R.string.email_pengembang);
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:" + email));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Pesan untuk Pengembang DataWaster");
            startActivity(Intent.createChooser(intent, getString(R.string.kirim_pesan)));
        });

        ImageButton btnGithub = findViewById(R.id.btnGithub);
        ImageButton btnFacebook = findViewById(R.id.btnFacebook);
        ImageButton btnTelegram = findViewById(R.id.btnTelegram);
        ImageButton btnInstagram = findViewById(R.id.btnInstagram);

        btnGithub.setOnClickListener(v -> bukaTautan(getString(R.string.url_github)));
        btnFacebook.setOnClickListener(v -> bukaTautan(getString(R.string.url_facebook)));
        btnTelegram.setOnClickListener(v -> bukaTautan(getString(R.string.url_telegram)));
        btnInstagram.setOnClickListener(v -> bukaTautan(getString(R.string.url_instagram)));
    }

    private void bukaTautan(String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "Tidak dapat membuka tautan", Toast.LENGTH_SHORT).show();
        }
    }
}
