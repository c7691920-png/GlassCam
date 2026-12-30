# Changelog

## 0.17.0-beta
Persiapan rilis APK.
- Laporan crash lokal: bila aplikasi berhenti karena galat, saat dibuka lagi muncul dialog dengan laporan (versi, perangkat, versi Android, jejak galat) yang bisa dibagikan atau dihapus. Tidak ada yang dikirim otomatis; aplikasi tidak punya izin internet.
- Versi aplikasi ditampilkan di dialog Performa, untuk disertakan dalam laporan bug.
- `scripts/release-check.py`: pemeriksaan pra-rilis (versi selaras di semua berkas, tag cocok dengan versi, tidak ada berkas rahasia terlacak, manifest, modul dan wrapper Gradle, cakupan aturan R8). Dijalankan CI dan alur rilis.
- Alur rilis gagal dengan pesan jelas bila secret keystore belum diatur.
- `docs/RELEASE.md`: daftar periksa rilis, termasuk hal yang hanya bisa diuji pada build rilis (R8) dan cara membaca laporan crash dengan `mapping.txt`.

## 0.16.0-beta
Tahap pengujian dan perbaikan bug. Perbaikan:
- **Memisah layer bentuk atau teks menghasilkan proyek yang tidak bisa dibuka lagi.** Potongan kedua mendapat titik masuk bukan nol padahal layer tanpa media wajib bertitik masuk nol, sehingga berkas yang disimpan ditolak validator saat dibuka. Kini titik masuknya tetap nol. Layer video dan audio tidak berubah.
- **Nilai NaN atau tak hingga bisa masuk ke dokumen dan membuat penyimpanan gagal.** Contoh: hasil pembagian nol di matematika gestur pada keyframe transform, kurva Bezier, lebar garis tepi bentuk, atau koordinat titik path. Semua pengubah itu (`AnimatedFloat.withValueAt`, `withBezierAt`, `withKeyMoved`, `ShapeOps.setStroke`, `PathOps.addCorner/addPulled/moveNode/moveHandle/insertOnSegment/translate`) kini mengabaikan nilai yang tidak sah. `MaskOps.create` mengganti bingkai yang tidak sah dengan nilai aman.
- Memangkas layer tanpa media tidak lagi mempercayai durasi media yang dikirim pemanggil.
- Berkas proyek disimpan ringkas (tanpa spasi dan baris baru): pada proyek ekstrem 500 layer dengan 120 keyframe masing-masing ukurannya turun dari 22,8 MB ke 6,5 MB, sehingga penyimpanan otomatis menulis sekitar sepertiganya. Berkas lama (rapi) tetap terbaca persis sama.
- Komentar dan tes konversi audio dikoreksi: bagian ujung yang dibuang saat mengubah laju sampel kurang dari satu frame sumber (bukan satu frame keluaran).

Pengujian:
- Tes serialisasi JSON (siklus simpan-baca proyek, kompatibilitas berkas lama) kini bisa dijalankan dengan serializer asli dan semuanya lulus; sebelumnya tidak pernah dijalankan.
- Uji acak (fuzz) operasi timeline: 120 seed x 150 langkah dan 5 seed x 600 langkah, dokumen harus sah dan selamat dari siklus simpan-baca setelah tiap langkah. Uji acak riwayat urungkan, pemilih frame ekspor, pencampur dan konverter audio.
- Uji GPU efek: 117 skenario, termasuk sapuan semua efek pada nilai bawaan dan ekstrem di gambar acak.
- Total 403 tes unit. Daftar uji manual di perangkat dan cara melaporkan bug ada di `docs/TESTING.md`.

## 0.15.0-beta
- Proxy video: video beresolusi tinggi (sisi pendek 1440 px ke atas, mis. 4K) dibuatkan otomatis salinan kecil (sisi pendek 540 px, keyframe tiap 0,25 detik, tanpa audio) di latar belakang, supaya preview dan geser playhead lancar. Preview berpindah ke proxy saat siap; ekspor selalu memakai video asli. Video lain bisa dibuatkan proxy lewat tombol "Buat proxy" di daftar media (dengan kemajuan dan pembatalan). Proxy disimpan di cache dan dibuat ulang bila dihapus sistem.
- Tombol Performa di bilah atas: matikan atau hidupkan proxy, dan tampilkan info performa di pojok preview (FPS, waktu CPU menggambar per frame rata-rata dan maksimum, jumlah decoder terbuka, jumlah layer yang memakai proxy).
- Dialog hasil ekspor menampilkan lama ekspor dan kecepatannya terhadap waktu-nyata (mis. 1,4x), untuk menilai performa ekspor di perangkatmu.
- Timeline untuk proyek besar: mencari indeks layer tidak lagi membandingkan seluruh isi layer (sebelumnya O(n^2)), dan batang layer di luar jendela gulir tidak dikomposisi (jendela dikuantisasi supaya menggulir tidak mengomposisi ulang tiap piksel; layer terpilih selalu dikomposisi).
- Anggaran memori gambar: makin banyak gambar di proyek makin kecil sisi terpanjang yang dimuat (maks 2560, min 768, total sekitar 48 juta piksel); ekspor memakai anggaran lebih longgar (96 juta piksel).
- Ekspor dan pembuatan proxy tidak berjalan bersamaan (proxy menunggu ekspor selesai).
- Format proyek tetap v9.
- Batasan: preview berhenti sebentar saat proxy selesai dan preview berpindah ke proxy; proxy belum dibuat untuk video HEVC kecil secara otomatis (hanya menurut resolusi); angka performa nyata dari perangkat dibutuhkan untuk optimasi lanjutan.

