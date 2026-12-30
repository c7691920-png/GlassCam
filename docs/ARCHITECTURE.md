# Arsitektur VEXMOTION

Aturan dependensi (modul bawah tidak boleh mengimpor modul di atasnya; dipaksa lewat deklarasi dependensi Gradle):

    app -> editor, project, export, media, ui-components
    editor -> timeline, project, renderer, effects, animation, media, audio, ui-components
    timeline -> animation, project, core
    renderer -> effects, animation, media, core
    export -> renderer, audio, media, core
    animation, media -> core
    effects, audio -> animation (api), core
    project -> juga audio (api); timeline, editor -> juga audio; renderer memakai PlaybackFollower dari core
    vector, text -> (tidak bergantung modul lain)
    project -> core, animation (api), vector (api), text (api)
    timeline, renderer, editor -> juga bergantung pada text

Keputusan: minSdk 26, target 35, GLES 3.0, MediaCodec/MediaMuxer (tanpa FFmpeg di awal), MOV dan Vulkan ditunda.

## Penyimpanan proyek (Tahap 3)
- Sumber kebenaran: berkas `files/projects/{uuid}.vex` (JSON berversi: `format`, `formatVersion`, metadata proyek). Ditulis atomik (tmp, fsync, rename).
- Room (`vexmotion.db`) hanya indeks untuk dashboard; `syncIndex()` membangun ulang indeks dari disk saat startup dan membuang sisa `.tmp`.
- Impor selalu membuat proyek baru dengan ID baru. Format yang lebih baru dari aplikasi ditolak dengan pesan jelas.
- `AutosaveManager`: debounce 2 detik, `flush()` saat editor ditutup. Mulai dipakai editor di Tahap 4-5.
- Tahap 4 akan menambah referensi media; saat itu .vex menjadi kontainer zip (project.json + aset) dengan pembaca yang tetap menerima .vex JSON lama.

## Media dan preview (Tahap 4)
- Media yang diimpor disalin ke `files/projects/{id}.media/` (tetap ada walau berkas asli dipindah) dan dicatat di `ProjectDoc.media` (formatVersion 2; versi 1 tetap terbaca).
- `.vex` hasil ekspor kini zip: `project.json` + `media/{fileName}`. Impor menerima zip maupun .vex JSON lama, selalu dengan ID baru.
- Preview: `PreviewPlayer` (modul renderer) = GLSurfaceView (GLES 3 context, shader GLSL 1.00) + `VideoDecoder` (MediaCodec ke SurfaceTexture, tekstur OES) di thread khusus.
  Seek akurat per frame: seek ke keyframe sebelumnya, decode maju, buang frame sebelum target. `FrameGate` menyinkronkan decoder dan GL sehingga tiap frame tampil.
- Penyimpangan dari rencana Tahap 1: modul `editor` bergantung langsung pada `project`.

## Timeline multi-layer (Tahap 5)
- `ProjectDoc.layers: List<LayerDoc>` (formatVersion 3; v1/v2 tetap terbaca). Indeks 0 = paling belakang. Satu layer = satu potongan media
  (`inUs`, `durationUs`) di posisi `startUs`. Pisah menghasilkan dua layer (seperti Alight Motion).
- `timeline` module: `TimelineOps` (fungsi murni: add, move, trimStart/End, split, duplicate, delete, reorder), `Snapping`, `History` (undo/redo berbasis snapshot).
  Satu gestur drag = satu entri riwayat; preview baru diperbarui saat drag selesai.
- Editor adalah penulis tunggal dokumen saat terbuka. Semua penyimpanan lewat `AutosaveManager` (debounce 2 detik, serial, aman thread) dan flush saat layar dijeda/ditutup.
- `CompositionPlayer` (modul renderer): thread mesin memegang jam komposisi; satu `LayerRunner` (thread + MediaCodec) per layer video yang terlihat
  atau akan terlihat dalam 0,8 detik; renderer menggambar slot belakang ke depan. Maksimal 3 decoder aktif (layer video paling belakang dilewati).
- Belum ada audio (Tahap 13).

