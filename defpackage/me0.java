package defpackage;

import androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class me0 {
    public boolean a;
    public int b;
    public int c;
    public Serializable d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public me0() {
        int i;
        VelocityTracker1D$Strategy velocityTracker1D$Strategy = VelocityTracker1D$Strategy.d;
        this.a = false;
        this.d = velocityTracker1D$Strategy;
        int iOrdinal = velocityTracker1D$Strategy.ordinal();
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                throw new ei();
            }
            i = 2;
        }
        this.b = i;
        this.e = new fm[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public void a(float f, long j) {
        int i = (this.c + 1) % 20;
        this.c = i;
        fm[] fmVarArr = (fm[]) this.e;
        fm fmVar = fmVarArr[i];
        if (fmVar != null) {
            fmVar.a = j;
            fmVar.b = f;
        } else {
            fm fmVar2 = new fm();
            fmVar2.a = j;
            fmVar2.b = f;
            fmVarArr[i] = fmVar2;
        }
    }

    public float b(float f) {
        VelocityTracker1D$Strategy velocityTracker1D$Strategy;
        float[] fArr;
        float[] fArr2;
        boolean z;
        float f2;
        float fSignum;
        float f3 = 0.0f;
        if (f <= 0.0f) {
            g60.Z("maximumVelocity should be a positive value. You specified=" + f);
            throw null;
        }
        int i = this.c;
        fm[] fmVarArr = (fm[]) this.e;
        fm fmVar = fmVarArr[i];
        if (fmVar == null) {
            f2 = 0.0f;
        } else {
            int i2 = 0;
            fm fmVar2 = fmVar;
            do {
                fm fmVar3 = fmVarArr[i];
                boolean z2 = this.a;
                velocityTracker1D$Strategy = (VelocityTracker1D$Strategy) this.d;
                fArr = (float[]) this.f;
                fArr2 = (float[]) this.g;
                if (fmVar3 == null) {
                    z = z2;
                    break;
                }
                long j = fmVar.a;
                int i3 = i;
                long j2 = fmVar3.a;
                float f4 = j - j2;
                z = z2;
                float fAbs = Math.abs(j2 - fmVar2.a);
                fmVar2 = (velocityTracker1D$Strategy == VelocityTracker1D$Strategy.d || z) ? fmVar3 : fmVar;
                if (f4 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i2] = fmVar3.b;
                fArr2[i2] = -f4;
                i = (i3 == 0 ? 20 : i3) - 1;
                i2++;
            } while (i2 < 20);
            if (i2 >= this.b) {
                int iOrdinal = velocityTracker1D$Strategy.ordinal();
                if (iOrdinal == 0) {
                    try {
                        float[] fArr3 = (float[]) this.h;
                        en0.y(fArr2, fArr, i2, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = 0.0f;
                    }
                } else {
                    if (iOrdinal != 1) {
                        throw new ei();
                    }
                    int i4 = i2 - 1;
                    float f5 = fArr2[i4];
                    int i5 = i4;
                    float fAbs2 = 0.0f;
                    while (i5 > 0) {
                        int i6 = i5 - 1;
                        float f6 = fArr2[i6];
                        if (f5 != f6) {
                            float f7 = (z ? -fArr[i6] : fArr[i5] - fArr[i6]) / (f5 - f6);
                            fAbs2 += Math.abs(f7) * (f7 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2))));
                            if (i5 == i4) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i5--;
                        f5 = f6;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                }
                f3 = fSignum * 1000;
            } else {
                f3 = 0.0f;
            }
            f2 = 0.0f;
        }
        if (f3 == f2 || Float.isNaN(f3)) {
            return f2;
        }
        return f3 > f2 ? vn0.k(f3, f) : vn0.j(f3, -f);
    }

    public long c() {
        for (int i = this.b - 1; i >= 0; i--) {
            for (int i2 : (int[]) this.f) {
                if (i2 == i) {
                }
            }
            return ((long[]) this.h)[i];
        }
        return ((long[]) this.h)[this.b - 1];
    }
}