## 0.14.0-beta
- Ekspor video MP4 (H.264 + AAC): tombol Ekspor di bilah atas editor. Pilihan ukuran (sesuai proyek, 2160p/1440p/1080p/720p/480p yang tidak melebihi kanvas), kecepatan bingkai (24, 30, 60, dan fps proyek), kualitas (Rendah, Sedang, Tinggi), dan sertakan audio. Menampilkan durasi dan perkiraan ukuran berkas; pilihan yang tidak didukung encoder perangkat dinonaktifkan.
- Hasil ekspor memakai jalur gambar yang sama dengan preview (transform, mask, efek, teks, bentuk) pada resolusi keluaran, sehingga yang terlihat di preview sama dengan hasil. Parameter efek dalam satuan kanvas (radius blur, geser bayangan) ikut menyesuaikan resolusi keluaran.
- Video sumber didekode berurutan dan frame-akurat (bukan waktu-nyata): frame sumber yang tepat dipilih untuk tiap frame keluaran, termasuk saat fps sumber dan keluaran berbeda atau layer dimulai di tengah klip.
- Audio dicampur dari seluruh timeline dengan pencampur yang sama dengan preview, dienkode AAC 128 kbps, dan disisipkan selang-seling dengan video di dalam berkas.
- Kemajuan dengan perkiraan sisa waktu dan tombol Batal; layar tetap menyala selama ekspor. Lokasi simpan dipilih lewat pemilih berkas sistem (tanpa izin penyimpanan); setelah selesai tersedia Buka dan Bagikan. Berkas kosong dihapus bila ekspor dibatalkan atau gagal. Peringatan non-fatal (mis. video yang tak bisa didekode dilewati) ditampilkan di akhir.
- Penggambar GL dipisah dari GLSurfaceView (`GlCompositor`) sehingga preview dan ekspor memakai kode yang sama; perilaku preview tidak berubah.
- Batasan: ekspor berhenti bila aplikasi dipindah ke latar belakang cukup lama (belum memakai layanan latar depan); hanya H.264 (belum HEVC); tekstur kerja efek dibatasi 2048 px sehingga efek pada keluaran 4K sedikit lebih lembut; tidak ada limiter audio.

## 0.13.0-beta
- Audio: video yang punya trek audio kini bersuara di preview, dan berkas audio (mp3, m4a, aac, wav, ogg, opus, flac) bisa diimpor lalu ditambahkan ke timeline sebagai layer audio. Beberapa suara diputar bersamaan dan dicampur.
- Panel Audio: volume 0 sampai 200% (bisa dianimasikan dengan keyframe di playhead), bisukan, fade masuk dan fade keluar. Perubahan volume terdengar langsung saat slider digeser.
- Bentuk gelombang tampil di dalam batang layer di timeline; layer yang dibisukan tampak redup. Keyframe volume tampil sebagai berlian seperti keyframe transform.
- Pisah layer memisahkan fade: fade masuk tetap di potongan awal, fade keluar di potongan akhir. Memindahkan layer menggeser keyframe volumenya.
- Layer berkas audio murni tidak punya gambar: ikut menentukan durasi proyek, tetapi panel transform, mask, efek, dan bingkai preview tidak berlaku untuknya.
- Audio didekode sekali ke cache (PCM 48 kHz stereo) saat media diimpor atau proyek dibuka; format audio apa pun (mono/stereo/lebih, laju sampel apa pun) diubah ke format itu. Cache boleh dihapus sistem dan akan didekode ulang.
- Preview mengikuti jam pemutar: posisi yang benar-benar terdengar dibandingkan dengan jam pemutar tiap setengah detik, selisih lebih dari 30 ms dikoreksi.
- Format proyek v9. Proyek v1-v8 tetap terbaca; v9 tidak bisa dibuka aplikasi versi lama.
- Batasan: belum ada normalisasi atau limiter (jumlah suara yang melebihi batas dipotong keras), belum ada efek audio, dan belum ada pratinjau suara saat playhead digeser tanpa memutar. Ekspor MP4 dengan audio dikerjakan di Tahap 14 memakai pencampur yang sama.