## Keyframe dan transform (Tahap 6)
- Modul `animation`: `AnimatedFloat` (nilai statis `base` atau daftar `Keyframe` terurut), interpolasi Hold/Linear/Ease In/Ease Out/Ease In-Out/Bezier.
  Semua kurva ease memakai satu solver cubic-bezier (Newton-Raphson, cadangan bisection); Ease In = (0.42,0,1,1), Ease Out = (0,0,0.58,1), Ease In-Out = (0.42,0,0.58,1).
  Interpolasi sebuah keyframe berlaku untuk segmen menuju keyframe berikutnya. Editor Bezier dan motion path: lihat bagian Tahap 7.
- `Transform` per layer (`LayerDoc.transform`, formatVersion 4; v1-v3 tetap terbaca): posisi X/Y, skala X/Y, rotasi, opasitas, anchor X/Y.
  Satuan: piksel kanvas, asal di tengah, Y ke bawah; rotasi searah jarum jam; skala 1 = 100%.
- Waktu keyframe = waktu timeline absolut. Memindahkan layer menggeser keyframe-nya; trim tidak menggeser; pisah/duplikat menyalin transform (animasi tetap kontinu).
- Mengubah properti yang sudah beranimasi di waktu tanpa keyframe otomatis membuat keyframe (auto-key); properti statis hanya berubah nilainya.
- Renderer: matriks tiap layer = NDC * posisi * rotasi * skala * (-anchor) * ukuran aspect-fit, opasitas dikalikan di fragment shader (premultiplied alpha), scissor ke kanvas.
  `CompositionPlayer.updateTransforms` memperbarui transform tanpa menghentikan pemutaran atau membuka ulang decoder, sehingga slider dan geser di preview langsung terlihat.
- Belum ada: keyframe warna (butuh layer shape/teks, Tahap 8-9) dan properti mask (Tahap 10).

## Editor grafik dan motion path (Tahap 7)
- Setiap keyframe menyimpan kurva segmennya sebagai cubic-bezier ternormalisasi (x1,y1,x2,y2): x dibatasi 0..1, y boleh di luar 0..1 (overshoot/antisipasi).
  Nama interpolasi bawaan (Linear, Ease In, Ease Out, Ease In-Out) memetakan ke titik kontrol tertentu lewat `Keyframe.controlPoints()`, sehingga papan Bezier
  bisa mulai dari kurva apa pun dan mengubahnya menjadi BEZIER kustom. Preset ada di `EasePresets`.
- `GraphScale` (animation) = pemetaan waktu/nilai ke piksel, murni dan teruji. Saat seret titik di grafik, skala dibekukan agar titik tidak berpindah akibat rentang yang menyesuaikan diri.
- Grafik nilai: ketuk = pindahkan playhead, seret titik = ubah waktu dan nilai (waktu dijaga di antara tetangganya, jarak minimal 1 frame, snap ke frame).
- Motion path: jejak (posisi X(t), posisi Y(t)) digambar di preview dengan titik keyframe yang bisa diseret. Kelengkungan berasal dari kurva ease X dan Y yang berbeda;
  pegangan tangen spasial (kurva bebas di antara dua posisi) belum ada.

## Grafik vektor dan pen tool (Tahap 8)
- Modul `vector` (murni, tanpa Android): `VectorPath` = daftar `PathNode` (titik + pegangan masuk/keluar relatif + flag `smooth`) + flag `closed`. Segmen i = kubik Bezier dari node i ke i+1 (melingkar bila tertutup).
  `PathOps` = operasi murni pen tool (tambah titik sudut/tarik, geser titik/pegangan, halus/sudut, hapus, sisipkan lewat de Casteljau tanpa mengubah bentuk, hit-test, kotak pembatas eksak). `ShapeFactory` membuat persegi (opsional bulat), elips, poligon, bintang sebagai path biasa, jadi semuanya bisa disunting dengan pen tool.
