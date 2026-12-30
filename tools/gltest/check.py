#!/usr/bin/env python3
"""
Uji efek pada GPU software: skenario didefinisikan di sini, rencana lintasan dibuat oleh kode Kotlin asli
(DumpScenarios.kt memakai modul effects), dijalankan oleh gltest.c, lalu piksel hasilnya diperiksa.
Penggunaan: check.py <dir kelas Kotlin> <binari gltest> <kotlin stdlib jar> [java]
"""
import os, subprocess, sys, tempfile, traceback
import numpy as np

CLASSES, GLTEST, STDLIB = sys.argv[1], sys.argv[2], sys.argv[3]
WORK = tempfile.mkdtemp(prefix="gltest-")
SCENARIOS = []  # (name, W, H, ppu, t_us, [fx], input_fn, check_fn)


def blank(w, h): return np.zeros((h, w, 4), np.uint8)


def rect(img, x0, y0, x1, y1, rgba):
    r, g, b, a = rgba
    img[y0:y1, x0:x1] = [round(r * a / 255), round(g * a / 255), round(b * a / 255), a]  # premultiplied


def fill(w, h, rgba):
    img = blank(w, h); rect(img, 0, 0, w, h, rgba); return img


def F(a): return a.astype(np.float64) / 255.0


def ok(cond, msg):
    if not cond: raise AssertionError(msg)


def near(v, expect, tol, msg):
    ok(abs(float(v) - float(expect)) <= tol, f"{msg}: {float(v):.4f} (diharapkan {float(expect):.4f} +/- {tol})")


def px(out, x, y): return tuple(int(v) for v in out[y, x])


def pxnear(out, x, y, rgba, tol, msg):
    got = px(out, x, y)
    ok(all(abs(g - e) <= tol for g, e in zip(got, rgba)), f"{msg}: piksel ({x},{y}) = {got}, diharapkan {rgba} +/- {tol}")


def moments(a):
    """massa, pusat x, varians x dari peta alfa/intensitas 2D."""
    tot = a.sum(); xs = np.arange(a.shape[1])
    px_ = a.sum(0); cx = (px_ * xs).sum() / tot
    return tot, cx, (px_ * (xs - cx) ** 2).sum() / tot


def scenario(name, w, h, fx, inp, check, ppu=1.0, t=0):
    SCENARIOS.append((name, w, h, ppu, t, fx.split(), inp, check))


R = {}  # hasil per skenario (untuk skenario yang bergantung pada skenario lain)


def sq6():  # kotak putih 6x6 berpusat di 63.5 pada 128x128
    img = blank(128, 128); rect(img, 61, 61, 67, 67, (255, 255, 255, 255)); return img


def symmetric(a, tol, msg):
    near(np.abs(a - a[:, ::-1]).max(), 0, tol, msg + " (simetri kiri-kanan)")
    near(np.abs(a - a[::-1, :]).max(), 0, tol, msg + " (simetri atas-bawah)")


# ---------------------------------------------------------------- Gaussian Blur
def c_gauss_dot(out, inp):
    A = F(out)[..., 3]; tot, cx, var = moments(A)
    near(tot, 36, 36 * 0.06, "massa terjaga"); near(cx, 63.5, 0.3, "pusat")
    ok(50 <= var <= 95, f"varians {var:.1f} di luar 50..95 (sigma=8)")
    symmetric(A, 4 / 255, "gauss_dot")
    near(np.abs(F(out)[..., 0] - A).max(), 0, 3 / 255, "putih tetap putih")
    R["gauss_var1"] = var
scenario("gauss_dot", 128, 128, "gaussian_blur,amount=8", sq6, c_gauss_dot)


def c_gauss_l0(out, inp):
    A = F(out)[..., 3]; tot, cx, var = moments(A)
    near(tot, 36, 36 * 0.04, "massa"); ok(6 <= var <= 15, f"varians {var:.1f} di luar 6..15 (sigma=3, resolusi penuh)")
scenario("gauss_level0", 128, 128, "gaussian_blur,amount=3", sq6, c_gauss_l0)


def big_sq():  # buffer 384 (cukup untuk 3 sigma di semua sisi, seperti padding di aplikasi), kotak 64x64
    img = blank(384, 384); rect(img, 160, 160, 224, 224, (255, 255, 255, 255)); return img