## 0.12.0-beta
- Efek baru: Gaussian Blur, Glow (ambang, radius, intensitas, warna), Bayangan (geser, blur, opasitas, warna), Chroma Key (warna kunci, kemiripan, kehalusan tepi, penekanan tumpahan warna), Mosaik, Grain (butiran film yang berganti 24 kali per detik), dan Pisah RGB. Total 11 efek, dikelompokkan per kategori di panel.
- Engine efek diperluas: lintasan beresolusi rendah (blur besar turun resolusi, diblur, lalu naik lagi sehingga tidak berundak), lintasan yang membaca gambar asli efek (dipakai Glow dan Bayangan), dan lintasan yang dipilih menurut nilai parameter (blur memilih tingkat resolusi menurut radius; blur 0 melewati efek sepenuhnya).
- Chroma Key membandingkan kroma yang sudah dinormalkan terhadap kecerahan, jadi hijau gelap dan hijau terang sama-sama tertembus sementara warna kulit dan kuning tidak.
- Pengujian efek pada GPU software (Mesa llvmpipe, OpenGL ES 3.2): 40 skenario memeriksa nilai piksel hasil tiap efek (kekekalan massa blur, simetri, tidak berundak, arah bayangan, penembusan warna kunci, glow hanya dari area terang, rantai beberapa efek sama persis dengan menjalankannya satu-satu, dan lainnya). Lihat `tools/gltest`.
- Efek Tahap 11 tetap sama (id tidak berubah), jadi proyek lama tetap terbaca. Format proyek tetap v8.
- Batasan: kualitas blur preview mengikuti ukuran preview; arah geser Bayangan mengikuti ruang lokal layer (ikut berputar bersama layer); Grain bergantung waktu sehingga layer ber-Grain digambar ulang tiap frame saat diputar.

## 0.11.0-beta
- Engine efek: tiap layer (video, gambar, bentuk, teks) punya daftar efek, sampai 8, diterapkan berurutan dari atas ke bawah. Urutan render: sumber, mask, efek, lalu transform dan opasitas.
- Parameter efek bisa dianimasikan dengan keyframe di playhead (tombol berlian, sebelumnya/berikutnya, jenis interpolasi), sama seperti properti transform. Warna efek statis.
- Panel Efek: tambah, urutan naik/turun, aktif/mati, reset, hapus. Memindahkan layer di timeline ikut menggeser keyframe efeknya.
- Efek bawaan untuk menguji engine: Kecerahan dan kontras, Rona dan saturasi, Negatif, dan Blur cepat (dua lintasan dengan ruang tambahan di sekeliling layer). Efek unggulan (Gaussian Blur, Glow, Chroma Key, dan lainnya) menyusul di Tahap 12.
- Efek yang melebar keluar tepi layer (blur) tidak terpotong: layer dirender ke tekstur kerja dengan ruang tambahan sesuai kebutuhan efek.
- Format proyek v8. Proyek v1-v7 tetap terbaca; v8 tidak bisa dibuka aplikasi versi lama. Efek bertipe tidak dikenal (dari versi baru) disimpan apa adanya dan dilewati saat render.
- Efek yang gagal dikompilasi di perangkat tertentu dilewati dengan pesan; layer tetap tampil tanpa efek itu.
- Batasan: tekstur kerja efek mengikuti ukuran preview (maks 2048 px), jadi layer yang diperbesar jauh dengan efek tampak lembut di preview; ekspor (Tahap 14) merender pada resolusi keluaran. Blur cepat kasar pada radius besar.

## 0.10.0-beta
- Mask untuk semua jenis layer (video, gambar, bentuk, teks): persegi, elips, atau path gambar tangan dengan pen tool. Sampai 8 mask per layer, diproses berurutan dari atas ke bawah.
- Mode: Tambah, Kurangi, Irisan. Opsi per mask: balik area, feather (tepi lembut), opasitas, perluasan (positif/negatif), aktif/mati, urutan, duplikat, hapus.
- Mask mengikuti posisi, skala, rotasi, dan anchor layer, sehingga ikut bergerak saat layer dianimasikan. Garis tepi mask tampil putus-putus di preview (yang terpilih lebih tebal).
- Mask pertama yang bukan Tambah membuat layer terlihat penuh lebih dulu: satu mask Kurangi = "layer kecuali area ini". Mask dengan kurang dari 3 titik (sedang digambar) belum berlaku.
- Format proyek v7 (mask). Proyek v1-v6 tetap terbaca; proyek v7 tidak bisa dibuka aplikasi versi lama.
- Belum ada: keyframe pada mask (path morph, feather, opasitas), mask dari layer lain (track matte), mask per-bentuk-teks. Nilai mask statis sepanjang layer.
- Mask dirasterisasi hingga 2x piksel kanvas (maks 1536 px); ekspor (Tahap 14) akan merasterisasi ulang pada resolusi keluaran. Menyeret titik mask merasterisasi ulang terus-menerus; pada layer 4K dan beberapa mask preview bisa terasa berat.

