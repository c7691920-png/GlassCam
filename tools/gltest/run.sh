#!/bin/bash
# Uji efek pada GPU software. Lihat README.md.
set -e
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
KOTLINC="${KOTLINC:-kotlinc}"
STDLIB="${KOTLIN_STDLIB:-$(dirname "$(readlink -f "$(which "$KOTLINC")")")/../lib/kotlin-stdlib.jar}"
OUT="$(mktemp -d)"
# anotasi @Serializable cukup berupa stub: modul yang dikompilasi di sini hanya memakai nilai, bukan serialisasi
mkdir -p "$OUT/stub" && cat > "$OUT/stub/Serializable.kt" <<'KT'
package kotlinx.serialization
@Target(AnnotationTarget.CLASS, AnnotationTarget.PROPERTY, AnnotationTarget.TYPE)
annotation class Serializable
KT
"$KOTLINC" -nowarn -jvm-target 17 -d "$OUT/classes" \
  "$ROOT/core/src/main/kotlin" "$ROOT/animation/src/main/kotlin" "$ROOT/effects/src/main/kotlin" \
  "$OUT/stub/Serializable.kt" "$ROOT/tools/gltest/DumpScenarios.kt" 2>&1 | grep -v "^warning" || true
gcc -O1 "$ROOT/tools/gltest/gltest.c" -o "$OUT/gltest" -lEGL -lGLESv2
python3 "$ROOT/tools/gltest/check.py" "$OUT/classes" "$OUT/gltest" "$STDLIB" java