- `ShapeDoc` = path + isi + garis tepi. Warna ARGB statis (belum beranimasi). `LayerDoc.shape` terisi untuk layer bentuk (`mediaId` kosong, `inUs` = 0); durasi bebas seperti gambar. `ProjectDoc` formatVersion 5; `DocValidator` memeriksa (maks 2000 titik/path, lebar garis 0..2000, koordinat finit) dan layer bentuk tidak bergantung pada media.
- Koordinat path = ruang lokal layer (piksel kanvas, asal di titik asal layer). Transform layer berlaku seperti pada media: kanvas = posisi + rotasi * skala * (lokal - anchor). `LayerSpace` (animation) = konversi dua arah yang sama persis dengan renderer; dipakai pen tool.
- Render: `ShapeRasterizer` menggambar bentuk ke bitmap lewat Canvas/Skia (batas = kotak path + setengah garis tepi, hingga 2x piksel kanvas, maks 1536 px), lalu diunggah sebagai tekstur 2D dan digambar dengan jalur yang sama dengan gambar: kuad ditaruh di (offX, offY) pada ruang lokal sehingga posisi/skala/rotasi/anchor/opasitas tetap dikerjakan GPU tanpa rasterisasi ulang. Rasterisasi ulang hanya saat path/warna berubah, di thread mesin, permintaan beruntun digabung (`CompositionPlayer.updateShapes`).
- Pen tool (`PenOverlay`): gestur dihitung sendiri (posisi jari turun, bukan posisi setelah melewati touch slop) supaya titik jatuh tepat di jari. Semua operasi dipanggil lewat `dragStart/dragMove/dragEnd` (op diterapkan ke daftar layer dasar gestur, jadi idempoten) sehingga satu gestur = satu langkah urungkan.
- Belum ada: keyframe pada isi bentuk (warna, path morph), trim path, boolean antar-bentuk, pemilih warna bebas.

## Editor teks (Tahap 9)
- Modul `text` (murni, tanpa Android): `TextDoc` = isi + gaya satu blok teks (font sistem, tebal/miring, ukuran px kanvas, isi dan garis tepi ARGB, rata, spasi baris, spasi huruf em, `boxWidth` 0 = lebar otomatis). `TextDoc.sanitize` membersihkan input (CRLF, tab, karakter kendali; maks 2000 karakter dan 100 baris) dan `isValid()` dipakai `DocValidator`. `renderBounds` = kotak gambar dari ukuran blok hasil tata letak.
- `LayerDoc.text` terisi untuk layer teks (`mediaId` kosong, `inUs` = 0, durasi bebas seperti gambar); `shape` dan `text` tidak boleh terisi bersamaan. `ProjectDoc` formatVersion 6. `VexArchive.extractMedia` mempertahankan layer bentuk dan teks walau media hilang.
- Ruang lokal: blok teks berpusat di (0,0), jadi anchor/posisi/skala/rotasi memakai rumus yang sama dengan media dan bentuk (`LayerSpace`).
- Render: `TextLayoutEngine` (renderer) menyusun `StaticLayout` (lebar otomatis = baris terpanjang, atau `boxWidth`), dipakai bersama oleh `TextRasterizer` (menggambar isi lalu garis tepi bulat ke bitmap, hingga 2x piksel kanvas, maks 2048 px) dan editor (bingkai layer terpilih via `TextLayoutEngine.frame`, di-cache per ukuran blok). Hasilnya `ShapeRaster` yang sama dengan layer bentuk, sehingga memakai slot tekstur 2D dan jalur gambar yang sama; rasterisasi ulang hanya saat isi/gaya berubah, di thread mesin, permintaan beruntun digabung (`CompositionPlayer.updateTexts`).
- Operasi: `TextOps` (timeline) murni dan idempoten terhadap daftar dasar gestur; nilai dipotong ke rentang sah. Mengganti teks mengganti nama layer hanya bila namanya masih nama otomatis dari teks lama.
- UI: `TextPanel`. Slider memakai pola gestur; mengetik = satu gestur yang ditutup setelah jeda 0,7 detik atau saat fokus hilang. `ColorControl` (10 warna + rona/saturasi/kecerahan) dipakai juga oleh `ShapePanel`.
- Belum ada: font kustom, keyframe pada isi/warna/ukuran teks, animasi per huruf, gaya campuran dalam satu layer, teks pada path.