def c_gauss_big(out, inp):
    A = F(out)[..., 3]; tot, cx, var = moments(A)
    near(tot, 4096, 4096 * 0.05, "massa terjaga (tingkat 3: turun, blur, naik)"); near(cx, 191.5, 0.5, "pusat")
    ok(A.max() < 0.3, f"puncak {A.max():.3f} harus turun"); symmetric(A, 6 / 255, "gauss_big")
    row = A[191, 191:]; ok(np.all(np.diff(row) <= 1.5 / 255), "baris tengah harus menurun monoton")
    ok(np.abs(np.diff(row)).max() <= 2 / 255, "loncatan antar piksel terlalu besar: ada banding")
    ok(2000 <= var <= 4500, f"varians {var:.0f} di luar 2000..4500 (sigma=60)")
scenario("gauss_big", 384, 384, "gaussian_blur,amount=60", big_sq, c_gauss_big)


def c_gauss_zero(out, inp): ok((out == inp).all(), "amount=0 harus mengembalikan masukan persis")
scenario("gauss_zero", 128, 128, "gaussian_blur,amount=0", sq6, c_gauss_zero)


def c_gauss_ppu(out, inp):
    _, _, var = moments(F(out)[..., 3]); ratio = R["gauss_var1"] / var
    ok(3.0 <= ratio <= 5.5, f"varians ppu=1 / ppu=0.5 = {ratio:.2f}, harus ~4 (radius mengikuti skala)")
scenario("gauss_ppu_half", 128, 128, "gaussian_blur,amount=8", sq6, c_gauss_ppu, ppu=0.5)


def c_box(out, inp):
    A = F(out)[..., 3]; tot, cx, _ = moments(A)
    near(tot, 36, 36 * 0.08, "massa"); near(cx, 63.5, 0.4, "pusat"); symmetric(A, 8 / 255, "box_blur")
scenario("box_blur", 128, 128, "box_blur,radius=10", sq6, c_box)

# ---------------------------------------------------------------- Glow
def glow_in():
    img = blank(128, 128); rect(img, 30, 61, 36, 67, (255, 255, 255, 255)); rect(img, 94, 61, 100, 67, (77, 77, 77, 255)); return img


def c_glow(out, inp):
    f = F(out)
    pxnear(out, 32, 63, (255, 255, 255, 255), 5, "pusat titik terang tetap putih")
    pxnear(out, 96, 63, (77, 77, 77, 255), 2, "titik redup tidak berubah")
    ok(f[63, 40, 3] > 0.03 and f[63, 40, 0] > 0.03, f"glow di sekitar titik terang hilang: {px(out, 40, 63)}")
    ok(f[63, 104, 3] < 0.01, f"titik redup (di bawah ambang) tidak boleh bercahaya: {px(out, 104, 63)}")
    for k in (6, 10, 14): near(f[63, 32 - k, 3], f[63, 33 + k, 3], 0.012, f"simetri glow jarak {k}")
scenario("glow", 128, 128, "glow,threshold=0.5,radius=10,intensity=1.5", glow_in, c_glow)


def c_glow_tint(out, inp):
    f = F(out); ok(f[63, 40, 0] > 0.03 and f[63, 40, 2] < 0.005 and f[63, 40, 1] < 0.005, f"glow merah harus merah: {px(out, 40, 63)}")
scenario("glow_tint", 128, 128, "glow,threshold=0.5,radius=10,intensity=1.5,c:tint=FFFF0000", glow_in, c_glow_tint)


def glow_big_in():  # titik terang besar (20x20) supaya cahaya sigma=40 cukup terlihat pada 8-bit
    img = blank(160, 128); rect(img, 25, 53, 45, 73, (255, 255, 255, 255)); return img


def c_glow_big(out, inp):
    f = F(out); pxnear(out, 35, 63, (255, 255, 255, 255), 5, "pusat tetap putih")
    ok(f[63, 60, 3] > 0.03, f"glow tingkat 3 harus tampak di luar titik: {f[63, 60, 3]:.4f}")
    for k in (10, 20, 30): near(f[63, 34 - k, 3], f[63, 35 + k, 3], 0.012, f"simetri glow besar jarak {k}")
    ok(np.abs(np.diff(f[63, 45:, 3])).max() <= 2 / 255, "glow besar berundak (banding)")
