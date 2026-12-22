package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f10 implements uz, tz, ck0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ int b;

    public /* synthetic */ f10(int i, int[] iArr) {
        this.b = i;
        this.a = iArr;
    }

    @Override // defpackage.uz
    public void a(final int i, final int i2, final int i3, final long j) {
        final c20 c20Var = (c20) this.a;
        Handler handler = c20Var.g;
        final int i4 = this.b;
        handler.post(new Runnable() { // from class: p10
            @Override // java.lang.Runnable
            public final void run() {
                int i5;
                c20 c20Var2 = c20Var;
                if (i4 == c20Var2.b0 && c20Var2.A && c20Var2.z) {
                    int i6 = i;
                    if (i6 > 0 && (i5 = i2) > 0) {
                        c20Var2.S = i6;
                        c20Var2.T = i5;
                        int i7 = i3;
                        if (i7 == 0) {
                            i7 = c20Var2.a0;
                        }
                        c20Var2.U = i7;
                        c20Var2.i();
                        c20Var2.b0();
                    }
                    if (c20Var2.R <= 0) {
                        long j2 = j;
                        if (j2 > 0) {
                            c20Var2.R = j2;
                            c20Var2.p.t = j2;
                            b20 b20Var = c20Var2.e1;
                            if (b20Var != null) {
                                b20Var.b(j2);
                            }
                        }
                    }
                    c20Var2.h0 = true;
                    c20Var2.i0 = true;
                    c20Var2.V();
                    c20Var2.j();
                    Handler handler2 = c20Var2.g;
                    h3 h3Var = c20Var2.r1;
                    handler2.removeCallbacks(h3Var);
                    handler2.post(h3Var);
                    handler2.postDelayed(new k10(c20Var2, 0), 80L);
                }
            }
        });
    }

    @Override // defpackage.tz
    public void b() {
        c20 c20Var = (c20) this.a;
        c20Var.g.post(new p00(c20Var, this.b, 6));
    }

    @Override // defpackage.ck0
    public void c(int i, int i2) {
        for (int i3 = i; i3 < i2; i3++) {
            int i4 = this.b;
            int i5 = i3 * i4;
            int i6 = 0;
            while (i6 < i4) {
                int i7 = i5 + i6;
                int[] iArr = (int[]) this.a;
                int i8 = iArr[i7];
                float f = ((i8 >> 16) & 255) * 0.003921569f;
                float f2 = ((i8 >> 8) & 255) * 0.003921569f;
                float f3 = (i8 & 255) * 0.003921569f;
                float f4 = (0.0722f * f3) + (0.7152f * f2) + (0.2126f * f);
                float fMax = Math.max(f, Math.max(f2, f3));
                float fMin = fMax > 1.0E-4f ? (fMax - Math.min(f, Math.min(f2, f3))) / fMax : 0.0f;
                float f5 = 1.0f;
                float fAbs = ((1.0f - (Math.abs(f4 - 0.5f) * 1.4f)) * (1.0f - fMin) * 0.09f) + 1.0f;
                float fB = z1.b(f4, 2.0f, 1.0f, 0.03f * f4 * (1.0f - f4), f4);
                if (f4 > 1.0E-4f) {
                    f5 = fB / f4;
                }
                iArr[i7] = fk0.i(((((f3 * f5) - fB) * fAbs) + fB) * 255.0f) | (i8 & (-16777216)) | (fk0.i(((((f * f5) - fB) * fAbs) + fB) * 255.0f) << 16) | (fk0.i(((((f2 * f5) - fB) * fAbs) + fB) * 255.0f) << 8);
                i6++;
                this = this;
            }
        }
    }

    public /* synthetic */ f10(c20 c20Var, int i) {
        this.a = c20Var;
        this.b = i;
    }
}