## Masking (Tahap 10)
- Model (modul `vector`, murni): `MaskDoc` = path (ruang lokal layer, selalu diperlakukan tertutup), `MaskMode` (ADD, SUBTRACT, INTERSECT), `inverted`, `feather` (px, lebar peralihan tepi), `opacity` 0..1, `expansion` (px, negatif = menyusut), `enabled`. `isActive` = aktif dan minimal 3 titik. `MaskMath` mendefinisikan aturan gabung yang dites: mulai dari cakupan 0 bila mask aktif pertama ADD, selain itu 1; ADD = c+e-ce, SUBTRACT = c(1-e), INTERSECT = c*e; opasitas pada INTERSECT = (1-o)+o*s supaya opasitas 0 tidak berpengaruh.
- `LayerDoc.masks` (maks 8, id unik per layer, divalidasi `DocValidator`), `ProjectDoc` formatVersion 7. Berlaku untuk layer media, bentuk, dan teks; split/duplikat layer menyalin mask.
- Operasi: `MaskOps` (timeline), murni dan idempoten terhadap daftar dasar gestur; `MaskOps.create` menaruh mask baru di pusat bingkai layer (60% ukurannya).
- Render: `MaskRasterizer` menggambar tiap mask (path dalam piksel bitmap; feather dengan `BlurMaskFilter`, perluasan dengan stroke tambah/hapus) lalu menggabungkannya dengan mode campur Canvas (ADD = SRC_OVER, SUBTRACT = DST_OUT, INTERSECT = DST_IN) menjadi satu bitmap alfa yang menutupi persegi gambar layer di ruang lokal (media: aspect-fit di kanvas; bentuk/teks: hasil raster, jadi mask dibangun ulang saat isinya berubah). Bitmap diunggah sebagai tekstur kedua; program shader bervarian `*_MASK` mengalikan warna layer dengan `texture2D(uMask, vMask).a`, `vMask = aPos*0.5+0.5` (baris pertama bitmap = tepi atas persegi). Karena mask hidup di ruang lokal, transform dan keyframe layer tidak memerlukan rasterisasi ulang. `CompositionPlayer.updateMasks` menggabungkan permintaan beruntun.
- Pen tool: `PenOverlay` kini menyunting path apa pun lewat `path` + `editPath` + `closeOp` (path bentuk lewat `ShapeOps`, path mask lewat `MaskOps`). `EditorScreen` memilih sasaran lewat `penOnMask`.
- UI: `MaskPanel`; garis tepi mask digambar `PreviewOverlay`.
- Belum ada: keyframe pada mask, track matte (layer sebagai mask), mask per-frame dari video.

## Engine efek (Tahap 11)
- Modul `effects` (tanpa pemanggilan GL; bergantung pada `animation` untuk `AnimatedFloat`): `EffectDoc` (id instans, `type`, `enabled`, `params: Map<String, AnimatedFloat>`, `colors`), `EffectDef` (parameter + lintasan shader + `padding` + `usesTime`), `EffectRegistry`/`EffectCatalog` (daftar efek), `EffectShaders` (membuat sumber fragmen: header baku + deklarasi `u_<id>` tiap parameter + isi lintasan), `EffectRuntime` (mengevaluasi efek pada satu waktu menjadi `EffectRun`: keyframe diinterpolasi, nilai dipotong ke rentangnya, padding dihitung), `PassPlanner` (jadwal ping-pong dua buffer).
- Header shader efek menyediakan `uTex` (premultiplied), `vTex`, `uSize`, `uTexel`, `uPxPerUnit` (piksel tekstur per satuan kanvas, agar parameter dalam satuan kanvas), `uTime`, `uPass`, `unpremul`/`premul`/`luma`. Menambah efek = menambah `EffectDef` di `EffectCatalog`; tidak ada perubahan di renderer atau UI (panel dibuat dari daftar parameter).
- `LayerDoc.effects` (maks 8, id unik per layer, divalidasi `DocValidator`), formatVersion 8. `EffectOps` murni dan idempoten terhadap daftar dasar gestur; nilai dipotong ke rentang definisi; `TimelineOps.move` menggeser keyframe efek.
- Render (`PreviewRenderer.drawWithFx`): sumber layer (dengan mask) digambar ke tekstur kerja 0 berukuran persegi gambar + 2x padding; tiap lintasan membaca satu tekstur dan menulis ke yang lain; hasil akhir digambar ke layar lewat transform layer seperti layer biasa (opasitas dikenakan di tahap ini). Tekstur kerja berorientasi ruang lokal (baris pertama = tepi atas persegi) sehingga tidak bergantung pada orientasi tekstur sumber. Scissor kanvas dimatikan selama render ke FBO. Pool dua target per ukuran (maks 6 ukuran), dibuat ulang bila konteks GL hilang. Program efek dikompilasi saat pertama dipakai; kegagalan kompilasi atau FBO menonaktifkan efek itu dengan pesan, layer tetap tampil.
- Evaluasi keyframe efek terjadi di `CompositionPlayer.reconcile` (per frame, sama dengan transform); `updateEffects` hanya mengganti daftar efek, tanpa rasterisasi.
- UI: `EffectsPanel` (slider per parameter, berlian keyframe, siklus interpolasi, `ColorControl` untuk warna).
- Belum ada: grafik kurva Bezier untuk parameter efek (hanya jenis interpolasi baku), efek pada beberapa layer sekaligus (adjustment layer), render pada resolusi keluaran (Tahap 14).

