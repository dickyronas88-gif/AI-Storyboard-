# Storyboard AI – Shopee Video (Android)

Aplikasi Android native sederhana untuk menyusun prompt storyboard iklan produk berbahasa Indonesia.

## Fitur
- Input nama produk, keunggulan, target pembeli, dan promo.
- Memilih foto produk dari galeri sebagai referensi.
- Menyusun prompt storyboard 10 detik dalam 4 adegan (0–2, 2–4, 4–7, 7–10 detik).
- Arahan visual, gerakan kamera, voice-over, teks layar, transisi, dan CTA.
- Salin dan bagikan prompt.

## Cara membangun APK
1. Ekstrak folder proyek ini.
2. Buka Android Studio versi terbaru.
3. Pilih **Open** lalu pilih folder `StoryboardAI`.
4. Tunggu Gradle Sync dan unduh Android SDK Platform 35 jika diminta.
5. Pilih **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. APK debug akan berada di `app/build/outputs/apk/debug/app-debug.apk`.

## Catatan penting
Aplikasi ini membuat prompt teks secara otomatis. Pembuatan gambar storyboard sesungguhnya memerlukan layanan AI pembuat gambar eksternal. Setelah prompt dibuat, salin prompt dan lampirkan foto produk ke layanan AI gambar pilihan Anda. Aplikasi tidak mengirim foto ke server mana pun.

## Persyaratan teknis
- Android Studio
- JDK 17
- Android SDK Platform 35
- Minimum Android 6.0 (API 23)
