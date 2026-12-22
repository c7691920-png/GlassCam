package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class os {
    public final float[] a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final float[] q;
    public final float[] r;
    public final float[] s;
    public final boolean t;

    public os() {
        qs qsVar = rs.d;
        this.a = rs.c(qsVar.b);
        this.b = rs.c(qsVar.c);
        this.c = rs.c(qsVar.d);
        this.d = rs.c(qsVar.e);
        this.e = 1.0f / rs.e(qsVar.f, 0.5f, 2.0f);
        this.f = qsVar.g;
        this.g = (qsVar.h * 1.15f) + 1.0f;
        this.h = qsVar.i + 1.0f;
        this.i = qsVar.j * 0.65f;
        float f = qsVar.k * 0.22f;
        this.j = f + 1.0f;
        this.k = 1.0f - f;
        this.l = 1.0f - (qsVar.l * 0.16f);
        this.m = rs.e(qsVar.m, 0.0f, 0.35f);
        this.n = qsVar.n;
        this.o = qsVar.o;
        this.p = qsVar.p;
        this.q = (float[]) qsVar.q.clone();
        this.r = (float[]) qsVar.r.clone();
        this.s = (float[]) qsVar.s.clone();
        boolean z = false;
        for (int i = 0; i < 6; i++) {
            if (Math.abs(this.q[i]) > 0.1f || Math.abs(this.r[i]) > 0.005f || Math.abs(this.s[i]) > 0.005f) {
                z = true;
                break;
            }
        }
        this.t = z;
    }

    public final void a(float f, float f2, float f3, float[] fArr) {
        float f4;
        float f5;
        float fE = rs.e(this.n * f * this.j, 0.0f, 1.0f);
        float fE2 = rs.e(this.o * f2 * this.l, 0.0f, 1.0f);
        float fE3 = rs.e(this.p * f3 * this.k, 0.0f, 1.0f);
        float f6 = this.f;
        if (Math.abs(f6) > 0.001f) {
            float f7 = f6 * 0.45f;
            fE = rs.e(fE + f7, 0.0f, 1.0f);
            fE2 = rs.e(fE2 + f7, 0.0f, 1.0f);
            fE3 = rs.e(f7 + fE3, 0.0f, 1.0f);
        }
        float f8 = this.e;
        if (Math.abs(f8 - 1.0f) > 0.002f) {
            double d = f8;
            fE = (float) Math.pow(fE, d);
            fE2 = (float) Math.pow(fE2, d);
            fE3 = (float) Math.pow(fE3, d);
        }
        float[] fArr2 = this.a;
        float fJ = rs.j(this.b, rs.j(fArr2, fE));
        float fJ2 = rs.j(this.c, rs.j(fArr2, fE2));
        float fJ3 = rs.j(this.d, rs.j(fArr2, fE3));
        float f9 = this.g;
        if (Math.abs(f9 - 1.0f) > 0.002f) {
            fJ = rs.e(z1.a(fJ, 0.5f, f9, 0.5f), 0.0f, 1.0f);
            fJ2 = rs.e(z1.a(fJ2, 0.5f, f9, 0.5f), 0.0f, 1.0f);
            fJ3 = rs.e(z1.a(fJ3, 0.5f, f9, 0.5f), 0.0f, 1.0f);
        }
        if (this.t) {
            float fMax = Math.max(fJ, Math.max(fJ2, fJ3));
            float fMin = Math.min(fJ, Math.min(fJ2, fJ3));
            float f10 = fMax - fMin;
            if (f10 > 0.003f) {
                float f11 = fMax == fJ ? (((fJ2 - fJ3) / f10) % 6.0f) * 60.0f : fMax == fJ2 ? (((fJ3 - fJ) / f10) + 2.0f) * 60.0f : (((fJ - fJ2) / f10) + 4.0f) * 60.0f;
                if (f11 < 0.0f) {
                    f11 += 360.0f;
                }
                float f12 = (fMax + fMin) * 0.5f;
                float fAbs = (f12 <= 0.001f || f12 >= 0.999f) ? 0.0f : f10 / (1.0f - Math.abs((f12 * 2.0f) - 1.0f));
                float f13 = 0.0f;
                float f14 = 0.0f;
                float f15 = 0.0f;
                for (int i = 0; i < 6; i++) {
                    float fAbs2 = Math.abs(f11 - rs.a[i]);
                    if (fAbs2 > 180.0f) {
                        fAbs2 = 360.0f - fAbs2;
                    }
                    float f16 = rs.b[i];
                    if (fAbs2 < f16) {
                        float fCos = (((float) Math.cos((((double) fAbs2) * 3.141592653589793d) / ((double) f16))) + 1.0f) * 0.5f;
                        f13 += this.q[i] * fCos;
                        f14 += this.r[i] * fCos;
                        f15 = (this.s[i] * fCos) + f15;
                    }
                }
                float fMin2 = Math.min(1.0f, 4.5f * fAbs);
                float f17 = (((f13 * fMin2) + f11) + 360.0f) % 360.0f;
                float fE4 = rs.e((f14 + 1.0f) * fAbs, 0.0f, 1.0f);
                float fE5 = rs.e(((1.0f - (Math.abs((f12 * 2.0f) - 1.0f) * 0.5f)) * f15 * 0.35f * fMin2) + f12, 0.0f, 1.0f);
                float fAbs3 = (1.0f - Math.abs((fE5 * 2.0f) - 1.0f)) * fE4;
                float fAbs4 = (1.0f - Math.abs(((f17 / 60.0f) % 2.0f) - 1.0f)) * fAbs3;
                fJ3 = fE5 - (0.5f * fAbs3);
                if (f17 < 60.0f) {
                    f5 = fAbs3 + fJ3;
                    fJ2 = fAbs4 + fJ3;
                } else if (f17 < 120.0f) {
                    fJ = fAbs4 + fJ3;
                    fJ2 = fAbs3 + fJ3;
                } else {
                    if (f17 < 180.0f) {
                        fJ2 = fAbs3 + fJ3;
                        f4 = fAbs4 + fJ3;
                    } else if (f17 < 240.0f) {
                        fJ2 = fAbs4 + fJ3;
                        f4 = fAbs3 + fJ3;
                    } else {
                        if (f17 < 300.0f) {
                            fJ = fAbs4 + fJ3;
                            fJ3 = fAbs3 + fJ3;
                        } else {
                            float f18 = fAbs3 + fJ3;
                            fJ3 = fAbs4 + fJ3;
                            fJ = f18;
                        }
                        fJ2 = fJ3;
                    }
                    f5 = fJ3;
                    fJ3 = f4;
                }
                fJ = f5;
            }
        }
        float f19 = (0.0722f * fJ3) + (0.7152f * fJ2) + (0.2126f * fJ);
        float fMax2 = Math.max(fJ, Math.max(fJ2, fJ3));
        float fMax3 = Math.max(0.0f, (((1.0f - ((fMax2 > 0.005f ? (fMax2 - Math.min(fJ, Math.min(fJ2, fJ3))) / fMax2 : 0.0f) * 0.78f)) * this.i) + 1.0f) * this.h);
        if (Math.abs(fMax3 - 1.0f) > 0.002f) {
            fJ = rs.e(z1.a(fJ, f19, fMax3, f19), 0.0f, 1.0f);
            fJ2 = rs.e(z1.a(fJ2, f19, fMax3, f19), 0.0f, 1.0f);
            fJ3 = rs.e(z1.a(fJ3, f19, fMax3, f19), 0.0f, 1.0f);
        }
        float f20 = this.m;
        if (f20 > 0.001f) {
            float f21 = 1.0f - (0.85f * f20);
            fJ = (fJ * f21) + f20;
            fJ2 = (fJ2 * f21) + f20;
            fJ3 = (f21 * fJ3) + f20;
        }
        fArr[0] = rs.e(fJ, 0.0f, 1.0f);
        fArr[1] = rs.e(fJ2, 0.0f, 1.0f);
        fArr[2] = rs.e(fJ3, 0.0f, 1.0f);
    }
}