## Efek lengkap dan pengujiannya (Tahap 12)
- `EffectPass` kini punya `shift` (resolusi keluaran 1/2^shift, 0..3), `usesOrig` (membaca masukan asli efek lewat `uOrig`, unit tekstur 1), dan `active` (menentukan dari nilai parameter apakah lintasan dijalankan). `EffectRuntime.evaluate` memfilter lintasan aktif ke `EffectRun.passes`; efek tanpa lintasan aktif (mis. blur 0) atau yang lintasan terakhirnya bukan resolusi penuh dilewati.
- `PassPlanner` menjadwalkan buffer per (tingkat resolusi, slot): 3 slot resolusi penuh dan 2 slot untuk tiap tingkat lain. Lintasan menulis ke slot yang bukan sumbernya, dan selama efek masih membaca masukan aslinya slot itu tidak ditimpa. Hasil tiap efek selalu resolusi penuh dan menjadi "asli" bagi efek berikutnya.
- Blur Gaussian bertingkat (`EffectCatalog.blurPasses`): tingkat resolusi dipilih dari radius dalam satuan kanvas (<=6: penuh, <=14: 1/2, <=32: 1/4, selebihnya 1/8); salin turun, blur mendatar + tegak 25 sampel (jarak antar sampel membesar bila sigma besar), lalu salin naik. Glow = ekstrak area terang + blur + tambahkan ke asli; Bayangan = siluet alfa bergeser + blur + diletakkan di bawah asli. Header shader efek menyediakan `uOrig`, `uShift`, `PI`, `hash`.
- Pengujian: `tools/gltest` menjalankan shader sungguhan. `DumpScenarios.kt` memakai kode asli modul `effects` (EffectRuntime, PassPlanner, EffectShaders) untuk membuat rencana lintasan tiap skenario; `gltest.c` mengeksekusinya pada Mesa llvmpipe (EGL tanpa layar), meniru `PreviewRenderer.drawWithFx` (target per tingkat/slot, uSize/uTexel/uOrig, buffer baru diisi sampah agar pembacaan yang salah terlihat, dan menolak baca-tulis buffer yang sama atau menimpa gambar asli); `check.py` mendefinisikan skenario dan memeriksa piksel hasilnya. Ini menguji shader, rencana lintasan, dan semantik GL, tetapi bukan kode `PreviewRenderer` itu sendiri (yang bergantung pada Android).

## Audio (Tahap 13)
- Format PCM tunggal (`Pcm`): 48 kHz, stereo, 16-bit little-endian. `PcmConverter` mengubah keluaran decoder apa pun (mono/stereo/lebih dari dua kanal, laju sampel apa pun) ke format itu secara bertahap (hasil sama untuk ukuran potongan berapa pun; interpolasi linear).
- Cache (`AudioCache`): per media satu berkas `.pcm` mentah + ringkasan bentuk gelombang `.wf` (`WaveformPeaks`, min/maks per 512 frame, sekitar 90 byte per detik) atau penanda `.none` bila tidak ada trek audio. Ditulis sebagai `.tmp` lalu diganti nama. `AudioDecoder` (MediaExtractor + MediaCodec) mengisinya di thread latar; `EditorViewModel.ensureAudio` menjalankannya saat media diimpor atau proyek dibuka dan menyimpan status (`AudioStatus`) dan bentuk gelombang.
- Model: `AudioDoc` (`volume: AnimatedFloat` linear 0..2, `muted`, `fadeInUs`, `fadeOutUs`) pada `LayerDoc.audio`; `MediaRef.AUDIO` untuk berkas audio murni (lebar = tinggi = 0). `ProjectDoc` formatVersion 9. `AudioOps` murni dan idempoten terhadap daftar dasar gestur; pisah layer membagi fade; memindahkan layer menggeser keyframe volume.
- Pencampur (`AudioMixer`): menjumlahkan `MixTrack` (pembaca PCM, awal timeline, titik masuk, durasi, `AudioDoc`) pada rentang frame mana pun. Penguat dievaluasi pada kisi tetap tiap 64 frame timeline dan diinterpolasi linear, sehingga hasilnya persis sama berapa pun pemecahan rentangnya (dites). Penjumlahan dipotong keras ke 16-bit. Dipakai preview sekarang dan ekspor (Tahap 14) nanti.
- Pemutaran: `PlaybackFollower` (modul core) dipanggil `CompositionPlayer` saat mulai/berhenti. `AudioEngine` menjalankan satu thread per sesi pemutaran: mencampur blok 1024 frame dan menulis ke `AudioTrack` (stream), mengisi setengah buffer sebelum `play()`. Karena latensi keluaran tidak diketahui, tiap 0,5 detik (setelah 0,3 detik awal) posisi yang terdengar (dari `getTimestamp`) dibandingkan dengan jam pemutar; selisih lebih dari 30 ms dikoreksi dengan menyisipkan senyap atau melompati bagian (maks 0,3 detik per koreksi). Daftar `MixTrack` boleh diganti kapan saja.
- Layer audio-saja: `CompLayer.audioOnly` ikut menentukan durasi komposisi tetapi tidak membuka slot render, decoder, atau gambar.
- UI: `AudioPanel`; bentuk gelombang digambar di `TimelineView` dari `WaveformPeaks.amplitudes`.
- Belum ada: limiter/normalisasi, efek audio, scrub suara, pan per layer.