scenario("glow_big", 160, 128, "glow,threshold=0.5,radius=40,intensity=2", glow_big_in, c_glow_big)

# ---------------------------------------------------------------- Drop Shadow
def sq_red():
    img = blank(160, 160); rect(img, 60, 60, 100, 100, (255, 0, 0, 255)); return img


def c_shadow(out, inp):
    pxnear(out, 80, 80, (255, 0, 0, 255), 2, "isi persegi tetap merah")
    pxnear(out, 105, 104, (0, 0, 0, 255), 3, "bayangan di kanan-bawah (geser +12,+8)")
    pxnear(out, 75, 105, (0, 0, 0, 255), 3, "bayangan di bawah persegi")
    pxnear(out, 111, 107, (0, 0, 0, 255), 3, "tepi dalam bayangan")
    for (x, y) in [(55, 55), (59, 59), (65, 105), (112, 107), (111, 108), (130, 130)]:
        near(out[y, x, 3] / 255, 0, 3 / 255, f"di luar persegi dan bayangan ({x},{y})")
scenario("shadow", 160, 160, "drop_shadow,offset_x=12,offset_y=8,blur=0,opacity=1,c:color=FF000000", sq_red, c_shadow)


def c_shadow_blur(out, inp):
    f = F(out)
    pxnear(out, 80, 80, (255, 0, 0, 255), 2, "isi persegi tetap merah")
    ok(0.3 < f[88, 111, 3] < 0.75, f"tepi bayangan harus setengah transparan: {f[88, 111, 3]:.3f}")
    ok(f[88, 121, 3] < 0.08, f"10 px di luar tepi harus hampir hilang: {f[88, 121, 3]:.3f}")
    ok(f[88, 116, 3] > 0.02, f"bayangan harus menyebar keluar: {f[88, 116, 3]:.3f}")
    ok(0.6 < f[88, 105, 3] < 0.95, f"dalam bayangan harus hampir penuh: {f[88, 105, 3]:.3f}")
scenario("shadow_blur", 160, 160, "drop_shadow,offset_x=12,offset_y=8,blur=6,opacity=1", sq_red, c_shadow_blur)


def c_shadow_red(out, inp):
    got = px(out, 105, 104); ok(abs(got[0] - 128) <= 3 and got[1] <= 2 and got[2] <= 2 and abs(got[3] - 128) <= 3, f"bayangan merah 50%: {got}")
scenario("shadow_red50", 160, 160, "drop_shadow,offset_x=12,offset_y=8,blur=0,opacity=0.5,c:color=FFFF0000", sq_red, c_shadow_red)


def c_shadow_big(out, inp):
    f = F(out); pxnear(out, 80, 80, (255, 0, 0, 255), 2, "isi tetap merah")
    ok(0.04 < f[50, 80, 3] < 0.25, f"halo 10 px di atas tepi: {f[50, 80, 3]:.3f}")
    for k in (30, 45): near(f[80, 79 - k, 3], f[80, 80 + k, 3], 0.012, f"halo simetri kiri-kanan jarak {k}"); near(f[79 - k, 80, 3], f[80 + k, 80, 3], 0.012, f"halo simetri atas-bawah jarak {k}")
scenario("shadow_bigblur", 160, 160, "drop_shadow,offset_x=0,offset_y=0,blur=40,opacity=1", sq_red, c_shadow_big)

# ---------------------------------------------------------------- Chroma Key
def stripes():
    img = blank(96, 32); rect(img, 0, 0, 32, 32, (0, 255, 0, 255)); rect(img, 32, 0, 64, 32, (255, 0, 0, 255)); rect(img, 64, 0, 96, 32, (255, 255, 255, 255)); return img


def c_chroma(out, inp):
    near(out[16, 10, 3] / 255, 0, 0.02, "hijau harus transparan")
    pxnear(out, 45, 16, (255, 0, 0, 255), 2, "merah tetap"); pxnear(out, 80, 16, (255, 255, 255, 255), 2, "putih tetap")
scenario("chroma", 96, 32, "chroma_key,similarity=0.4,smoothness=0.1,spill=0,c:key=FF00FF00", stripes, c_chroma)


def near_img():
    img = blank(96, 32)
    for i, c in enumerate([(20, 210, 30), (0, 128, 0), (230, 170, 140), (255, 255, 0)]): rect(img, i * 24, 0, i * 24 + 24, 32, c + (255,))
    return img


