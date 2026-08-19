# DataWaster

Aplikasi Android "DataWaster" — dibangun dengan Kotlin & Java.

## Fitur
- Splash screen dengan animasi saat aplikasi dibuka (dapat dimatikan di Pengaturan)
- Menu Pengaturan: pilih tema Terang / Gelap / Ikuti Sistem, toggle animasi pembuka
- Desain antarmuka dengan palet warna **Cream, Walet, Gold**
- Halaman Kontak Pengembang (email & GitHub)
- Deploy otomatis: setiap tag `vX.Y.Z` yang di-push akan memicu GitHub Actions
  untuk build APK dan membuat GitHub Release dengan APK sebagai output.

## Struktur
- `ui/SplashActivity.kt` — splash + animasi (Kotlin)
- `ui/MainActivity.kt` — menu utama (Kotlin)
- `ui/SettingsActivity.java` — pengaturan tema & animasi (Java)
- `ui/DeveloperContactActivity.java` — kontak pengembang (Java)
- `util/ThemePrefs.kt` — penyimpanan preferensi tema (Kotlin)

## Cara membangun
```
./gradlew assembleDebug
```

## Cara rilis
```
git tag v1.0.0
git push origin v1.0.0
```
GitHub Actions akan otomatis build & mempublikasikan APK ke tab Releases.