## Render dan ekspor MP4 (Tahap 14)
- Pemisahan: seluruh logika gambar GL (slot, tekstur, program shader, mask, efek ping-pong) kini ada di `GlCompositor` (renderer, internal) yang tidak bergantung pada `GLSurfaceView`; `PreviewRenderer` hanya membungkusnya dengan queueEvent. Dipakai juga oleh `OffscreenComposer`. `GlCompositor.drawFrame(letterbox)`: preview memakai letterbox, ekspor memetakan kanvas penuh ke frame keluaran. Mode `autoConsume=false` membiarkan pemanggil memanggil `consumeVideoFrame` (updateTexImage) sendiri.
- `OffscreenComposer` (renderer, publik): membuat EGL (konteks ES2, surface jendela dari Surface masukan encoder, EGL_RECORDABLE_ANDROID), menyiapkan isi semua layer (gambar, bentuk, teks, mask) dan `renderFrame(timeUs, presentationNs)` yang membuka decoder layer video saat aktif dan menutupnya setelah lewat, membangun daftar gambar untuk waktu itu (transform dan efek dievaluasi seperti preview), menggambar, mengatur waktu tampil lewat `eglPresentationTimeANDROID`, lalu `eglSwapBuffers`. Seluruh metode harus dari satu thread.
- Video sumber (`ExportVideoSource`, `CodecFrameFeed`, `FramePicker`): MediaCodec mendekode ke Surface milik slot layer. `FramePicker` (murni, dites) memilih untuk tiap waktu keluaran frame terakhir dengan pts <= target (frame pertama bila target mendahului), menahan paling banyak dua buffer decoder, dan memutuskan tepat satu kali per frame: tampil (rilis dengan render, tunggu laporan SurfaceTexture, lalu updateTexImage) atau dibuang. Dekode mulai dari keyframe sebelum titik masuk layer.
- `Exporter` (export, publik): encoder H.264 via Surface (bitrate dari piksel x fps x bit per piksel menurut kualitas), `OffscreenComposer`, encoder AAC LC 48 kHz stereo yang diberi PCM dari `AudioMixer` selangkah di belakang video (`ExportPlan.nextAudioChunk`), dan `MuxerGate` yang menahan sampel sampai kedua trek punya format baru memulai `MediaMuxer`. Setelah frame terakhir: `signalEndOfInputStream`, kuras encoder sampai EOS, hentikan muxer. Membatalkan atau gagal menghapus berkas keluaran. Pra-periksa `EncoderSupport.supportsAvc`.
- `ExportPlan` (murni, dites): ukuran keluaran genap dengan perbandingan kanvas, pilihan ukuran dan fps, bitrate, jumlah dan waktu frame (tepat untuk 30000/1001), perkiraan ukuran berkas, jadwal potongan audio, kemajuan.
- Editor: `toCompLayers` (satu pembuat layer komposisi untuk preview dan ekspor); `EditorViewModel.startExport` menunggu dekode audio yang masih berjalan, menjalankan `Exporter` di thread IO, lalu menyalin hasil ke dokumen tujuan dari `CreateDocument`; `ExportOptionsDialog`, `ExportProgressDialog`, `ExportResultDialog`.
- Belum ada: layanan latar depan (ekspor terhenti bila aplikasi lama di latar belakang), HEVC, ekspor sebagian rentang, ekspor GIF atau gambar tunggal.

