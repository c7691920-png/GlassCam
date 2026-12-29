# Pengujian

## Tes otomatis

**Tes unit (Gradle):** `./gradlew testDebugUnitTest`. Mencakup logika murni semua modul: waktu dan keyframe, kurva Bezier, path vektor, operasi timeline (tambah, pindah, pangkas, pisah, gandakan, transform, bentuk, teks, mask, efek, audio), riwayat urungkan, validator dan kodek berkas proyek, arsip `.vex`, model efek dan penjadwal lintasan, pencampur audio, konversi PCM, bentuk gelombang, pemilih frame ekspor, rencana ekspor dan proxy, statistik performa.

Yang paling berharga di antaranya:
- `FuzzTest` (timeline): ratusan operasi acak dengan nilai ekstrem (NaN, tak hingga, sangat besar, negatif); setelah setiap operasi dokumen harus tetap sah dan selamat dari siklus simpan-baca. Uji ini menemukan dua bug nyata (lihat CHANGELOG 0.16.0-beta).
- `HistoryFuzzTest`, `FramePickerFuzzTest`, `AudioFuzzTest`: uji properti acak terhadap model acuan (urungkan/ulangi, pemilihan frame ekspor, pencampuran dan konversi audio yang tidak bergantung pada cara data dipecah).
- `RegressionTest`: mengunci bug yang pernah ditemukan.

**Tes efek pada GPU (alat pengembang):** `KOTLINC=/path/kotlinc ./tools/gltest/run.sh` (lihat `tools/gltest/README.md`). Menjalankan shader efek sungguhan di Mesa llvmpipe dan memeriksa nilai piksel: 117 skenario (tiap efek pada nilai bawaan dan ekstrem, kekekalan massa blur, simetri, arah bayangan, penembusan warna kunci, rantai efek sama dengan menjalankannya satu-satu, dan lainnya).

Yang TIDAK tercakup tes otomatis: semua yang bergantung pada Android (decoder/encoder MediaCodec, EGL, `AudioTrack`, Compose, penyimpanan). Itu hanya bisa diuji di perangkat: lihat daftar di bawah.

## Daftar uji manual di perangkat

Catat versi aplikasi (pojok Pengaturan atau `gradle.properties`) dan perangkat (merek, model, versi Android) bersama hasilnya.

**Proyek:** buat proyek baru (beberapa rasio), ganti nama, gandakan, hapus, tutup lalu buka lagi (semua isi kembali), bagikan `.vex` lalu impor.
**Media:** impor video, gambar, dan audio; impor beberapa berkas sekaligus; berkas rusak atau format tak didukung harus memberi pesan jelas; hapus media yang dipakai layer.
**Timeline:** tambah layer, geser, pangkas awal/akhir, pisah di playhead (juga pada bentuk dan teks), gandakan, hapus, ubah urutan, urungkan dan ulangi setelah tiap langkah; zoom timeline; gulir pada proyek dengan banyak layer.
**Keyframe:** beri keyframe posisi, skala, rotasi, opasitas; ganti jenis interpolasi; kurva Bezier; lompat antar keyframe; geser layer dan pastikan keyframe ikut.
**Bentuk dan pen tool:** gambar persegi, elips, bintang, path bebas (sudut dan kurva), sunting titik dan pegangan, sisipkan titik, tutup path, warna isi dan garis tepi.
**Teks:** ketik beberapa baris (huruf latin, emoji), ganti font, tebal/miring, rata, spasi, bungkus teks, warna, garis tepi; urungkan setelah mengetik.
**Mask:** mask persegi/elips/path pada video, gambar, bentuk, teks; mode Tambah/Kurangi/Irisan; balik, feather, perluasan; geser dan putar layer (mask ikut); urutan mask.
**Efek:** tiap efek (Gaussian Blur, Glow, Bayangan, Chroma Key, Mosaik, Grain, Pisah RGB, warna) pada video, gambar, teks; tumpuk beberapa efek; keyframe parameter; efek bersama mask; blur radius besar tidak berundak.
**Audio:** video bersuara, berkas audio, dua suara bersamaan, volume dan keyframe volume, bisukan, fade; bentuk gelombang di timeline; pisah dan pindah layer audio. Periksa sinkron suara dan gambar pada beberapa titik pemutaran, juga setelah lompat ke tengah.
**Ekspor:** proyek pendek dengan video, teks, efek, mask, dan musik pada 480p, 720p, 1080p; fps berbeda dari sumber; bandingkan hasil dengan preview (warna, posisi, efek, sinkron suara); batalkan di tengah (tidak boleh ada berkas kosong); ukuran yang tak didukung encoder harus dinonaktifkan; putar hasil di pemutar bawaan dan bagikan.
**Proxy dan performa:** video 4K mendapat proxy otomatis; preview lebih lancar sesudahnya; ekspor tetap memakai video asli (periksa ketajaman hasil); catat angka dari info performa dan kecepatan ekspor.
**Ketahanan:** putar layar, pindah ke aplikasi lain lalu kembali (saat memutar dan saat mengedit), kunci layar, memori hampir penuh, banyak gambar besar, banyak layer video bersamaan.

## Melaporkan bug

Sertakan: versi aplikasi, perangkat dan versi Android, langkah yang membuat bug muncul, apa yang diharapkan dan yang terjadi, rekaman layar bila bisa, dan (untuk crash) teks logcat dari saat itu. Untuk masalah performa sertakan angka dari info performa.

## Batasan yang diketahui

- Ekspor berhenti bila aplikasi lama di latar belakang (belum memakai layanan latar depan).
- Hanya H.264; tidak ada HEVC.
- Tekstur kerja efek dibatasi 2048 px, jadi efek pada keluaran 4K sedikit lebih lembut.
- Tidak ada limiter audio; jumlah suara yang melebihi batas dipotong keras.
- Keyframe pada mask belum ada.
- Preview berpindah ke proxy saat proxy selesai dibuat dan pemutaran berhenti sebentar.