def c_chroma_near(out, inp):
    near(out[16, 10, 3] / 255, 0, 0.05, "hijau tua tertembus"); near(out[16, 34, 3] / 255, 0, 0.05, "hijau medium tertembus")
    pxnear(out, 58, 16, (230, 170, 140, 255), 2, "warna kulit tetap"); pxnear(out, 82, 16, (255, 255, 0, 255), 2, "kuning tetap")
scenario("chroma_near", 96, 32, "chroma_key,similarity=0.4,smoothness=0.1,spill=0,c:key=FF00FF00", near_img, c_chroma_near)

spill_in = lambda: fill(16, 16, (115, 255, 115, 255))
scenario("chroma_spill0", 16, 16, "chroma_key,similarity=0.3,smoothness=0.1,spill=0,c:key=FF00FF00", spill_in, lambda o, i: R.__setitem__("spill0", px(o, 8, 8)))


def c_spill1(out, inp):
    a, b = R["spill0"], px(out, 8, 8)
    ok(a[3] == 255 and b[3] == 255, f"alpha harus penuh: {a} {b}"); ok(b[1] < a[1] - 15, f"tumpahan hijau harus ditekan: tanpa={a} dengan={b}")
scenario("chroma_spill1", 16, 16, "chroma_key,similarity=0.3,smoothness=0.1,spill=1,c:key=FF00FF00", spill_in, c_spill1)

# ---------------------------------------------------------------- Warna
def one(rgba): return lambda: fill(8, 8, rgba)


scenario("invert", 8, 8, "invert,amount=1", one((255, 0, 0, 255)), lambda o, i: pxnear(o, 4, 4, (0, 255, 255, 255), 2, "negatif"))
scenario("invert_half", 8, 8, "invert,amount=0.5", one((255, 0, 0, 255)), lambda o, i: pxnear(o, 4, 4, (128, 128, 128, 255), 3, "negatif 50%"))


def c_inv_alpha(out, inp):
    # masukan premultiplied (100,0,0,200) = warna (0.5,0,0): negatif = (0.5,1,1) -> premultiplied (100,200,200)
    g = px(out, 4, 4); ok(g[3] in (199, 200, 201) and abs(g[0] - 100) <= 3 and abs(g[1] - 200) <= 3 and abs(g[2] - 200) <= 3, f"alpha dijaga dan warna dinegatifkan: {g}")
scenario("invert_alpha", 8, 8, "invert,amount=1", lambda: np.full((8, 8, 4), (100, 0, 0, 200), np.uint8), c_inv_alpha)
scenario("brightness", 8, 8, "brightness_contrast,brightness=0.2", one((100, 100, 100, 255)), lambda o, i: pxnear(o, 4, 4, (151, 151, 151, 255), 2, "kecerahan +20%"))
scenario("contrast", 8, 8, "brightness_contrast,contrast=0.5", one((150, 150, 150, 255)), lambda o, i: pxnear(o, 4, 4, (161, 161, 161, 255), 2, "kontras +50%"))


def c_hue(out, inp):
    g = px(out, 4, 4); ok(g[0] < 6 and g[2] < 6 and g[1] > 90, f"merah diputar 120 derajat harus dominan hijau: {g}")
scenario("hue", 8, 8, "hue_saturation,hue=120", one((255, 0, 0, 255)), c_hue)


def c_desat(out, inp):
    g = px(out, 4, 4); ok(max(g[:3]) - min(g[:3]) <= 3 and abs(g[0] - 124) <= 3, f"saturasi -100% harus abu-abu 124: {g}")
scenario("desaturate", 8, 8, "hue_saturation,saturation=-1", one((200, 100, 50, 255)), c_desat)

# ---------------------------------------------------------------- Mosaik, Pisah RGB, Grain
def grad():
    img = blank(64, 64)
    for y in range(64):
        for x in range(64): img[y, x] = (x * 4, y * 4, 0, 255)
    return img


def c_pixel(out, inp):
    for cy in range(4):
        for cx in range(4):
            cell = out[cy * 16:(cy + 1) * 16, cx * 16:(cx + 1) * 16].astype(int)
            ok((cell.max((0, 1)) - cell.min((0, 1))).max() <= 1, f"sel ({cx},{cy}) tidak seragam")
            near(cell[0, 0, 0], 4 * (cx * 16 + 7.5), 5, f"warna sel ({cx},{cy}) = warna tengahnya")
            near(cell[0, 0, 1], 4 * (cy * 16 + 7.5), 5, f"warna sel ({cx},{cy}) = warna tengahnya")