## Performa (Tahap 15)
- Proxy: `ProxyPlan` (export, murni, dites) menentukan kapan proxy dibutuhkan (`min(lebar, tinggi) >= 1440`), ukurannya (sisi pendek 540, genap, tidak memperbesar), laju bingkai (sama dengan sumber, maks 60), dan pengaturan encode (bitrate kualitas Tinggi, keyframe tiap 0,25 detik lewat `ExportSettings.keyframeSeconds`, tanpa audio). `ProxyGenerator` memakai `Exporter` dengan satu layer video pada kanvas seukuran proxy (dekode berurutan + gambar ulang + encode), menulis ke berkas `.tmp` lalu mengganti nama. `EditorViewModel` mengelola status per media (`ProxyInfo`: PENDING/READY/FAILED), satu proxy pada satu waktu (Mutex), menunda saat ekspor berjalan, dan menyimpan pilihan pengguna di SharedPreferences. `toCompLayers(..., previewFile)` memilih proxy untuk preview; ekspor memanggilnya tanpa `previewFile` sehingga selalu memakai berkas asli. Proxy ada di `cacheDir/proxy/<proyek>-<media>.mp4`.
- Instrumentasi: `PerfStats` (renderer, murni, dites) menyimpan jendela satu detik berisi waktu selesai dan lama CPU tiap frame; `GlCompositor.drawFrame` mencatatnya; `CompositionPlayer.perfSnapshot()` menambahkan jumlah decoder dan layer ber-proxy. Waktu yang diukur adalah waktu CPU menyusun frame, bukan waktu GPU. `ExportResult.Done` membawa lama ekspor.
- Memori gambar: `ImageBudget.maxSide(n, totalPixels)` membatasi total piksel bitmap gambar (preview 48 juta, ekspor 96 juta; sisi 768..2560).
- Timeline: indeks layer tidak lagi dicari dengan `indexOf` (membandingkan isi data class); batang layer dikomposisi hanya di dalam jendela gulir yang dikuantisasi 512 px (ditambah layer terpilih).
- Sudah ada sebelumnya dan dipertahankan: riwayat dibatasi 100 langkah, penyimpanan otomatis ditunda 2 detik setelah perubahan terakhir.
- Belum dilakukan: profiling pada perangkat nyata (butuh angka dari HP), memuat ulang bitmap dari berkas bukannya menyimpan salinan CPU (hemat memori), pemantauan memori, proxy HEVC khusus.

## Pengujian (Tahap 16)
Lihat `docs/TESTING.md`. Ringkasnya: tes unit JVM untuk semua logika murni (termasuk uji acak dan uji regresi), tes efek pada GPU software (`tools/gltest`), dan daftar uji manual untuk semua yang bergantung pada Android. Prinsip yang dipakai: setiap operasi yang mengubah dokumen harus menjaga invarian "dokumen sah dan bisa disimpan lalu dibaca kembali", karena dokumen yang tidak sah berarti proyek yang tidak bisa dibuka lagi. Masukan numerik dari gestur diperlakukan tidak tepercaya: pengubah dokumen mengabaikan NaN dan tak hingga alih-alih menuliskannya.

## Rilis (Tahap 17)
- Build rilis: minify + shrink resources (R8) dengan aturan serialisasi di `app/proguard-rules.pro`; penandatanganan dari `keystore.properties` atau variabel lingkungan (lihat `docs/RELEASE.md`).
- `scripts/release-check.py` memeriksa konsistensi sebelum membangun; dijalankan di CI dan alur rilis.
- Laporan crash: `CrashHandler` (app) menyimpan satu laporan terakhir di `filesDir/crash` lewat `CrashStore`/`CrashReport` (core, murni, dites) lalu meneruskan ke penangan bawaan Android; `CrashDialog` menawarkan berbagi saat aplikasi dibuka lagi. Jejak dari build rilis tersamar oleh R8; simpan `mapping.txt` tiap rilis.
