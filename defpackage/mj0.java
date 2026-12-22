package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mj0 implements ck0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ int[] d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ int[] f;

    public /* synthetic */ mj0(int i, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i2) {
        this.a = i2;
        this.b = i;
        this.c = iArr;
        this.d = iArr2;
        this.e = iArr3;
        this.f = iArr4;
    }

    @Override // defpackage.ck0
    public final void c(int i, int i2) {
        switch (this.a) {
            case 0:
                break;
            default:
                int i3 = this.b;
                for (int i4 = i * i3; i4 < i2 * i3; i4++) {
                    int i5 = this.c[i4];
                    if (i5 > 14 && i5 < 234) {
                        int i6 = i5 - this.d[i4];
                        if (Math.abs(i6) >= 2) {
                            float f = i5;
                            float fMax = Math.max(-12.0f, Math.min(12.0f, i6)) * 0.34f * (1.0f - fk0.A(f, 208.0f, 236.0f)) * fk0.A(f, 14.0f, 34.0f);
                            int[] iArr = this.e;
                            int i7 = iArr[i4];
                            int i8 = fk0.i(((i7 >> 16) & 255) + fMax);
                            int i9 = fk0.i(((i7 >> 8) & 255) + fMax);
                            int i10 = fk0.i((i7 & 255) + fMax);
                            iArr[i4] = (-16777216) | (i8 << 16) | (i9 << 8) | i10;
                            int[] iArr2 = this.f;
                            iArr2[i4] = ((i10 * 29) + ((i9 * 150) + (i8 * 77))) >> 8;
                        }
                    }
                }
                return;
        }
        while (i < i2) {
            int i11 = this.b;
            int i12 = i * i11;
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = i12 + i13;
                int[] iArr3 = this.c;
                int i15 = iArr3[i14];
                iArr3[i14] = this.f[i15 & 255] | ((-16777216) & i15) | (this.d[(i15 >> 16) & 255] << 16) | (this.e[(i15 >> 8) & 255] << 8);
            }
            i++;
        }
    }
}