scenario("pixelate", 64, 64, "pixelate,size=16", grad, c_pixel)


def bar():
    img = blank(128, 64); rect(img, 60, 0, 68, 64, (255, 255, 255, 255)); return img


def c_rgb(out, inp):
    f = F(out); cr, cg, cb = (moments(f[..., c])[1] for c in range(3))
    near(cg, 63.5, 0.3, "hijau tetap"); near(cr, 57.5, 0.8, "merah bergeser ke kiri"); near(cb, 69.5, 0.8, "biru bergeser ke kanan")
scenario("rgb_split", 128, 64, "rgb_split,amount=6,angle=0", bar, c_rgb)

gray = lambda: fill(64, 64, (128, 128, 128, 255))


def c_grain(out, inp):
    v = out[..., 0].astype(float); near(v.mean(), 128, 4, "rata-rata tetap"); ok(15 <= v.std() <= 45, f"simpangan baku {v.std():.1f} di luar 15..45")
    R["grain_a"] = out.copy()
scenario("grain_a", 64, 64, "grain,amount=0.4,size=1", gray, c_grain)
scenario("grain_b", 64, 64, "grain,amount=0.4,size=1", gray, lambda o, i: ok((o == R["grain_a"]).all(), "grain harus deterministik pada waktu yang sama"))
scenario("grain_t1", 64, 64, "grain,amount=0.4,size=1", gray, lambda o, i: ok(np.abs(o.astype(int) - R["grain_a"].astype(int)).mean() > 5, "grain harus berubah seiring waktu"), t=1_000_000)
scenario("grain_zero", 64, 64, "grain,amount=0", gray, lambda o, i: ok(np.abs(o.astype(int) - i.astype(int)).max() <= 1, "grain 0 tidak mengubah gambar"))

# ---------------------------------------------------------------- Rantai efek (uji penjadwal buffer, gambar asli, tingkat resolusi)
def chain_in():
    img = blank(128, 128); rect(img, 30, 30, 50, 50, (255, 0, 0, 255)); rect(img, 80, 80, 86, 86, (255, 255, 255, 255)); return img


SH = "drop_shadow,offset_x=10,offset_y=10,blur=6"
GL = "glow,threshold=0.5,radius=12,intensity=1"
GB = "gaussian_blur,amount=20"
BX = "box_blur,radius=4"
scenario("chain_sh", 128, 128, SH, chain_in, lambda o, i: R.__setitem__("sh", o.copy()))
scenario("chain_sh_gl_together", 128, 128, f"{SH} {GL}", chain_in, lambda o, i: R.__setitem__("sh_gl", o.copy()))
scenario("chain_sh_gl_separate", 128, 128, GL, lambda: R["sh"], lambda o, i: ok(np.abs(o.astype(int) - R["sh_gl"].astype(int)).max() <= 1, "[bayangan, glow] harus sama dengan menjalankannya satu-satu"))
scenario("chain_gl", 128, 128, GL, chain_in, lambda o, i: R.__setitem__("gl", o.copy()))
scenario("chain_gl_gl_together", 128, 128, f"{GL} {GL}", chain_in, lambda o, i: R.__setitem__("gl_gl", o.copy()))
scenario("chain_gl_gl_separate", 128, 128, GL, lambda: R["gl"], lambda o, i: ok(np.abs(o.astype(int) - R["gl_gl"].astype(int)).max() <= 1, "[glow, glow] harus sama dengan menjalankannya satu-satu"))
scenario("chain3_gb", 128, 128, GB, chain_in, lambda o, i: R.__setitem__("c1", o.copy()))
scenario("chain3_sh", 128, 128, "drop_shadow,offset_x=8,offset_y=8,blur=0", lambda: R["c1"], lambda o, i: R.__setitem__("c2", o.copy()))
scenario("chain3_bx_sep", 128, 128, BX, lambda: R["c2"], lambda o, i: R.__setitem__("c3", o.copy()))
scenario("chain3_together", 128, 128, f"{GB} drop_shadow,offset_x=8,offset_y=8,blur=0 {BX}", chain_in, lambda o, i: ok(np.abs(o.astype(int) - R["c3"].astype(int)).max() <= 1, "rantai 3 efek harus sama dengan menjalankannya satu-satu"))


