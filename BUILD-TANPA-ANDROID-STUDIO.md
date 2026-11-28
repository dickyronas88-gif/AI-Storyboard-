# Build APK tanpa Android Studio (GitHub Actions)

1. Buat repository baru di https://github.com/new.
2. Ekstrak folder proyek `StoryboardAI` dari ZIP ini.
3. Upload seluruh ISI folder `StoryboardAI` ke root repository GitHub (termasuk folder tersembunyi `.github`). Jangan upload folder pembungkusnya.
4. Buka tab Actions pada repository. Jika diminta, aktifkan GitHub Actions.
5. Pilih workflow `Build APK`, lalu klik `Run workflow`.
6. Tunggu hingga job selesai dengan status hijau.
7. Buka hasil run, gulir ke bagian Artifacts, lalu unduh `StoryboardAI-debug-apk`.
8. Ekstrak file ZIP artifact; di dalamnya ada `app-debug.apk`. Buka APK di HP Android dan izinkan instalasi dari sumber tersebut jika diminta.

Build pertama bisa memerlukan beberapa menit. File APK debug cocok untuk instalasi dan pengujian pribadi, belum merupakan APK release bertanda tangan untuk distribusi resmi.
