# GlassCam 5.2

## Membuat keystore (sekali saja)
    keytool -genkeypair -v -keystore glasscam.jks -alias glasscam -keyalg RSA -keysize 2048 -validity 10000
    base64 -w0 glasscam.jks > glasscam.base64.txt
Windows PowerShell: `[Convert]::ToBase64String([IO.File]::ReadAllBytes("$PWD\glasscam.jks")) > glasscam.base64.txt`

Di GitHub: Settings > Secrets and variables > Actions, buat `KEYSTORE_BASE64` (isi file txt),
`KEYSTORE_PASSWORD`, `KEY_ALIAS` (glasscam), `KEY_PASSWORD` (sama dengan password keystore).

**Cadangan:** simpan `glasscam.jks` dan password di dua tempat (misalnya flashdisk dan pengelola password).
Kalau hilang, APK baru tidak bisa memperbarui aplikasi yang sudah terpasang. Jangan commit keystore.

## Build
Push ke branch `main` (atau Actions > Build APK > Run workflow). APK muncul di Releases, tag v5.2.
Versi debug lama harus dihapus dulu sebelum memasang versi release.

## Fungsi file (di app/src/main/java/com/glasscam/app)
- MainActivity: pintu masuk dan izin
- camera/CameraController: rasio, 4K
- camera/PhotoCapture, VideoRecorder: ambil foto dan rekam video
- camera/ProControls: ISO, shutter, fokus, white balance (Camera2)
- camera/DeviceCapabilities: preset zoom sesuai kamera
- data/SettingsStore: pengaturan tersimpan. data/MediaSaver: simpan ke Galeri
- ui/CameraScreen: layar utama. ProPanel, SettingsScreen: panel
- ui/ZoomDial, ModeSelector, Theme: tombol dan efek kaca (dipisah agar mudah diubah)
- res/: ikon, warna, tema, nama aplikasi

- effects/Filters: filter warna. effects/PhotoProcessor: salinan berfilter dan watermark

- gallery/MediaRepository: membaca foto dan video. gallery/GalleryScreen: grid per hari, info, bagikan, hapus
- editor/PhotoEditor: cahaya, kontras, saturasi, filter, putar; simpan sebagai salinan

## Belum dibuat
Mode Cinematic, Portrait, Slo-Mo, Time-Lapse, semua efek cinematic, Night, HDR, burst, level,
1:1 dan Full, pilihan fps dan mikrofon, histogram, focus peaking, kunci AE/AF, stabilisasi,
horizon lock, Live Photo, album, zoom di galeri, crop, editor video, bahasa Inggris, landscape, geser ganti mode.
OpenGL dan Media3 belum dipakai.
Belum pernah di-build atau dites di HP.
