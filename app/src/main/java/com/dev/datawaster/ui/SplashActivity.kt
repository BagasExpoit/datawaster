package com.dev.datawaster.ui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.dev.datawaster.R
import com.dev.datawaster.util.ThemePrefs

/**
 * Splash screen yang tampil saat aplikasi DataWaster dibuka.
 * Menerapkan tema tersimpan lebih dulu, lalu (opsional) menjalankan
 * animasi fade + scale pada logo sebelum masuk ke MainActivity.
 */
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // Terapkan tema pengguna sebelum splash system API digambar
        ThemePrefs.applyTheme(ThemePrefs.getThemeMode(this))
        installSplashScreen()

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val animasiAktif = ThemePrefs.isSplashAnimationEnabled(this)
        val delayMillis: Long

        if (animasiAktif) {
            val logo = findViewById<android.widget.ImageView>(R.id.imgLogo)
            val animFadeScale = AnimationUtils.loadAnimation(this, R.anim.fade_scale_in)
            logo.startAnimation(animFadeScale)
            delayMillis = 1200L
        } else {
            delayMillis = 300L
        }

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            overridePendingTransition(R.anim.fade_scale_in, R.anim.fade_out)
            finish()
        }, delayMillis)
    }
}
