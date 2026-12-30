# Uji efek pada GPU software

Menjalankan shader efek sungguhan (Mesa llvmpipe, OpenGL ES 3.2, tanpa layar) dan memeriksa nilai piksel hasilnya.
Bukan bagian dari build Gradle; alat pengembang.

Kebutuhan: `kotlinc` (mandiri), `java`, `gcc`, `python3` + `numpy`, dan Mesa
(`libegl1-mesa-dev libgles2-mesa-dev libgl1-mesa-dri` di Ubuntu/Debian).

```
KOTLINC=/path/ke/kotlinc/bin/kotlinc ./tools/gltest/run.sh
```

Alur: `check.py` menulis daftar skenario -> `DumpScenarios.kt` (kode asli modul `effects`) menghasilkan rencana lintasan
dan berkas shader -> `gltest.c` mengeksekusinya -> `check.py` memeriksa piksel. Menambah efek baru: tambahkan skenario di
`check.py` (mis. `scenario("nama", W, H, "tipe,param=nilai", fungsi_masukan, fungsi_periksa)`).