# ---------------------------------------------------------------- jalankan
def noise_image(w=96, h=96, seed=7):
    rng = np.random.default_rng(seed)
    rgb = rng.integers(0, 256, (h, w, 3))
    a = rng.integers(0, 256, (h, w))
    a[:20, :] = 255; a[20:40, :] = 0; a[40:48, :48] = 128   # daerah buram penuh, kosong, dan setengah
    img = np.zeros((h, w, 4), np.uint8)
    img[..., :3] = (rgb * a[..., None] / 255.0).round().astype(np.uint8)  # premultiplied
    img[..., 3] = a
    return img


def add_sweeps(catalog_path):
    """Untuk tiap efek: nilai bawaan, semua parameter minimum, semua maksimum, dan tiap parameter di ekstremnya, pada gambar acak."""
    params = {}
    for line in open(catalog_path).read().splitlines():
        t, p, lo, hi, df = line.split("|")
        params.setdefault(t, [])
        if p and not p.startswith("c:"): params[t].append((p, float(lo), float(hi)))
    for t, ps in params.items():
        combos = {"default": ""}
        if ps:
            combos["allmin"] = ",".join(f"{p}={lo}" for p, lo, hi in ps)
            combos["allmax"] = ",".join(f"{p}={hi}" for p, lo, hi in ps)
            for p, lo, hi in ps:
                combos[f"{p}_min"] = f"{p}={lo}"; combos[f"{p}_max"] = f"{p}={hi}"
        for name, spec in combos.items():
            fx = t + ("," + spec if spec else "")
            scenario(f"sweep_{t}_{name}", 96, 96, fx, noise_image, lambda o, i: None)


def main():
    cat_specs = os.path.join(WORK, "catalog_specs.txt"); open(cat_specs, "w").write("# kosong\n")
    java0 = sys.argv[4] if len(sys.argv) > 4 else "java"
    r0 = subprocess.run([java0, "-cp", f"{CLASSES}:{STDLIB}", "DumpScenariosKt", cat_specs, os.path.join(WORK, "cat")], capture_output=True, text=True)
    if r0.returncode: print(r0.stdout, r0.stderr); sys.exit(2)
    add_sweeps(os.path.join(WORK, "cat", "catalog.txt"))
    specs = os.path.join(WORK, "scenarios.txt")
    with open(specs, "w") as f:
        for (n, w, h, ppu, t, fx, _, _) in SCENARIOS: f.write(f"{n} {w} {h} {ppu} {t} {' '.join(fx)}\n")
    plans = os.path.join(WORK, "plans")
    java = sys.argv[4] if len(sys.argv) > 4 else "java"
    r = subprocess.run([java, "-cp", f"{CLASSES}:{STDLIB}", "DumpScenariosKt", specs, plans], capture_output=True, text=True)
    if r.returncode: print(r.stdout, r.stderr); sys.exit(2)
    fails = 0
    for (n, w, h, ppu, t, fx, inp_fn, chk) in SCENARIOS:
        try:
            inp = inp_fn(); ok(inp.shape == (h, w, 4), "ukuran masukan salah")
            fin, fout = os.path.join(WORK, n + ".in"), os.path.join(WORK, n + ".out")
            inp.tofile(fin)
            p = subprocess.run([GLTEST, os.path.join(plans, n + ".plan"), fin, fout], capture_output=True, text=True)
            ok(p.returncode == 0, f"gltest gagal ({p.returncode}): {p.stderr.strip()}")
            out = np.fromfile(fout, np.uint8).reshape(h, w, 4)
            rgb, a = out[..., :3].astype(int), out[..., 3].astype(int)
            ok((rgb <= a[..., None] + 2).all(), "pelanggaran premultiplied: rgb > alpha")
            chk(out, inp)
            print(f"PASS  {n}")
        except Exception as e:
            fails += 1; print(f"FAIL  {n}: {e}")
            if not isinstance(e, AssertionError): traceback.print_exc()
    print(f"\n{len(SCENARIOS) - fails}/{len(SCENARIOS)} skenario lulus")
    sys.exit(1 if fails else 0)


main()
