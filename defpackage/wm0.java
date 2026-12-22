package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wm0 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final float i;
    public final long j;

    public wm0(int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, int i4, float f, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = i4;
        this.i = f;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wm0)) {
            return false;
        }
        wm0 wm0Var = (wm0) obj;
        return this.a == wm0Var.a && this.b == wm0Var.b && this.c == wm0Var.c && this.d == wm0Var.d && this.e == wm0Var.e && this.f == wm0Var.f && this.g == wm0Var.g && this.h == wm0Var.h && Float.compare(this.i, wm0Var.i) == 0 && this.j == wm0Var.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + z1.g(this.i, r71.a(this.h, r71.b(r71.b(r71.b(r71.b(r71.a(this.c, r71.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31), 31);
    }

    public final String toString() {
        return "EngineCaps(gpuAbiVersion=" + this.a + ", apiLevel=" + this.b + ", maxTileSize=" + this.c + ", gles3Supported=" + this.d + ", sampler3dSupported=" + this.e + ", tfliteCApiReady=" + this.f + ", buildSealIntact=" + this.g + ", sensorTier=" + this.h + ", oisScale=" + this.i + ", fineDelayNs=" + this.j + ")";
    }
}
