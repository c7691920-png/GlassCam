package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qs {
    public String a = "My Custom LUT";
    public final float[] b = {0.0f, 0.25f, 0.5f, 0.75f, 1.0f};
    public final float[] c = {0.0f, 0.25f, 0.5f, 0.75f, 1.0f};
    public final float[] d = {0.0f, 0.25f, 0.5f, 0.75f, 1.0f};
    public final float[] e = {0.0f, 0.25f, 0.5f, 0.75f, 1.0f};
    public float f = 1.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 0.0f;
    public float j = 0.0f;
    public float k = 0.0f;
    public float l = 0.0f;
    public float m = 0.0f;
    public float n = 1.0f;
    public float o = 1.0f;
    public float p = 1.0f;
    public final float[] q = new float[6];
    public final float[] r = new float[6];
    public final float[] s = new float[6];

    public final float[] a(int i) {
        if (i == 1) {
            return this.c;
        }
        if (i == 2) {
            return this.d;
        }
        return i == 3 ? this.e : this.b;
    }

    public final void b() {
        for (int i = 0; i < 5; i++) {
            float f = i * 0.25f;
            this.b[i] = f;
            this.c[i] = f;
            this.d[i] = f;
            this.e[i] = f;
        }
        this.f = 1.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 1.0f;
        this.o = 1.0f;
        this.p = 1.0f;
        for (int i2 = 0; i2 < 6; i2++) {
            this.q[i2] = 0.0f;
            this.r[i2] = 0.0f;
            this.s[i2] = 0.0f;
        }
    }
}