## 0.9.0-beta
- Layer teks: ketik beberapa baris, pilih font sistem (Sans, Sans medium, Sans sempit, Sans hitam, Serif, Monospace, Cursive, Kasual), tebal, miring, rata kiri/tengah/kanan, ukuran, spasi baris dan huruf, warna isi, dan garis tepi. Posisi/skala/rotasi/opasitas/anchor dan keyframe berlaku seperti layer lain.
- Bungkus teks: lebar kotak opsional; teks dibungkus per kata di dalam kotak.
- Pemilih warna bebas (rona, saturasi, kecerahan) di panel teks dan panel bentuk, selain 10 warna cepat.
- Mengetik digabung menjadi satu langkah urungkan (setelah jeda 0,7 detik atau saat kolom kehilangan fokus). Papan ketik tidak lagi menutupi kolom teks.
- Format proyek v6 (layer teks). Proyek v1-v5 tetap terbaca; proyek v6 tidak bisa dibuka aplikasi versi lama.
- Belum ada: font kustom (impor .ttf/.otf), keyframe warna/ukuran/isi teks, animasi per huruf atau per kata, gaya campuran dalam satu layer, teks pada path, bayangan dan latar teks (lewat engine efek, Tahap 11-12). Emoji berwarna tidak ikut warna isi. Perataan kiri/kanan mengikuti arah tulisan.
- Teks dirasterisasi hingga 2x piksel kanvas (maks 2048 px); diperbesar jauh lewat keyframe skala akan tampak lembut di preview (ekspor Tahap 14 akan merasterisasi ulang sesuai skala).

## 0.8.0-beta
- Layer bentuk vektor: persegi, elips, poligon, bintang, dan path bebas. Warna isi, garis tepi (lebar, warna, sambungan sudut), serta posisi/skala/rotasi/opasitas/anchor dan keyframe seperti layer lain.
- Pen tool di atas preview: ketuk = titik sudut, seret = kurva halus dengan pegangan, ketuk titik pertama = tutup path. Mode sunting: seret titik dan pegangan, sisipkan titik di garis, hapus titik, ganti halus/sudut.
- Format proyek v5 (layer bentuk). Proyek v1-v4 tetap terbaca; proyek v5 tidak bisa dibuka aplikasi versi lama.
- Belum ada: warna yang bisa dianimasikan dan morphing path (keyframe pada bentuk), pemilih warna bebas (saat ini 10 warna), pusat anchor otomatis untuk path gambar tangan, boolean antar-bentuk.
- Bentuk dirasterisasi hingga 2x piksel kanvas; diperbesar jauh lewat keyframe skala akan tampak lembut di preview (ekspor Tahap 14 akan merasterisasi ulang sesuai skala).

## 0.7.0-beta
- Grafik animasi: nilai properti terhadap waktu, titik keyframe bisa diseret (waktu dan nilai).
- Editor kurva Bezier kustom dengan 8 preset (termasuk Overshoot dan Antisipasi) dan papan dua titik kontrol.
- Motion path di preview: jejak posisi dengan titik keyframe yang bisa diseret.

## 0.6.0-beta
Rilis beta pertama. **Belum bisa mengekspor video** (lihat "Belum ada").

Ada:
- Dashboard proyek: buat (720p/1080p/1440p/4K, 24/30/60 fps), ganti nama, duplikat, hapus, impor/ekspor `.vex` (zip dengan media).
- Impor video dan gambar; preview GPU dengan putar, geser, dan lompat per frame.
- Timeline multi-layer: pindah, trim, pisah, duplikat, urutan, snapping magnetik, zoom, urungkan/ulangi, autosave.
- Keyframe: posisi, skala, rotasi, opasitas, anchor; interpolasi Hold/Linear/Ease In/Ease Out/Ease In-Out; geser langsung di preview.

Belum ada (direncanakan, belum dikerjakan):
- Ekspor video MP4 (H.264/H.265), audio, efek visual, layer teks dan bentuk vektor, masking,
  pegangan tangen spasial untuk motion path, proxy preview, optimasi proyek besar.
- Pengujian di berbagai perangkat.
