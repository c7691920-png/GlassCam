#!/usr/bin/env python3
"""
Pemeriksaan sebelum rilis (dijalankan CI dan bisa dijalankan sendiri: python3 scripts/release-check.py).
Hanya memeriksa konsistensi berkas; tidak membangun apa pun. Keluar dengan kode 1 bila ada kegagalan.
"""
import os, re, subprocess, sys, xml.etree.ElementTree as ET

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
failures, warnings = [], []


def read(rel):
    try:
        with open(os.path.join(ROOT, rel), encoding="utf-8") as f:
            return f.read()
    except OSError:
        failures.append(f"{rel} tidak bisa dibaca")
        return ""


def check(cond, msg):
    if not cond:
        failures.append(msg)


def versions():
    props = read("gradle.properties")
    name = re.search(r"^vex\.versionName=(\S+)", props, re.M)
    code = re.search(r"^vex\.versionCode=(\S+)", props, re.M)
    check(name and code, "gradle.properties harus memuat vex.versionName dan vex.versionCode")
    if not (name and code):
        return
    name, code = name.group(1), code.group(1)
    check(code.isdigit() and int(code) >= 1, f"vex.versionCode harus bilangan >= 1 (sekarang {code})")
    m = re.match(r"^(\d+)\.(\d+)\.(\d+)(?:-[A-Za-z0-9.]+)?$", name)
    check(m, f"vex.versionName '{name}' bukan bentuk x.y.z[-label]")
    if not m:
        return
    base = f"{m.group(1)}.{m.group(2)}.{m.group(3)}"
    top = re.search(r"^## (\S+)", read("CHANGELOG.md"), re.M)
    check(top and top.group(1) == name, f"entri teratas CHANGELOG.md ({top.group(1) if top else 'tidak ada'}) harus sama dengan versi {name}")
    check(f"({m.group(1)}.{m.group(2)})" in read("README.md"), f"README.md harus menyebut status versi {m.group(1)}.{m.group(2)}")
    rel = read("docs/RELEASE.md")
    check(f"-Pvex.versionName={base}" in rel, f"docs/RELEASE.md: contoh -Pvex.versionName harus {base}")
    check(f"-Pvex.versionCode={code}" in rel, f"docs/RELEASE.md: contoh -Pvex.versionCode harus {code}")
    check(f"v{name}" in rel, f"docs/RELEASE.md: contoh tag harus v{name}")
    check(f"v{name}" in read(".github/workflows/release.yml"), f"release.yml: contoh tag harus v{name}")
    # di CI saat dipicu tag: tag harus cocok dengan versi yang dibangun
    if os.environ.get("GITHUB_REF_TYPE") == "tag":
        tag = os.environ.get("GITHUB_REF_NAME", "")
        check(tag == f"v{name}", f"tag '{tag}' tidak cocok dengan vex.versionName 'v{name}'")


def secrets():
    ignore = read(".gitignore")
    for pat in ("keystore.properties", "*.jks"):
        check(pat in ignore, f".gitignore harus mengabaikan {pat}")
    try:
        tracked = subprocess.run(["git", "-C", ROOT, "ls-files"], capture_output=True, text=True, check=True).stdout.splitlines()
    except (OSError, subprocess.CalledProcessError):
        return  # bukan repositori git
    bad = [f for f in tracked if f.endswith((".jks", ".keystore", ".p12")) or os.path.basename(f) == "keystore.properties"]
    check(not bad, f"berkas rahasia terlacak git: {bad}")


def manifest():
    ns = "{http://schemas.android.com/apk/res/android}"
    path = os.path.join(ROOT, "app/src/main/AndroidManifest.xml")
    try:
        root = ET.parse(path).getroot()
    except (OSError, ET.ParseError) as e:
        failures.append(f"AndroidManifest.xml rusak: {e}")
        return
    perms = [p.get(ns + "name") for p in root.findall("uses-permission")]
    check("android.permission.INTERNET" not in perms, "manifest meminta izin INTERNET (aplikasi dirancang sepenuhnya lokal)")
    app = root.find("application")
    check(app is not None and app.get(ns + "allowBackup") == "false", "manifest harus allowBackup=false")
    exported = [a.get(ns + "name") for a in root.iter("activity") if a.get(ns + "exported") == "true"]
    check(len(exported) == 1, f"harus tepat satu activity exported (peluncur), ada: {exported}")
    for attr in ("icon", "label"):
        ref = app.get(ns + attr) if app is not None else None
        if ref and ref.startswith("@"):
            kind, name = ref[1:].split("/")
            res = os.path.join(ROOT, "app/src/main/res")
            if kind == "string":
                found = f'name="{name}"' in read("app/src/main/res/values/strings.xml")
            else:
                found = any(f.startswith(name + ".") for d in os.listdir(res) if d.startswith(kind) for f in os.listdir(os.path.join(res, d)))
            check(found, f"sumber daya {ref} di manifest tidak ditemukan")


def modules():
    settings = read("settings.gradle.kts")
    mods = re.findall(r'"(:[\w-]+)"', settings)
    check(mods, "settings.gradle.kts tidak memuat modul")
    for m in mods:
        d = m.lstrip(":")
        check(os.path.isfile(os.path.join(ROOT, d, "build.gradle.kts")), f"modul {m} tidak punya build.gradle.kts")
        # setiap dependensi proyek harus menunjuk modul yang terdaftar
        if os.path.isfile(os.path.join(ROOT, d, "build.gradle.kts")):
            for dep in re.findall(r'project\("(:[\w-]+)"\)', read(f"{d}/build.gradle.kts")):
                check(dep in mods, f"{d}/build.gradle.kts bergantung pada {dep} yang tidak ada di settings.gradle.kts")
    check(os.path.isfile(os.path.join(ROOT, "gradle/wrapper/gradle-wrapper.jar")), "gradle-wrapper.jar hilang (CI tidak bisa membangun)")


def r8():
    rules = read("app/proguard-rules.pro")
    for needle in ("com.vexmotion.**$$serializer", "*** Companion", "kotlinx.serialization.KSerializer serializer"):
        check(needle in rules, f"proguard-rules.pro tidak memuat aturan serialisasi: {needle}")
    gradle = read("app/build.gradle.kts")
    check("isMinifyEnabled = true" in gradle and "proguard-rules.pro" in gradle, "build rilis harus memakai minify dengan proguard-rules.pro")
    for d, _, files in os.walk(ROOT):
        if "/src/main" not in d.replace(os.sep, "/") or "/build/" in d:
            continue
        for f in files:
            if not f.endswith(".kt"):
                continue
            text = open(os.path.join(d, f), encoding="utf-8").read()
            if "@Serializable" in text:
                pkg = re.search(r"^package ([\w.]+)", text, re.M)
                check(pkg and pkg.group(1).startswith("com.vexmotion"), f"{f}: kelas @Serializable di luar com.vexmotion (tidak tercakup aturan R8)")
            if re.search(r"Class\.forName\(|getDeclaredMethod\(|getDeclaredField\(", text):
                warnings.append(f"{f}: memakai refleksi; pastikan ada aturan keep di R8")
            if re.search(r"^\s*(println|Log\.d)\(", text, re.M):
                warnings.append(f"{f}: ada log debug")


for step in (versions, secrets, manifest, modules, r8):
    step()

for w in warnings:
    print(f"PERINGATAN: {w}")
for f in failures:
    print(f"GAGAL: {f}")
print("Pemeriksaan rilis: " + ("LULUS" if not failures else f"{len(failures)} masalah"))
sys.exit(1 if failures else 0)
