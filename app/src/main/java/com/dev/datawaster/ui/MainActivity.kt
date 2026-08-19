package com.dev.datawaster.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.dev.datawaster.R

/**
 * Menu utama aplikasi: navigasi ke Pengaturan dan Kontak Pengembang.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnPengaturan).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        findViewById<Button>(R.id.btnKontak).setOnClickListener {
            startActivity(Intent(this, DeveloperContactActivity::class.java))
        }
    }
}
