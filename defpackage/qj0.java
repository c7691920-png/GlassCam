package defpackage;

import com.ellioxf.smoothcam.NativeEngine;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qj0 implements ck0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qj0(int i, float[] fArr, int i2, float[] fArr2, float f) {
        this.b = i;
        this.e = fArr;
        this.c = i2;
        this.f = fArr2;
        this.d = f;
    }

    @Override // defpackage.ck0
    public final void c(int i, int i2) {
        switch (this.a) {
            case 0:
                break;
            default:
                NativeEngine.radialLensCorrectionRows((int[]) this.e, (int[]) this.f, this.b, this.c, this.d, i, i2);
                return;
        }
        while (i < i2) {
            int i3 = this.b;
            int i4 = i * i3;
            float[] fArr = (float[]) this.e;
            float f = fArr[i4];
            int i5 = this.c;
            float f2 = f * (i5 + 1);
            for (int i6 = 1; i6 <= i5; i6++) {
                f2 += fArr[i4 + i6];
            }
            for (int i7 = 0; i7 < i3; i7++) {
                ((float[]) this.f)[i4 + i7] = this.d * f2;
                f2 += fArr[Math.min(i3 - 1, (i7 + i5) + 1) + i4] - fArr[Math.max(0, i7 - i5) + i4];
            }
            i++;
        }
    }

    public /* synthetic */ qj0(int[] iArr, int[] iArr2, int i, int i2, float f) {
        this.e = iArr;
        this.f = iArr2;
        this.b = i;
        this.c = i2;
        this.d = f;
    }
}
