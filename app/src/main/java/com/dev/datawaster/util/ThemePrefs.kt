package com.dev.datawaster.util

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

/**
 * Utilitas untuk menyimpan & menerapkan preferensi tema (cream/walet/gold - light,
 * atau dark) dan preferensi animasi splash screen.
 */
object ThemePrefs {

    private const val PREF_NAME = "datawaster_prefs"
    private const val KEY_THEME_MODE = "theme_mode" // 0=terang, 1=gelap, 2=sistem
    private const val KEY_SPLASH_ANIM = "splash_anim_enabled"

    const val MODE_LIGHT = 0
    const val MODE_DARK = 1
    const val MODE_SYSTEM = 2

    fun getThemeMode(context: Context): Int {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getInt(KEY_THEME_MODE, MODE_SYSTEM)
    }

    fun setThemeMode(context: Context, mode: Int) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putInt(KEY_THEME_MODE, mode).apply()
        applyTheme(mode)
    }

    fun applyTheme(mode: Int) {
        val nightMode = when (mode) {
            MODE_LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
            MODE_DARK -> AppCompatDelegate.MODE_NIGHT_YES
            else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        }
        AppCompatDelegate.setDefaultNightMode(nightMode)
    }

    fun isSplashAnimationEnabled(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_SPLASH_ANIM, true)
    }

    fun setSplashAnimationEnabled(context: Context, enabled: Boolean) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_SPLASH_ANIM, enabled).apply()
    }
}
